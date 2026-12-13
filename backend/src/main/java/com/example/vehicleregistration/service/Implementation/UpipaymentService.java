package com.example.vehicleregistration.service.Implementation;

import com.example.vehicleregistration.service.PaymentService;

public class UpipaymentService implements PaymentService {

    @Override
    public double calculatePaymentAmount() {
        return 0;
    }

    @Override
    public double processPayment(double amount) {
        // Implementation for processing UPI payment
        System.out.println("Processing UPI payment of amount: " + amount);
        return amount;
    }
}
