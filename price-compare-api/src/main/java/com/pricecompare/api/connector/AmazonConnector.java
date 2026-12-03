package com.pricecompare.api.connector;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class AmazonConnector extends MapStoreConnector {

    private static final String URL = "https://www.amazon.in/";

    public AmazonConnector() {
        add("w1", "Casio MTP-1302D-1A1 Analog Watch", "Casio", "MTP-1302D-1A1", "watches", 2495, URL, "https://placehold.co/200x200?text=Casio");
        add("w2", "Titan Neo Analog Watch", "Titan", "1730SM01", "watches", 3995, URL, "https://placehold.co/200x200?text=Titan");
        add("w3", "Fossil Grant Chronograph", "Fossil", "FS4736IE", "watches", 8995, URL, "https://placehold.co/200x200?text=Fossil");
        add("s1", "Nike Revolution 7 Running Shoes", "Nike", "FB2207-001", "shoes", 3695, URL, "https://placehold.co/200x200?text=Nike");
        add("s2", "Adidas Duramo SL Shoes", "Adidas", "IE7261", "shoes", 3299, URL, "https://placehold.co/200x200?text=Adidas");
        add("s3", "Puma Softride Enzo Shoes", "Puma", "37704701", "shoes", 2799, URL, "https://placehold.co/200x200?text=Puma");
        add("m1", "Samsung Galaxy S25 5G (12GB, 256GB)", "Samsung", "Galaxy S25", "mobiles", 74999, URL, "https://placehold.co/200x200?text=Galaxy+S25");
        add("m2", "Apple iPhone 16 (128GB)", "Apple", "iPhone 16", "mobiles", 79900, URL, "https://placehold.co/200x200?text=iPhone+16");
        add("m3", "OnePlus 13R 5G (12GB, 256GB)", "OnePlus", "13R", "mobiles", 42999, URL, "https://placehold.co/200x200?text=OnePlus+13R");
        add("m4", "Redmi Note 14 Pro 5G (8GB, 256GB)", "Redmi", "Note 14 Pro", "mobiles", 24999, URL, "https://placehold.co/200x200?text=Redmi+Note+14");
    }

    @Override
    public String storeName() {
        return "Amazon";
    }
}
