package com.sc.bank.main;

import com.sc.bank.entity.Car;
import com.sc.bank.entity.CarImpl;
import com.sc.bank.entity.Vehicle;
import com.sc.bank.inetrface.IVehicle;

public class Test {


    public static void main(String args[]){

        IVehicle v = new CarImpl();
        v.startEngine();
        v.test();
        Vehicle c = new Car(); // initalizes the instance variable with default values
        System.out.println(c);

        System.out.println(c.getOwner());
    }
}
