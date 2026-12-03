package com.pricecompare.api.connector;

import java.util.Collection;

/**
 * One connector per store. Today each connector reads a sample HashMap.
 * Later, only the body of fetchAll() changes to call the real source.
 */
public interface StoreConnector {

    String storeName();

    Collection<StoreItem> fetchAll();
}
