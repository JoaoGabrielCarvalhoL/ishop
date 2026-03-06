package br.com.joaogabriel.ishop.invoicing.service.impl;

import br.com.joaogabriel.ishop.invoicing.bucket.BucketFile;
import br.com.joaogabriel.ishop.invoicing.config.MinioPropsConfig;
import br.com.joaogabriel.ishop.invoicing.exception.BusinessException;
import br.com.joaogabriel.ishop.invoicing.service.BucketService;
import io.minio.*;
import io.minio.errors.*;
import io.minio.http.Method;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.TimeUnit;

@Service
public class BucketServiceImpl implements BucketService {

    private final MinioClient minioClient;
    private final MinioPropsConfig minioProperties;
    private final Logger logger = LoggerFactory.getLogger(BucketServiceImpl.class);

    public BucketServiceImpl(MinioClient minioClient, MinioPropsConfig minioProperties) {
        this.minioClient = minioClient;
        this.minioProperties = minioProperties;
    }

    @Override
    public void upload(BucketFile file) {
        logger.info("Uploading file: {}", file.name());
        try {
            PutObjectArgs object = PutObjectArgs.builder()
                    .bucket(minioProperties.getBucketName())
                    .object(file.name())
                    .stream(file.stream(), file.size(), -1)
                    .contentType(file.contentType().toString())
                    .build();
            minioClient.putObject(object);
        } catch (Exception e) {
            throw new BusinessException("Failed to upload file at bucket.", e);
        }
    }

    @Override
    public String getUrl(String filename) {
        GetPresignedObjectUrlArgs object = GetPresignedObjectUrlArgs.builder()
                .method(Method.GET)
                .bucket(minioProperties.getBucketName())
                .object(filename)
                .expiry(7, TimeUnit.DAYS)
                .build();
        try {
            return minioClient.getPresignedObjectUrl(object);
        } catch (Exception e) {
            throw new BusinessException("Failed to get url presigned from file.", e);
        }

    }
}
