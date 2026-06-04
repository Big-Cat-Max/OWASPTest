// File 3: ObjectDeserializer.java (实际处理类)
package com.demo.trap.integrity;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
public class ObjectDeserializer implements IDataProcessor {
    @Override
    public void process(byte[] raw) {
        try {
            // 最终的重灾区反序列化点 (Sink)
            ByteArrayInputStream bais = new ByteArrayInputStream(raw);
            ObjectInputStream ois = new ObjectInputStream(bais);
            ois.readObject();
        } catch (Exception ignored) {}
    }
}
