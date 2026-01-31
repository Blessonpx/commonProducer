package com.yaoreo.commonProducer;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yaoreo.commonProducer.MyData;

@Component
public class JsonRunner implements ApplicationRunner {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void run(ApplicationArguments args) throws Exception {
        
        if(args.containsOption("spring.input.json1")){
            String jsonString = args.getOptionValues("spring.input.json1").get(0); // Or use args.getOptionValues("spring.application.json")
            if (jsonString != null && !jsonString.isEmpty()) {
            // Map the JSON string to a Java object (POJO)
            MyData data = objectMapper.readValue(jsonString, MyData.class);
            System.out.println("Processed JSON Data: " + data.getName() + " - " + data.getRole());
            }
        }
    }
}