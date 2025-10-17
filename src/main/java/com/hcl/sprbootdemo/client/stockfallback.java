package com.hcl.sprbootdemo.client;

import com.hcl.sprbootdemo.exception.InventoryServiceUnavailableException;
import org.springframework.stereotype.Component;

@Component
public class stockfallback implements StockClient{
    @Override
    public Integer generateStock() {
        throw new InventoryServiceUnavailableException("Inventory unavailable.");
    }
}
