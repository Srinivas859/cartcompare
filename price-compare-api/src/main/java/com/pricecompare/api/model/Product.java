package com.pricecompare.api.model;

import java.util.List;

public record Product(
        String id,
        String title,
        String brand,
        String model,
        String category,
        String image,
        List<Offer> offers,
        int lowestPrice,
        int storeCount) {
}
