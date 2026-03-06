package br.com.joaogabriel.shop.order.service;

import br.com.joaogabriel.shop.order.model.enums.Status;
import br.com.joaogabriel.shop.order.publisher.representation.UpdatePaymentOrderStatus;

public interface OrderStatusService {

    void updateStatus(UpdatePaymentOrderStatus updatePaymentOrderStatus);
}
