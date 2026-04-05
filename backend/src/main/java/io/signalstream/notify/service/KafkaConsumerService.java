package io.signalstream.notify.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService{
    private final SimpMessagingTemplate messagingTemplate;

    public KafkaConsumerService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @KafkaListener(topics = "notifications", groupId = "signal-group")
    public void listen(String message){
        System.out.println("Received message from Kafka: "+ message); //Push the message to any client listening to /topic/messages

        messagingTemplate.convertAndSend("/topic/messages", message);
    }
}