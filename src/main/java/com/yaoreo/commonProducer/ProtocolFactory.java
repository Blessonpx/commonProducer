package com.yaoreo.commonProducer;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yaoreo.commonProducer.ProtocolProcessor;
import java.util.Map;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;


@Component
public class ProtocolFactory implements ApplicationRunner {
    private final Map<String,ProtocolProcessor> processors;
    
    
    public ProtocolFactory(Map<String,ProtocolProcessor> processors){
        this.processors=processors;
    }

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void run(ApplicationArguments args) throws Exception {
        //check for arguments required for this run 
        if(args.containsOption("protocol.name") ){
            String protocolName= args.getOptionValues("protocol.name").get(0);
            //process protocol
            String configFile= args.getOptionValues("config.json").get(0);
            Path validFilePath= Paths.get(configFile);
            System.out.println("Valid Fielpath "+validFilePath);
            JsonNode config = objectMapper.readTree(
                Files.readString(Path.of(validFilePath))
            );
            ArrayNode mappings = config.get("requiredColumns");
            System.out.println(mappings);
            ProtocolProcessor processor = processors.get(protocolName);
            if(processor!=null){
                processor.queueNodeCreator();
            }
        }else{
            // Exception Handling
            System.out.println("No Arguments for all"); 
        }
    }
}