package com.sc.bank.entity;

public abstract class Account {

    private String owner;
    private int accountNo;
    private boolean flag;

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public int getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(int accountNo) {
        this.accountNo = accountNo;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    private double balance;

//    public abstract double performWithdraw(double amount);
//
//    public abstract double performDeposit(double amount);

}
