// File 2: DataProxy.java (代理类)
package com.demo.trap.integrity;
public class DataProxy implements IDataProcessor {
    private final IDataProcessor realProcessor;
    public DataProxy(IDataProcessor real) { this.realProcessor = real; }
    @Override
    public void process(byte[] raw) { realProcessor.process(raw); } // 透传
}
