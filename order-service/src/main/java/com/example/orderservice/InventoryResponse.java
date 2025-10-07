package com.example.orderservice;

public class InventoryResponse {
    private String data;
    private boolean fromCache;

    public InventoryResponse(String data, boolean fromCache) {
        this.data = data;
        this.fromCache = fromCache;
    }

    public InventoryResponse() {
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public boolean isFromCache() {
        return fromCache;
    }

    public void setFromCache(boolean fromCache) {
        this.fromCache = fromCache;
    }
}

