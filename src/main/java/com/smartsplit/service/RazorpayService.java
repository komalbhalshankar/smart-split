package com.smartsplit.service;

import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RazorpayService {

    @Value("${RAZORPAY_KEY_ID}")
    private String keyId;

    @Value("${RAZORPAY_KEY_SECRET}")
    private String secret;

    public String createPaymentLink(double amount, String email) throws Exception {

        RazorpayClient client = new RazorpayClient(keyId, secret);

        JSONObject data = new JSONObject();
        data.put("amount", (int)(amount * 100));
        data.put("currency", "INR");
        data.put("description", "SmartSplit Payment");
        data.put("customer", new JSONObject().put("email", email));

        PaymentLink link = client.paymentLink.create(data);

        return link.get("short_url");
    }
}
