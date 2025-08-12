package com.sc.bank.entity;

public abstract class Vehicle {

    private String owner;
    private String registrationNo;

    private String type;

    public String getOwner() {
        return owner;
    }

    public abstract void startEngine();
    public abstract void stopEngine();


    public void setOwner(String owner) {
        this.owner = owner;
    }

    public String getRegistrationNo() {
        return registrationNo;
    }

    public void setRegistrationNo(String registrationNo) {
        this.registrationNo = registrationNo;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    private String vehicleType;


}
