package com.hotel.chambre_service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class ChambreProducer {

    private final RabbitTemplate rabbitTemplate;

    public ChambreProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void envoyerNotification(String message) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.RESERVATION_QUEUE, message);
        System.out.println("Message envoyé à RabbitMQ : " + message);
    }
}