package com.chitkara.generics;

public class ApiResponse<T> {
    private boolean success;
    private T data;

    public void response(boolean success, T data){
        this.success = success;
        this.data =data;
    }
    public  T getData(){
        return this.data;
    }
}
