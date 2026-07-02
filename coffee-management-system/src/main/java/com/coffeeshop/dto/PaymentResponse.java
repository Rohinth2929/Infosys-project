package com.coffeeshop.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {
    
    private String razorpayOrderId;
    private String razorpayPaymentLink;
    private Long orderId;
    private Double amount;
    private String currency;
    private String status;
    private String message;
}

