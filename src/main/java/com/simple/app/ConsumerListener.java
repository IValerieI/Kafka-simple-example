package com.simple.app;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ConsumerListener {

    private static final Logger logger = LoggerFactory.getLogger(ConsumerListener.class);

    @KafkaListener(
            topics = ProducerService.TOPIC,
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void listen(Message message) {
        logger.info("Сообщение получено: id={}, text={}, timestamp={}",
                message.getId(),
                message.getText(),
                message.getTimestamp());
    }
}
