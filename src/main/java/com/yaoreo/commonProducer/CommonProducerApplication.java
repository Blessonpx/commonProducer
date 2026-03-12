package com.yaoreo.commonProducer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;


@SpringBootApplication
@EnableKafka
public class CommonProducerApplication {

	public static void main(String[] args) {
		SpringApplication.run(CommonProducerApplication.class, args);
	}

}
