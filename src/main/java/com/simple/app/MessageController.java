package com.simple.app;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final ProducerService producerService;

    public MessageController(ProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public String sendMessage() {
        Message message = new Message(
                UUID.randomUUID().toString(),
                "testing..."
        );
        producerService.sendMessage(message);
        return "Сообщение отправлено: " + message.getId();
    }
}
//    @RequestBody MessageRequest request

//class MessageRequest {
//    private String text;
//
//    public String getText() {
//        return text;
//    }
//
//    public void setText(String text) {
//        this.text = text;
//    }
//}
