package org.nosulkora.designPatterns.structuralPatterns.proxy;

public class ProxyOrder implements Order{
    private String url;
    private RealOrder realOrder;

    public ProxyOrder(String url) {
        this.url = url;
    }

    @Override
    public void run() {
        if (realOrder == null) {
            realOrder = new RealOrder(url);
        }
        realOrder.run();
    }
}
