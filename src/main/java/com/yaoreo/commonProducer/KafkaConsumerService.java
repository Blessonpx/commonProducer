package com.yaoreo.commonProducer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(
            topics = "${kafka.consumer.topic}",
            groupId = "inline-worker-group"
    )
    public void processMessage(String message) throws InterruptedException {

        System.out.println("Received message: " + message);

        System.out.println("Processing message...");

        // Simulate processing
        Thread.sleep(3 * 60 * 1000); // 10 minutes

        System.out.println("Finished processing message: " + message);
    }
}