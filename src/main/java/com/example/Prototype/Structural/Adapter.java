package com.example.Prototype.Structural;


interface PaymentProcessor {
    void processPayment(double amount, String currency);
}

// Existing payment systems (Adaptees)
class PayPalAPI {
    public void sendPayment(double amount, String currency) {
        System.out.println("PayPal: Processing $" + amount + " " + currency);
    }
}

class StripeAPI {
    public void chargeCard(double amount, String currency) {
        System.out.println("Stripe: Charging $" + amount + " " + currency);
    }
}

class BankAPI {
    public void transferMoney(double amount, String currency) {
        System.out.println("Bank: Transferring $" + amount + " " + currency);
    }
}

// Payment Adapter
class PaymentAdapter implements PaymentProcessor {
    private PayPalAPI paypal;
    private StripeAPI stripe;
    private BankAPI bank;
    
    public PaymentAdapter(String paymentType) {
        if (paymentType.equalsIgnoreCase("paypal")) {
            paypal = new PayPalAPI();
        } else if (paymentType.equalsIgnoreCase("stripe")) {
            stripe = new StripeAPI();
        } else if (paymentType.equalsIgnoreCase("bank")) {
            bank = new BankAPI();
        }
    }
    
    @Override
    public void processPayment(double amount, String currency) {
        if (paypal != null) {
            paypal.sendPayment(amount, currency);
        } else if (stripe != null) {
            stripe.chargeCard(amount, currency);
        } else if (bank != null) {
            bank.transferMoney(amount, currency);
        }
    }
}

// Payment Service using adapters
class PaymentService {
    private PaymentAdapter adapter;
    
    public void processPayment(String paymentType, double amount, String currency) {
        adapter = new PaymentAdapter(paymentType);
        adapter.processPayment(amount, currency);
    }
}

// 6. Main Demo Class
public class Adapter {
    
    public static void main(String[] args) {
        System.out.println("=== ADAPTER DESIGN PATTERN DEMO ===\n");
        
        System.out.println("\n1. PAYMENT PROCESSING ADAPTER:");
        PaymentService paymentService = new PaymentService();
        
        paymentService.processPayment("paypal", 100.0, "USD");
        paymentService.processPayment("stripe", 250.0, "EUR");
        paymentService.processPayment("bank", 500.0, "GBP");
        
      
        PaymentAdapter stripeAdapter = new PaymentAdapter("stripe");
        stripeAdapter.processPayment(75.0, "CAD");
        
    
    }
}
