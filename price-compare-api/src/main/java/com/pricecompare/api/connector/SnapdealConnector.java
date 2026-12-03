package com.pricecompare.api.connector;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(3)
public class SnapdealConnector extends MapStoreConnector {

    private static final String URL = "https://www.snapdeal.com/";

    public SnapdealConnector() {
        add("w1", "Casio MTP-1302D Men Analog Watch", "Casio", "MTP-1302D-1A1", "watches", 2650, URL, "https://placehold.co/200x200?text=Casio");
        add("w2", "Titan Neo 1730SM01 Watch", "Titan", "1730SM01", "watches", 4050, URL, "https://placehold.co/200x200?text=Titan");
        add("s2", "Adidas Duramo SL Sports Shoes", "Adidas", "IE7261", "shoes", 3450, URL, "https://placehold.co/200x200?text=Adidas");
        add("s3", "Puma Softride Enzo Running Shoes", "Puma", "37704701", "shoes", 2650, URL, "https://placehold.co/200x200?text=Puma");
        add("m3", "OnePlus 13R 5G Smartphone", "OnePlus", "13R", "mobiles", 44500, URL, "https://placehold.co/200x200?text=OnePlus+13R");
        add("m4", "Redmi Note 14 Pro 5G", "Redmi", "Note 14 Pro", "mobiles", 25499, URL, "https://placehold.co/200x200?text=Redmi+Note+14");
    }

    @Override
    public String storeName() {
        return "Snapdeal";
    }
}
