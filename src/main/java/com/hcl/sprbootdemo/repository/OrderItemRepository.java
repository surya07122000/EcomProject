package com.hcl.sprbootdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hcl.sprbootdemo.entity.OrderItem;

public interface OrderItemRepository  extends JpaRepository<OrderItem, Long>{

}
