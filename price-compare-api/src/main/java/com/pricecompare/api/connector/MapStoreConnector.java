package com.pricecompare.api.connector;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/** Base class that keeps a sample HashMap of items for one store. */
public abstract class MapStoreConnector implements StoreConnector {

    private final Map<String, StoreItem> data = new LinkedHashMap<>();

    protected void add(String key, String title, String brand, String model,
                       String category, int price, String url, String image) {
        data.put(key, new StoreItem(key, title, brand, model, category, price, url, image));
    }

    @Override
    public Collection<StoreItem> fetchAll() {
        return data.values();
    }
}
