package com.yaoreo.commonProducer;

import java.nio.file.Path;

public interface ProtocolProcessor{
    void queueNodeCreator();
    boolean checkFileFormat(Path csvFilePath);
    void abstract run();
}