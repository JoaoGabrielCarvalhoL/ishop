package br.com.joaogabriel.ishop.invoicing.controller;

import br.com.joaogabriel.ishop.invoicing.bucket.BucketFile;
import br.com.joaogabriel.ishop.invoicing.exception.BusinessException;
import br.com.joaogabriel.ishop.invoicing.service.BucketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

@RestController
@RequestMapping("/upload")
public class BucketController {

    private final BucketService bucketService;

    public BucketController(BucketService bucketService) {
        this.bucketService = bucketService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BusinessException("File must not be empty.");
        }

        try {
            String contentType = Optional.ofNullable(file.getContentType())
                    .orElse(MediaType.APPLICATION_OCTET_STREAM_VALUE);

            BucketFile bucketFile = new BucketFile(file.getOriginalFilename(), file.getInputStream(),
                    MediaType.valueOf(contentType), file.getSize());
            this.bucketService.upload(bucketFile);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("File uploaded successfully");
        } catch (IOException e) {
            throw new BusinessException("Failed to read uploaded file", e);
        }
    }

    @GetMapping
    public ResponseEntity<String> getFileByFilename(@RequestParam("filename") String filename) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(this.bucketService.getUrl(filename));
    }
}
