package br.com.joaogabriel.ishop.invoicing.service;

import br.com.joaogabriel.ishop.invoicing.model.Order;

public interface JasperReportsService {

    byte[] generateInvoiceReport(Order order);
}
