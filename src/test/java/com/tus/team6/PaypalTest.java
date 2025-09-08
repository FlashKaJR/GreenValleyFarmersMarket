package com.tus.team6;

import org.junit.jupiter.api.Test;

import com.paypal.base.rest.PayPalRESTException;

import static org.junit.jupiter.api.Assertions.*;

public class PaypalTest {
    @Test
    public void testAuthorizePaymentReturnsApprovalUrl() throws PayPalRESTException{
        PaymentServices paymentServices = new PaymentServices();
        double testAmount = 10.00;
        String approvalUrl = paymentServices.authorizePayment(testAmount);
        assertNotNull(approvalUrl);
        assertTrue(approvalUrl.startsWith("https://www.sandbox.paypal.com/"));
    }
    
    // The rest in reservation cant really be tested without Mockito
}