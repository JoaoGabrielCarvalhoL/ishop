package br.com.joaogabriel.ishop.invoicing.service.impl;

import br.com.joaogabriel.ishop.invoicing.exception.BusinessException;
import br.com.joaogabriel.ishop.invoicing.model.Order;
import br.com.joaogabriel.ishop.invoicing.service.GeneratorNFService;
import br.com.joaogabriel.ishop.invoicing.service.JasperReportsService;
import br.com.joaogabriel.ishop.invoicing.subscriber.representation.OrderDetail;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

@Service
public class JavaReportsServiceImpl implements JasperReportsService {

    private final Logger logger = LoggerFactory.getLogger(JavaReportsServiceImpl.class);
    private final Resource invoiceReport;
    private final Resource imageLogo;

    public JavaReportsServiceImpl(@Value("classpath:reports/invoice.jrxml") Resource invoiceReport,
                                  @Value("classpath:reports/logo-ishop.png") Resource imageLogo) {
        this.invoiceReport = invoiceReport;
        this.imageLogo = imageLogo;
    }

    public byte[] generateInvoiceReport(Order order) {
        logger.info("Generating Invoice Report to order: {}", order);
        Map<String, Object> props = getPropsFromOrder(order);
        JRBeanCollectionDataSource collectionDataSource = new JRBeanCollectionDataSource(order.items());

        try (InputStream inputStream = invoiceReport.getInputStream()) {
            JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, props, collectionDataSource);
            logger.info("Invoice generated successfully.");
            return JasperExportManager.exportReportToPdf(jasperPrint);

        } catch (Exception ex) {
            throw new BusinessException("Failed to generate the report.", ex);
        }
    }

    private Map<String, Object> getPropsFromOrder(Order order) {
        Map<String, Object> props = new HashMap<>();
        try {
            props.put("LOGO", imageLogo.getFile().getAbsolutePath());
            props.put("NAME", order.customer().name());
            props.put("DOCUMENT", order.customer().document());
            props.put("STREET", order.customer().street());
            props.put("HOUSE_NUMBER", order.customer().houseNumber());
            props.put("NEIGHBORHOOD", order.customer().neighborhood());
            props.put("MAIL", order.customer().mail());
            props.put("CELLPHONE", order.customer().cellphone());
            props.put("ORDER_DATA", order.data());
            props.put("TOTAL", order.total());
            return props;
        } catch (IOException e) {
            throw new BusinessException("Failed to generate the report.", e);
        }
    }
}
