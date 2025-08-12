package com.sc.bank.service;

import com.sc.bank.entity.Account;
import com.sc.bank.exceptions.TestException;

import java.util.List;


public interface IBankService {

    public double performWithdraw(int accountNo, double amount, List<Account> list) ;

    public double performDeposit(int accountNo, double amount, List<Account> list);

    public double checkBalance(int accountNo, List<Account> list) throws TestException;

}
