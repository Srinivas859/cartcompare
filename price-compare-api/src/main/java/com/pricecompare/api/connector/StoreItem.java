package com.pricecompare.api.connector;

public record StoreItem(
        String key,
        String title,
        String brand,
        String model,
        String category,
        int price,
        String url,
        String image) {
}
