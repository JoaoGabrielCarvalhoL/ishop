package br.com.joaogabriel.ishop.invoicing.bucket;

import org.springframework.http.MediaType;

import java.io.InputStream;

public record BucketFile(String name, InputStream stream, MediaType contentType, long size) {
}
