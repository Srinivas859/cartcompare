package com.pricecompare.api.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.pricecompare.api.connector.StoreConnector;
import com.pricecompare.api.connector.StoreItem;
import com.pricecompare.api.model.Category;
import com.pricecompare.api.model.Offer;
import com.pricecompare.api.model.PageResult;
import com.pricecompare.api.model.Product;

@Service
public class ProductService {

    private final List<StoreConnector> connectors;

    public ProductService(List<StoreConnector> connectors) {
        this.connectors = connectors;
    }

    public List<Category> getCategories() {
        return List.of(
                new Category("watches", "Watches"),
                new Category("shoes", "Shoes"),
                new Category("mobiles", "Mobiles"));
    }

    public List<Product> getPopular(String category) {
        return buildProducts().stream()
                .filter(p -> isBlank(category) || p.category().equals(category))
                .limit(4)
                .toList();
    }

    public PageResult<Product> search(String q, String category, int page, int size) {
        String term = q == null ? "" : q.trim().toLowerCase();
        List<Product> filtered = buildProducts().stream()
                .filter(p -> isBlank(category) || p.category().equals(category))
                .filter(p -> term.isEmpty()
                        || (p.brand() + " " + p.model() + " " + p.title()).toLowerCase().contains(term))
                .toList();

        int safePage = Math.max(page, 1);
        int safeSize = Math.max(size, 1);
        int total = filtered.size();
        int from = Math.min((safePage - 1) * safeSize, total);
        int to = Math.min(from + safeSize, total);
        int totalPages = Math.max(1, (int) Math.ceil(total / (double) safeSize));
        return new PageResult<>(filtered.subList(from, to), safePage, safeSize, total, totalPages);
    }

    public Optional<Product> getCompare(String id) {
        return buildProducts().stream().filter(p -> p.id().equals(id)).findFirst();
    }

    /**
     * Groups the same product across all stores by its key.
     * Later this is where brand + model code matching goes.
     */
    private List<Product> buildProducts() {
        Map<String, StoreItem> firstSeen = new LinkedHashMap<>();
        Map<String, List<Offer>> offersByKey = new LinkedHashMap<>();

        for (StoreConnector connector : connectors) {
            for (StoreItem item : connector.fetchAll()) {
                firstSeen.putIfAbsent(item.key(), item);
                offersByKey.computeIfAbsent(item.key(), k -> new ArrayList<>())
                        .add(new Offer(connector.storeName(), item.price(), item.url()));
            }
        }

        List<Product> products = new ArrayList<>();
        for (Map.Entry<String, StoreItem> entry : firstSeen.entrySet()) {
            StoreItem item = entry.getValue();
            List<Offer> offers = new ArrayList<>(offersByKey.get(entry.getKey()));
            offers.sort(Comparator.comparingInt(Offer::price));
            products.add(new Product(
                    item.key(), item.title(), item.brand(), item.model(), item.category(),
                    item.image(), offers, offers.get(0).price(), offers.size()));
        }
        return products;
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}
