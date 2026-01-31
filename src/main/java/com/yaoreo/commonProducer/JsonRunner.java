package com.yaoreo.commonProducer;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yaoreo.commonProducer.MyData;
import java.nio.file.Path;
import java.nio.file.Paths;
@Component
public class JsonRunner implements ApplicationRunner {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void run(ApplicationArguments args) throws Exception {
        
        if(
            args.containsOption("spring.input.json1") && 
            args.containsOption("token.url") && 
            args.containsOption("valid.url") && 
            args.containsOption("flag") && 
            args.containsOption("file.path")
        ){
            String jsonString = args.getOptionValues("spring.input.json1").get(0); // Or use args.getOptionValues("spring.application.json")
            MyData data = null;
            if (jsonString != null && !jsonString.isEmpty()) {
            // Map the JSON string to a Java object (POJO)
            data = objectMapper.readValue(jsonString, MyData.class);
            System.out.println("Processed JSON Data: " + data.getName() + " - " + data.getRole());
            }
            String url4Token= args.getOptionValues("token.url").get(0);
            String url4Out= args.getOptionValues("valid.url").get(0);
            String inFlag= args.getOptionValues("flag").get(0);
            String filePath= args.getOptionValues("file.path").get(0);
            Path validFilePath= Paths.get(filePath);
        }else{
            // Exception Handling
            System.out.println("No Arguments for all"); 
        }
    }
}