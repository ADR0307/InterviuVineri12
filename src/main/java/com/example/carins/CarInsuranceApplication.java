package com.example.carins;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class CarInsuranceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CarInsuranceApplication.class, args);
    }
}

//fetch("http://localhost:8080/api/cars/1/claims", {
//	  method: "POST",
//	  headers: { "Content-Type": "application/json" },
//	  body: JSON.stringify({
//	    claimDate: "2025-09-03",
//	    description: "Accident minor",
//	    amount: 600.00
//	  })
//	})
//	.then(res => res.json())
//	.then(console.log)
//	.catch(console.error);