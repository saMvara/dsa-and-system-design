package com.neel.knowledge_hub.designpatterns;

public final class SingleTonClass {
    
    private volatile static SingleTonClass INSTANCE;

    private SingleTonClass() {}

    public synchronized static SingleTonClass getInstance() {
        synchronized(SingleTonClass.class) {
            if(INSTANCE == null) {
                INSTANCE = new SingleTonClass();
            }
        }
        return INSTANCE;
    }
}
