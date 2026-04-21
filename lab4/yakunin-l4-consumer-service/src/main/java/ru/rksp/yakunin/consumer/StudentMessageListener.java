package ru.rksp.yakunin.consumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class StudentMessageListener {

    private final StudentMessageRepository repository;

    @RabbitListener(queues = "${app.rabbitmq.queue}")
    public void receive(StudentMessage message) {
        StudentMessageEntity entity = new StudentMessageEntity();
        entity.setFullName(message.getFullName());
        entity.setPassport(message.getPassport());
        entity.setCreatedAt(message.getCreatedAt());

        repository.save(entity);

        log.info("Message saved to PostgreSQL: {}", message.getFullName());
    }
}
