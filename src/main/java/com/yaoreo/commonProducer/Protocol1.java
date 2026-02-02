package com.yaoreo.commonProducer;

import org.springframework.stereotype.Component;
import com.yaoreo.commonProducer.ProtocolProcessor;
import java.nio.file.Path;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component("just1-prot")
public class Protocol1 implements ProtocolProcessor,ApplicationRunner{

    private final ObjectMapper objectMapper = new ObjectMapper();


    public void queueNodeCreator(){
        System.out.println("Inside Protocol :-  just1-prot");
    }

    public boolean checkFileFormat(Path csvFilePath){
        return true;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        if(args.containsOption("protocol.name") ){
            String configFile= args.getOptionValues("config.json").get(0);
            Path validFilePath= Paths.get(configFile);
            System.out.println("Valid Fielpath "+validFilePath);
            JsonNode config = objectMapper.readTree(validFilePath.toFile());
            JsonNode mappings = config.get("requiredColumns");
            System.out.println(mappings);
        }else{
            // Exception Handling
            System.out.println("No Arguments for all"); 
        }
    }
}