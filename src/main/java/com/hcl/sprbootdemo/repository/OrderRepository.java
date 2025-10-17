package com.hcl.sprbootdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hcl.sprbootdemo.entity.Order;


public interface OrderRepository  extends JpaRepository<Order, Long>{

}
