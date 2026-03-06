package br.com.joaogabriel.ishop.logistics.service;

public interface OrderSubmissionService {

    void send(Long orderId, String urlNF);
}
