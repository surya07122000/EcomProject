package com.hcl.sprbootdemo.service;

import com.hcl.sprbootdemo.payload.OrderDTO;

import jakarta.transaction.Transactional;

public interface OrderService {

	  @Transactional
	  OrderDTO placeOrder(String emailId, String address, 
			  String paymentMethod, String pgName, String pgPaymentId,
			  String pgStatus, String pgResponseMessage);

}
