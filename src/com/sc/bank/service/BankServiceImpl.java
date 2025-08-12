package com.sc.bank.service;

import com.sc.bank.entity.Account;
import com.sc.bank.entity.DebitAccount;
import com.sc.bank.exceptions.TestException;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.*;
import java.util.stream.Collectors;

public class BankServiceImpl implements IBankService{
    @Override
    public double performWithdraw(int accountNo, double amount, List<Account> list) {
        return 0;
    }

    @Override
    public double performDeposit(int accountNo, double amount, List<Account> list) {
        return 0;
    }

    @Override
    public double checkBalance(int accountNo, List<Account> list) throws TestException {

      Optional<Account> acc=list.stream().filter(x->x.getAccountNo()==accountNo).findFirst();

       if(acc.isEmpty())
           throw new TestException("account no is not found");
        return acc.get().getBalance();
    }
}
