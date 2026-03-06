package br.com.joaogabriel.ishop.invoicing.service.impl;

import br.com.joaogabriel.ishop.invoicing.bucket.BucketFile;
import br.com.joaogabriel.ishop.invoicing.model.Order;
import br.com.joaogabriel.ishop.invoicing.publisher.InvoicePublisher;
import br.com.joaogabriel.ishop.invoicing.service.BucketService;
import br.com.joaogabriel.ishop.invoicing.service.GeneratorNFService;
import br.com.joaogabriel.ishop.invoicing.service.JasperReportsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.time.LocalDateTime;

@Service
public class GeneratorNFServiceImpl implements GeneratorNFService {

    private final Logger logger = LoggerFactory.getLogger(GeneratorNFServiceImpl.class);
    private final JasperReportsService jasperReportsService;
    private final BucketService bucketService;
    private final InvoicePublisher  invoicePublisher;

    public GeneratorNFServiceImpl(JasperReportsService jasperReportsService, BucketService bucketService, InvoicePublisher invoicePublisher) {
        this.jasperReportsService = jasperReportsService;
        this.bucketService = bucketService;
        this.invoicePublisher = invoicePublisher;
    }

    @Override
    public void generate(Order order) {
        logger.debug("Generating report by order {}", order);
        byte[] bytes = this.jasperReportsService.generateInvoiceReport(order);
        String filename = String.format("invoice_order_%d_%s.pdf", order.id(),
                LocalDateTime.now());
        BucketFile bucketFile = new BucketFile(filename,
                new ByteArrayInputStream(bytes), MediaType.APPLICATION_PDF, bytes.length);
        this.bucketService.upload(bucketFile);
        String url = bucketService.getUrl(filename);
        this.invoicePublisher.publish(order, url);
    }
}
