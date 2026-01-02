package com.neel.knowledge_hub.datastructure;

public class MyArray<T> {
    private Object[] data = {};
    private int size;
    private static final int DEFAULT_CAPACITY = 10;

    public MyArray() {
        data = new Object[DEFAULT_CAPACITY];
        size =  0;
    }

    public MyArray(int customSize) {
        data = new Object[customSize];
        size =  0;
    }

    public void add(T obj) {
        if(size == data.length) {
            throw new RuntimeException("Array has reached its maximum size");
        }

        data[size] = obj;
        size++;
    }

    public void add(int index, T obj) {
        if(size == data.length) {
            throw new RuntimeException("Array has reached its maximum size");
        }

        for(int i=size; i>index; i--) {
            data[i]=data[i-1];
        }
        data[index] = obj; 
        size++;
    }

    public void remove(int index) {
        if(index >= size || index < 0 ) {
            throw new RuntimeException("Provide valid index");
        }

        for(int i=index; i<size-1; i++) {
            data[i] = data[i+1];
        }
        data[size-1] = null;
        size--;
    }

    public void print() {
        for(int i=0; i<size; i++) {
            System.out.println(data[i]);
        }
    }

    public T get(int index) {
        return (T) data[index];
    }

    public int get(T obj) {
        for(int i=0;i<size;i++) {
            if(data[i].equals(obj)) return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        MyArray<String> arr = new MyArray<>(5);
        arr.add("Hello");
        arr.add("World");
        arr.add("My");
        arr.add("Rules");
        arr.remove(1);
        //arr.print();

        //Add at index
        arr = new MyArray<>(4);
        arr.add("Hello");
        arr.add("World");
        arr.add("Final");
        arr.add(0, "New"); 
        arr.print();
        //System.out.println("Array at index :" + arr.get(1));
        System.out.println("Find array element by value: " + arr.get("World"));
    }
}
