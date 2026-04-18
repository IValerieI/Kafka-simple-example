package com.simple.app;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class ProducerService {

    private static final Logger logger = LoggerFactory.getLogger(ProducerService.class);
    public static final String TOPIC = "demo-topic";

    private final KafkaTemplate<String, Message> kafkaTemplate;

    public ProducerService(KafkaTemplate<String, Message> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(Message message) {
        CompletableFuture<SendResult<String, Message>> future = kafkaTemplate.send(TOPIC, message.getId(), message);

        future.whenComplete((result, exception) -> {
            if (exception == null) {
                logger.info("Сообщение отправлено: id={}, topic={}, partition={}, offset={}",
                        message.getId(),
                        result.getRecordMetadata().topic(),
                        result.getRecordMetadata().partition(),
                        result.getRecordMetadata().offset());
            } else {
                logger.error("Ошибка отправки сообщения: {}", message.getId(), exception);
            }
        });
    }
}

