package com.pricecompare.api.connector;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
public class FlipkartConnector extends MapStoreConnector {

    private static final String URL = "https://www.flipkart.com/";

    public FlipkartConnector() {
        add("w1", "CASIO MTP-1302D-1A1 Enticer Analog Watch", "Casio", "MTP-1302D-1A1", "watches", 2395, URL, "https://placehold.co/200x200?text=Casio");
        add("w2", "TITAN 1730SM01 Neo Analog Watch", "Titan", "1730SM01", "watches", 4195, URL, "https://placehold.co/200x200?text=Titan");
        add("w3", "FOSSIL FS4736IE Grant Watch", "Fossil", "FS4736IE", "watches", 8499, URL, "https://placehold.co/200x200?text=Fossil");
        add("s1", "NIKE Revolution 7 Running Shoes For Men", "Nike", "FB2207-001", "shoes", 3795, URL, "https://placehold.co/200x200?text=Nike");
        add("s2", "ADIDAS Duramo SL Running Shoes", "Adidas", "IE7261", "shoes", 3199, URL, "https://placehold.co/200x200?text=Adidas");
        add("m1", "SAMSUNG Galaxy S25 5G (Icy Blue, 256 GB)", "Samsung", "Galaxy S25", "mobiles", 72999, URL, "https://placehold.co/200x200?text=Galaxy+S25");
        add("m2", "Apple iPhone 16 (Black, 128 GB)", "Apple", "iPhone 16", "mobiles", 77900, URL, "https://placehold.co/200x200?text=iPhone+16");
        add("m3", "OnePlus 13R (Nebula Noir, 256 GB)", "OnePlus", "13R", "mobiles", 43999, URL, "https://placehold.co/200x200?text=OnePlus+13R");
    }

    @Override
    public String storeName() {
        return "Flipkart";
    }
}
