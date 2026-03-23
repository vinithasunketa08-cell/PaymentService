package com.ecommerce.PaymentService.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentServiceController {

	
	    @GetMapping("/{id}")
	    public String getPayment(@PathVariable int id) {
	    	System.out.println("Payment request recieved");
	        if (id % 2 == 0) {
	            throw new RuntimeException("Payment service failed!");
	        }
	        return "Payment successful for id: " + id;
	    }
	}

