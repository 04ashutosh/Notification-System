package io.signalstream.notify.controller;

import io.signalstream.notify.service.KafkaProducerService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*") //Allow frontend to call this
public class MessageController{
    private final KafkaProducerService producerService;

    public MessageController(KafkaProducerService producerService){
        this.producerService = producerService;
    }

    @PostMapping("/send")
    public String sendMessage(@RequestBody String message){
        producerService.sendMessage(message);
        return "Message sent to Kafka: "+message;
    }
}