package com.pricecompare.api.connector;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(4)
public class MeeshoConnector extends MapStoreConnector {

    private static final String URL = "https://www.meesho.com/";

    public MeeshoConnector() {
        add("w1", "Casio MTP-1302D-1A1 Analog Watch", "Casio", "MTP-1302D-1A1", "watches", 2599, URL, "https://placehold.co/200x200?text=Casio");
        add("s1", "Nike Revolution 7 Men Running Shoes", "Nike", "FB2207-001", "shoes", 3899, URL, "https://placehold.co/200x200?text=Nike");
        add("s3", "Puma Softride Enzo Shoes", "Puma", "37704701", "shoes", 2899, URL, "https://placehold.co/200x200?text=Puma");
        add("m4", "Redmi Note 14 Pro 5G Smartphone", "Redmi", "Note 14 Pro", "mobiles", 25999, URL, "https://placehold.co/200x200?text=Redmi+Note+14");
    }

    @Override
    public String storeName() {
        return "Meesho";
    }
}
