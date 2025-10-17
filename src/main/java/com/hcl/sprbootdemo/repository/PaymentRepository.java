package com.hcl.sprbootdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hcl.sprbootdemo.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long>{

}
