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
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.io.IOException;
import java.io.BufferedReader;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import java.io.Reader;
import java.util.Map;
import java.util.stream.Collectors;


@Component("just1-prot")
public class Protocol1 implements ProtocolProcessor,ApplicationRunner{

    private final ObjectMapper objectMapper = new ObjectMapper();


    public void queueNodeCreator(){
        System.out.println("Inside Protocol :-  just1-prot");
    }

    public boolean checkFileFormat(Path csvFilePath, List<String> requiredColumns) {

    Set<String> requiredHeaders = requiredColumns.stream()
            .map(String::trim)
            .map(String::toLowerCase)
            .collect(Collectors.toSet());

    try (Reader reader = Files.newBufferedReader(csvFilePath);
         CSVParser parser = CSVFormat.DEFAULT
                 .withFirstRecordAsHeader()
                 .withTrim()
                 .parse(reader)) {

        Map<String, Integer> headerMap = parser.getHeaderMap();

        Set<String> fileHeaders = headerMap.keySet().stream()
                .map(String::trim)
                .map(String::toLowerCase)
                .collect(Collectors.toSet());

        return fileHeaders.containsAll(requiredHeaders);

    } catch (IOException e) {
        e.printStackTrace();
        return false;
    }
}
/*



    public boolean checkFileFormat(Path csvFilePath,List<String> requiredColumns){
        Set<String> requiredHeaders = new HashSet<>(requiredColumns);
        try{
            String headerLine = Files.lines(csvFilePath).findFirst().orElse(null);
            if (headerLine == null || headerLine.isEmpty()) {
                return false; // Empty file or missing header
            }
            Set<String> fileHeaders = new HashSet<>();
            for (String column : headerLine.split(",")) {
                fileHeaders.add(column.trim());
            }
            return fileHeaders.containsAll(requiredHeaders);
        } catch (IOException e) {
            e.printStackTrace();
            return false; // On any read error, return false
        }
    }
*/

private ObjectNode applyMapping(JsonNode mappingNode, CSVRecord record) {
    ObjectNode result = objectMapper.createObjectNode();

    mappingNode.fields().forEachRemaining(entry -> {
        String key = entry.getKey();
        JsonNode value = entry.getValue();

        if (value.isTextual() && value.asText().startsWith("${")) {
            String column = value.asText()
                    .replace("${", "")
                    .replace("}", "");
            result.put(key, record.get(column));
        } else if (value.isObject()) {
            result.set(key, applyMapping(value, record));
        }else {
            result.set(key, value);
        }
    });

    return result;
}

    @Override
    public void run(ApplicationArguments args) throws Exception {
        if(args.containsOption("protocol.name") ){
            String configFile= args.getOptionValues("config.json").get(0);
            // Get Config File 
            Path validFilePath= Paths.get(configFile);
            System.out.println("Valid Fielpath "+validFilePath);
            // Fetch required Columns
            JsonNode config = objectMapper.readTree(validFilePath.toFile());
            JsonNode reqColumns = config.get("requiredColumns");
            // Get Input CSV File path 
            String filePath= args.getOptionValues("file.path").get(0);
            Path validCsvFilePath= Paths.get(filePath);
            //System.out.println(mappings);
            String url4Token= config.get("token.url").asText();
            String url4Out= config.get("valid.url").asText();
            String inFlag= config.get("flag").asText();
            System.out.println(url4Token+"|"+url4Out+"|"+inFlag);
            // Check if the input file at input.file has valid columns 
            List<String> requiredColumns = new ArrayList<>();
            if (reqColumns != null && reqColumns.isArray()) {
                for (JsonNode node : reqColumns) {
                    requiredColumns.add(node.asText());
                }
            } else {
                throw new IllegalArgumentException("requiredColumns must be an array of strings");
            }
            if(checkFileFormat(validCsvFilePath,requiredColumns)){
                //Use CSV Commons to parse rather than line by Line Conversion
                JsonNode json1 = config.get("json1");


                ArrayNode outputArray = objectMapper.createArrayNode();
                try (Reader reader = Files.newBufferedReader(validCsvFilePath);
                CSVParser parser = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(reader)) {
                    // use parser here
                    for (CSVRecord record : parser) {
                        ObjectNode jsonObject = applyMapping(json1, record);
                        outputArray.add(jsonObject);
                    }
                }
                System.out.println(outputArray);
                // System.out.println("All required columns present in the csv file ");
                // Now read the CSV file line-by-line except the top line.
                // Now post that form the JSON with help of the JSON configuration attached in the external JSON.

                /*
                try (BufferedReader reader =Files.newBufferedReader(validCsvFilePath)){
                    String inputLine;
                    int lineNumber =0;
                    while((inputLine=reader.readLine())!=null){
                        lineNumber++;
                        if(lineNumber==1) continue;
                        System.out.println(inputLine);
                    }
                }catch(Exception e){
                    System.err.println("Error while Iterating over file");
                }
                */
            }else{
                System.err.println("Error in FIle ");
            }
        }else{
            // Exception Handling
            System.out.println("No Arguments for all"); 
        }
    }
}