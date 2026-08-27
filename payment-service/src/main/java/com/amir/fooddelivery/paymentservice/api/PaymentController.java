package com.amir.fooddelivery.paymentservice.api;

import com.amir.fooddelivery.api.http.payment.CreatePaymentRequestDto;
import com.amir.fooddelivery.api.http.payment.CreatePaymentResponseDto;
import com.amir.fooddelivery.paymentservice.domain.PaymentService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@AllArgsConstructor
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public CreatePaymentResponseDto createPayment(
            @RequestBody CreatePaymentRequestDto request
    ) {
        log.info("Received request: paymentRequest={}", request);
        return paymentService.makePayment(request);
    }

}
