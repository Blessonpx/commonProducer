package com.yaoreo.commonProducer;

import java.nio.file.Path;
import org.springframework.boot.ApplicationArguments;

public interface ProtocolProcessor{
    void queueNodeCreator();
    boolean checkFileFormat(Path csvFilePath,List<String> requiredColumns);
    void run(ApplicationArguments args)  throws Exception ;
}