package com.cognizant.composite.service;

import com.cognizant.composite.client.AccountClient;
import com.cognizant.composite.client.CustomerClient;
import com.cognizant.composite.client.LoanClient;
import com.cognizant.composite.model.AccountDetails;
import com.cognizant.composite.model.CompositeResponse;
import com.cognizant.composite.model.CustomerDetails;
import com.cognizant.composite.model.LoanDetails;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class CompositeServiceTest {

    @Test
    void shouldBuildCompositeResponseFromRemoteServices() {
        CustomerClient customerClient = mock(CustomerClient.class);
        AccountClient accountClient = mock(AccountClient.class);
        LoanClient loanClient = mock(LoanClient.class);

        when(customerClient.getCustomer(1L)).thenReturn(new CustomerDetails(1L, "Alice"));
        when(accountClient.getAccount("00987987973432")).thenReturn(new AccountDetails("00987987973432", "Savings", 5000.0));
        when(loanClient.getLoan("H00987987972342")).thenReturn(new LoanDetails("H00987987972342", "Car", 400000, 3258, 18));

        CompositeService compositeService = new CompositeService(customerClient, accountClient, loanClient);

        CompositeResponse response = compositeService.getCustomerDetails(1L);

        assertEquals(1L, response.getCustomerId());
        assertEquals("Alice", response.getCustomerName());
        assertNotNull(response.getAccount());
        assertNotNull(response.getLoan());
    }
}
