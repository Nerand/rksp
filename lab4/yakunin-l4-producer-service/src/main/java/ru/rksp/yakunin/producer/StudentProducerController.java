package ru.rksp.yakunin.producer;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/producer/students")
@RequiredArgsConstructor
public class StudentProducerController {

    private final RabbitTemplate rabbitTemplate;

    @Value("${app.rabbitmq.exchange}")
    private String exchangeName;

    @Value("${app.rabbitmq.routing-key}")
    private String routingKey;

    @PostMapping
    public ResponseEntity<String> sendStudent(@RequestBody StudentMessage request) {
        request.setCreatedAt(java.time.Instant.now());
        rabbitTemplate.convertAndSend(exchangeName, routingKey, request);

        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body("Message sent to RabbitMQ");
    }
}
