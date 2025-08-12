package com.sc.bank.inetrface;

public interface IVehicle {

    public  void startEngine();
    public void stopEngine();


    public default void test(){
        System.out.println("default method");
    }
}
