package com.yaoreo.commonProducer;

import org.springframework.stereotype.Component;
import com.yaoreo.commonProducer.ProtocolProcessor;
import java.nio.file.Path;


@Component("just1-prot")
public class Protocol1 implements ProtocolProcessor{
    public void queueNodeCreator(){
        System.out.println("Inside Protocol :-  just1-prot");
    }

    public boolean checkFileFormat(Path csvFilePath){
        return true;
    }
}