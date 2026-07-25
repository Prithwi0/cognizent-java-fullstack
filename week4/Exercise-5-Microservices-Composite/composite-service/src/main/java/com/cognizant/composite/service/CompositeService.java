package com.cognizant.composite.service;

import com.cognizant.composite.client.AccountClient;
import com.cognizant.composite.client.CustomerClient;
import com.cognizant.composite.client.LoanClient;
import com.cognizant.composite.model.AccountDetails;
import com.cognizant.composite.model.CompositeResponse;
import com.cognizant.composite.model.CustomerDetails;
import com.cognizant.composite.model.LoanDetails;
import org.springframework.stereotype.Service;

@Service
public class CompositeService {

    private final CustomerClient customerClient;
    private final AccountClient accountClient;
    private final LoanClient loanClient;

    public CompositeService(CustomerClient customerClient, AccountClient accountClient, LoanClient loanClient) {
        this.customerClient = customerClient;
        this.accountClient = accountClient;
        this.loanClient = loanClient;
    }

    public CompositeResponse getCustomerDetails(Long id) {
        CustomerDetails customer = customerClient.getCustomer(id);
        AccountDetails account = accountClient.getAccount("00987987973432");
        LoanDetails loan = loanClient.getLoan("H00987987972342");

        return new CompositeResponse(id, customer != null ? customer.getName() : "Unknown", account, loan);
    }
}
