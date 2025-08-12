package com.sc.bank.inetrface;

public interface IBank {

    public  double performWithdraw(int accountNo,double amount);
    public  double performDeposit(int accountNo,double amount);


}
