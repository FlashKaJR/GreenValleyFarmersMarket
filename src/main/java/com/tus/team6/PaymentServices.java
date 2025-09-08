package com.tus.team6;

import com.paypal.api.payments.*;
import com.paypal.base.rest.*;
import java.util.*;
import javax.servlet.http.HttpServletRequest;

public class PaymentServices {
    private static final String CLIENT_ID = "AUOBtnSbltKWygOzDcAnFT6TfQco8LJ27NWNcZlHRfgHj5Lyy4zkPDvrn-u26-_koT0mYUwx3Aa8Umg7";
    private static final String CLIENT_SECRET = "EHqfPHHpM73FgkjUPJUWYmwrZvZ-7sj7ITZGK_2uRRMoFDiJjMFJL3XJb-iKStPKNuBeTSQJjbWgg2Hw";
    private static final String MODE = "sandbox";

    public String authorizePayment(double total) throws PayPalRESTException {
        Payer payer = new Payer();
        payer.setPaymentMethod("paypal");

        RedirectUrls redirectUrls = new RedirectUrls();
        int port = 8080; // Default port
        try {
            javax.faces.context.FacesContext facesContext = javax.faces.context.FacesContext.getCurrentInstance();
            if (facesContext != null) {
                javax.servlet.http.HttpServletRequest req = (HttpServletRequest) facesContext.getExternalContext().getRequest();
                port = req.getServerPort();
            }
        } catch (Exception e) {
            // fallback to default port
        }
        redirectUrls.setCancelUrl("http://localhost:" + port + "/gvfm/reservationDetails.xhtml");
        redirectUrls.setReturnUrl("http://localhost:" + port + "/gvfm/vendorDashboard.xhtml");

        Amount amount = new Amount();
        amount.setCurrency("EUR");
        amount.setTotal(String.format("%.2f", total));

        Transaction transaction = new Transaction();
        transaction.setAmount(amount);
        transaction.setDescription("Stall Reservation");

        List<Transaction> transactions = new ArrayList<>();
        transactions.add(transaction);

        Payment payment = new Payment();
        payment.setIntent("authorize");
        payment.setPayer(payer);
        payment.setTransactions(transactions);
        payment.setRedirectUrls(redirectUrls);

        APIContext apiContext = new APIContext(CLIENT_ID, CLIENT_SECRET, MODE);
        Payment approvedPayment = payment.create(apiContext);

        for (Links link : approvedPayment.getLinks()) {
            if (link.getRel().equalsIgnoreCase("approval_url")) {
                return link.getHref();
            }
        }
        return null;
    }
}