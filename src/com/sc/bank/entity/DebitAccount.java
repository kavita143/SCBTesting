package com.sc.bank.entity;

import com.sc.bank.inetrface.IBank;

public class DebitAccount extends Account  implements IBank {

public DebitAccount(Account act){

}

public DebitAccount(){

}

public DebitAccount(int accountNo){

}
    private static int count=0;

    static{
        count=0;
    }

    public static int getCount() {
        return count;
    }

    public static void setCount(int count) {
        DebitAccount.count = count;
    }

    public String getPassword() {
        return password;
    }

//    public void setPassword(String password) {
//        this.password = password;
//    }

    private final String password="password";


    @Override
    public  double performWithdraw(int accountNo, double amount) {
        return 0;
    }

    @Override
    public double performDeposit(int accountNo, double amount) {
        return 0;
    }

    @Override
    public String toString() {
        return "DebitAccount{" +
                "password='" + password + '\'' + "owner "+getOwner()+"balance "+getBalance()+
                '}';
    }
}
