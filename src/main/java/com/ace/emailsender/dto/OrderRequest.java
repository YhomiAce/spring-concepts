package com.ace.emailsender.dto;

public record OrderRequest(
        String orderId,
        double amount
) {
}
