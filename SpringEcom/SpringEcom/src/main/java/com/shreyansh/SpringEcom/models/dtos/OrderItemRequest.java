package com.shreyansh.SpringEcom.models.dtos;

public record OrderItemRequest(
        int productId,
        int quantity
) {}
