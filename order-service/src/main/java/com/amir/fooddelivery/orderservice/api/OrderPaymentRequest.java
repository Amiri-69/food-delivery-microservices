package com.amir.fooddelivery.orderservice.api;

import com.amir.fooddelivery.api.http.payment.PaymentMethod;

public record OrderPaymentRequest(
        PaymentMethod paymentMethod
) {}
