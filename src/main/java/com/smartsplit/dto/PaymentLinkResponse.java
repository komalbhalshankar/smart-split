package com.smartsplit.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data @AllArgsConstructor
public class PaymentLinkResponse {
    private String paymentUrl;
}
