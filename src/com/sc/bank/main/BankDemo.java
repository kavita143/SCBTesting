package com.sc.bank.main;

import com.sc.bank.entity.Account;
import com.sc.bank.entity.DebitAccount;
import com.sc.bank.inetrface.IBank;

import java.util.Scanner;

public class BankDemo {


    public static void main(String args[]){

        Scanner scr = new Scanner(System.in);
        String s1= "abc";
        s1.concat("def");//
        StringBuffer sb = new StringBuffer("hello");
        sb.append(" world");
        String s2=s1.toLowerCase(); // ABC
        System.out.println(s1==s2); //ABC /abc/ null
       // String s2= new String("abc");

      //  new DebitAccount();// password=null,accountNo=0, owner=null, balance=0
        DebitAccount acc= new DebitAccount();
        System.out.println(acc.performWithdraw(10001,23324));
        System.out.println(acc.getBalance());

        DebitAccount[] arr = new DebitAccount[10];
        arr[0]= acc;


        for(DebitAccount db:arr){
            System.out.println(db);
        }
    }
}
