package com.examly.springapp.service;

import com.examly.springapp.model.PurchaseOrderItem;
import java.util.List;

public interface PurchaseOrderItemService {
    PurchaseOrderItem save(PurchaseOrderItem item);
    List<PurchaseOrderItem> findByOrderId(Long orderId);
}