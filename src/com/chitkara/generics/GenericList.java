package com.chitkara.generics;
public class GenricList <T>{
    private T[] items =(T[]) new Object[10];
    private int count;

    public void add(T item){
        items[count] = item;
        count++;
    }
    public T get(int index){
        return items[index];
    }


}
