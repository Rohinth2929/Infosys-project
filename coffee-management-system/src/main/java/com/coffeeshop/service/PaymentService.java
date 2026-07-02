package com.coffeeshop.service;

import com.coffeeshop.dto.PaymentRequest;
import com.coffeeshop.dto.PaymentResponse;
import com.coffeeshop.entity.Order;

public interface PaymentService {
    
    PaymentResponse createPaymentLink(PaymentRequest request, Long userId);
    
    PaymentResponse verifyPayment(String razorpayOrderId, String razorpayPaymentId, String razorpaySignature);
    
    Order verifyAndUpdatePayment(String razorpayOrderId, String razorpayPaymentId, String razorpaySignature);
}

