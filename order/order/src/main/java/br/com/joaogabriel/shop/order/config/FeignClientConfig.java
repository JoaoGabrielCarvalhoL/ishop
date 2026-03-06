package br.com.joaogabriel.shop.order.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients(basePackages = "br.com.joaogabriel.shop.order.client")
public class FeignClientConfig {
}
