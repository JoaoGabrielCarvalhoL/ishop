package br.com.joaogabriel.ishop.invoicing.service;

import br.com.joaogabriel.ishop.invoicing.bucket.BucketFile;

import java.io.IOException;

public interface BucketService {

    void upload(BucketFile bucketFile);

    String getUrl(String filename);
}
