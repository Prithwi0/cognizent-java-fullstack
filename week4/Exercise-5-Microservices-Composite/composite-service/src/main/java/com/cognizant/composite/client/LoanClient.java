package com.cognizant.composite.client;

import com.cognizant.composite.model.LoanDetails;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "loan-service")
public interface LoanClient {

    @GetMapping("/loans/{number}")
    LoanDetails getLoan(@PathVariable String number);
}
