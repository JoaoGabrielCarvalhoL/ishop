package br.com.joaogabriel.shop.order.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.util.HexFormat;

@Component
public class GeneratorHMAC {

    private final String secret;

    public GeneratorHMAC(@Value("${ishop.orders.secret.key}") String secret) {
        this.secret = secret;
    }

    public String generate(String payload) throws Exception {
        Mac sha256Hmac = Mac.getInstance("HmacSHA256");
        SecretKeySpec secretKey = new SecretKeySpec(this.secret.getBytes(), "HmacSHA256");
        sha256Hmac.init(secretKey);
        byte[] hash = sha256Hmac.doFinal(payload.getBytes());
        return HexFormat.of().formatHex(hash);
    }

}
