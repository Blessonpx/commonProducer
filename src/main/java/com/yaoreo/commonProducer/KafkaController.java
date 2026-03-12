package com.yaoreo.commonProducer;

import com.yaoreo.commonProducer.service.KafkaProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    @Autowired
    private KafkaProducerService producerService;

    @PostMapping("/send")
    public String sendMessage(@RequestBody String message) {

        producerService.sendMessage(message);

        return "Message sent to Kafka topic";
    }
}