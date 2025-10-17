package com.hcl.sprbootdemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.sprbootdemo.payload.OrderDTO;
import com.hcl.sprbootdemo.payload.OrderRequestDTO;
import com.hcl.sprbootdemo.service.OrderService;

@RestController
@RequestMapping("/api/public")
public class OrderController {
	
	@Autowired
    private OrderService orderService;
	@PostMapping("/order/users/payments/{paymentMethod}")
    public ResponseEntity<OrderDTO> orderProducts(@PathVariable String paymentMethod, 
    		@RequestBody OrderRequestDTO orderRequestDTO) {
     
    	 String emailId = "admin@example.com";
        System.out.println("orderRequestDTO DATA: " + orderRequestDTO);
        OrderDTO order = orderService.placeOrder(emailId,
                orderRequestDTO.getAddress(),
                paymentMethod,
                orderRequestDTO.getPgName(),
                orderRequestDTO.getPgPaymentId(),
                orderRequestDTO.getPgStatus(),
                orderRequestDTO.getPgResponseMessage()
        );
        return new ResponseEntity<>(order, HttpStatus.CREATED);
    }
	
	

}
