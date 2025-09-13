package com.nt.service;

import com.nt.entity.BankAccount;

public interface IBankAccountmgmtService
{
public String openAccount(BankAccount account);
public String withdrawAmount(long acno,double amount);
public String depositAmount(long acno,double amount);
public BankAccount showAccountDetailsById(long acno);
		
}
