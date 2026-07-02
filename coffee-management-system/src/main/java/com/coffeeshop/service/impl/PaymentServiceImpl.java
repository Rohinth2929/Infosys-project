package com.coffeeshop.service.impl;

import com.coffeeshop.dto.PaymentRequest;
import com.coffeeshop.dto.PaymentResponse;
import com.coffeeshop.entity.Order;
import com.coffeeshop.entity.User;
import com.coffeeshop.repository.OrderRepository;
import com.coffeeshop.repository.UserRepository;
import com.coffeeshop.service.PaymentService;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    @Value("${razorpay.key.id}")
    private String razorpayKeyId;

    @Value("${razorpay.key.secret}")
    private String razorpayKeySecret;

    @Value("${razorpay.currency}")
    private String razorpayCurrency;

    @Override
    @Transactional
    public PaymentResponse createPaymentLink(PaymentRequest request, Long userId) {
        try {
            // Get the order
            Order order = orderRepository.findById(request.getOrderId())
                    .orElseThrow(() -> new RuntimeException("Order not found"));

            // Verify the order belongs to the user
            if (!order.getUser().getUserId().equals(userId)) {
                throw new RuntimeException("Order does not belong to this user");
            }

            // Check if order is already paid
            if (order.getPaymentStatus() == Order.PaymentStatus.PAID) {
                throw new RuntimeException("Order is already paid");
            }

            // Create Razorpay client
            RazorpayClient razorpayClient = new RazorpayClient(razorpayKeyId, razorpayKeySecret);

            // Create unique receipt ID
            String receipt = "order_" + order.getOrderId() + "_" + UUID.randomUUID().toString().substring(0, 8);

            // Convert amount to paise (multiply by 100) and handle decimal
            Long amountInPaise = order.getTotalPrice().multiply(new BigDecimal("100")).longValue();

            // Create payment link request
            JSONObject paymentLinkRequest = new JSONObject();
            paymentLinkRequest.put("amount", amountInPaise);
            paymentLinkRequest.put("currency", razorpayCurrency);
            paymentLinkRequest.put("receipt", receipt);
            paymentLinkRequest.put("description", "Payment for Order #" + order.getOrderId());

            // Add UPI as preferred method
            JSONObject prepaidInstrument = new JSONObject();
            prepaidInstrument.put("type", "upi");
            paymentLinkRequest.put("prepaid_instrument", prepaidInstrument);

            // Create customer object
            User user = order.getUser();
            JSONObject customer = new JSONObject();
            customer.put("name", user.getName());
            customer.put("email", user.getEmail());
            customer.put("contact", user.getPhone());
            paymentLinkRequest.put("customer", customer);

            // Add notify settings
            JSONObject notify = new JSONObject();
            notify.put("sms", true);
            notify.put("email", true);
            paymentLinkRequest.put("notify", notify);

            // Set expiry to 30 minutes
            paymentLinkRequest.put("expire_by", System.currentTimeMillis() / 1000 + 1800);

            // Create payment link
            com.razorpay.PaymentLink paymentLink = razorpayClient.paymentLink.create(paymentLinkRequest);

            // Update order with Razorpay order ID
            String razorpayOrderId = paymentLink.get("id");
            order.setRazorpayOrderId(razorpayOrderId);
            order.setPaymentMethod(Order.PaymentMethod.UPI);
            orderRepository.save(order);

            // Return response
            return PaymentResponse.builder()
                    .razorpayOrderId(razorpayOrderId)
                    .razorpayPaymentLink(paymentLink.get("short_url"))
                    .orderId(order.getOrderId())
                    .amount(order.getTotalPrice().doubleValue())
                    .currency(razorpayCurrency)
                    .status("created")
                    .message("Payment link created successfully")
                    .build();

        } catch (RazorpayException e) {
            log.error("Razorpay error creating payment link: ", e);
            throw new RuntimeException("Failed to create payment link: " + e.getMessage());
        }
    }

    @Override
    public PaymentResponse verifyPayment(String razorpayOrderId, String razorpayPaymentId, String razorpaySignature) {
        try {
            // Find order by Razorpay order ID
            Order order = orderRepository.findByRazorpayOrderId(razorpayOrderId)
                    .orElseThrow(() -> new RuntimeException("Order not found with Razorpay ID: " + razorpayOrderId));

            // Create signature verification payload
            String payload = razorpayOrderId + "|" + razorpayPaymentId;

            // Verify signature
            boolean isValid = Utils.verifySignature(payload, razorpaySignature, razorpayKeySecret);

            if (!isValid) {
                throw new RuntimeException("Invalid payment signature");
            }

            // Update order payment status
            order.setRazorpayPaymentId(razorpayPaymentId);
            order.setRazorpaySignature(razorpaySignature);
            order.setPaymentStatus(Order.PaymentStatus.PAID);
            order.setPaidAt(LocalDateTime.now());
            order.setStatus(Order.OrderStatus.CONFIRMED);
            orderRepository.save(order);

            return PaymentResponse.builder()
                    .razorpayOrderId(razorpayOrderId)
                    .razorpayPaymentLink(razorpayPaymentId)
                    .orderId(order.getOrderId())
                    .amount(order.getTotalPrice().doubleValue())
                    .currency(razorpayCurrency)
                    .status("verified")
                    .message("Payment verified successfully")
                    .build();

        } catch (Exception e) {
            log.error("Error verifying payment: ", e);
            throw new RuntimeException("Payment verification failed: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public Order verifyAndUpdatePayment(String razorpayOrderId, String razorpayPaymentId, String razorpaySignature) {
        try {
            // Find order
            Order order = orderRepository.findByRazorpayOrderId(razorpayOrderId)
                    .orElseThrow(() -> new RuntimeException("Order not found"));

            // Verify signature
            String payload = razorpayOrderId + "|" + razorpayPaymentId;
            boolean isValid = Utils.verifySignature(payload, razorpaySignature, razorpayKeySecret);

            if (!isValid) {
                order.setPaymentStatus(Order.PaymentStatus.FAILED);
                orderRepository.save(order);
                throw new RuntimeException("Invalid payment signature");
            }

            // Update payment details
            order.setRazorpayPaymentId(razorpayPaymentId);
            order.setRazorpaySignature(razorpaySignature);
            order.setPaymentStatus(Order.PaymentStatus.PAID);
            order.setPaidAt(LocalDateTime.now());
            order.setStatus(Order.OrderStatus.CONFIRMED);
            
            return orderRepository.save(order);

        } catch (Exception e) {
            log.error("Error verifying and updating payment: ", e);
            throw new RuntimeException("Payment verification failed: " + e.getMessage());
        }
    }
}

