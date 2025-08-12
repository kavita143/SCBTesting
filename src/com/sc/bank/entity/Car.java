package com.sc.bank.entity;

import java.util.Scanner;

public  class Car extends Vehicle { // entity/bean

    private String brand;

    public String getBrand() {// getter / accessor
        return brand;
    }

    public void setBrand(String brand) { // setter/ mutator

        this.brand = brand;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {

        this.color = color;
    }

    public float getMilage() {
        return milage;
    }

    public void setMilage(float milage) {
        this.milage = milage;
    }

    private String color;
    private float milage;

    public Car(){
        super();
    }
    public Car(String brand){
    this.brand= brand;
    }

    public Car(String brand, String color, float milage) {
        this.brand = brand;
        this.color = color;
        this.milage = milage;
    }

    public Car(float milage,String brand, String color ) {
        this.brand = brand;
        this.color = color;
        this.milage = milage;
    }

    public String getDetails(){
        return "The car is getting driven" + "the color is"+this.color;
    }

    @Override
    public void startEngine() {
        System.out.println("car is getting started");
    }

    @Override
    public void stopEngine() {
        System.out.println("car is getting stopped");

    }

    @Override
    public void setOwner(String owner) {
        System.out.println("testing method overriding");
    }

    public static class Test {

        public static void displayTable(int n){

            for(int i=1;i<=10;i++){
                System.out.println(n*i);
            }
        }

        public static int[] sortArray(int[] arr){
           return new int[10];
        }

        public static void generateFibonacci(int n){

        }

        public static int[] reverseArray(int[] arr){
            return new int[10];
        }

        public static int getLargestNumber(int num1,int num2){
           return Math.max(num1, num2);
        }



        public static void main(String x[]) {


            Car c = new Car( "Fiat","black", 20);

        Car c1 = new Car();
        c1.setBrand("dffd");

            System.out.println(c.getBrand());
            System.out.println(c.brand);



            System.out.println(c.getDetails());

            Scanner scr = new Scanner(System.in);
            System.out.println("please enter the number");
            int a= scr.nextInt(); // local variable should be initilized if u want to use them

            displayTable(a);

            System.out.println(getLargestNumber(2,6));

        }

    }

    @Override
    public String toString() {
        return "Car{" +
                "brand='" + brand + '\'' +
                ", color='" + color + '\'' +
                ", milage=" + milage +
                '}';
    }
}
