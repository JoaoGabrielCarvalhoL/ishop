package br.com.joaogabriel.ishop.invoicing.config;

import io.minio.MinioClient;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BucketConfig {

    private final MinioPropsConfig minioProperties;

    public BucketConfig(MinioPropsConfig minioProperties) {
        this.minioProperties = minioProperties;
    }

    @Bean
    MinioClient bucketClient() {
        return MinioClient.builder()
                .endpoint(minioProperties.getUrl())
                .credentials(minioProperties.getAccessKey(), minioProperties.getSecretKey())
                .build();
    }
}
