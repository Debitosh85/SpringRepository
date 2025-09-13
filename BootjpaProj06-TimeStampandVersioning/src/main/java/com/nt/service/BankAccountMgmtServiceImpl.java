package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.nt.Repository.IBankAccountRepoSitory;
import com.nt.entity.BankAccount;

@Component	
public class BankAccountMgmtServiceImpl implements IBankAccountmgmtService
{
@Autowired
IBankAccountRepoSitory bankRepo;

	@Override
	public String openAccount(BankAccount account) {
		//save the object
		account.setCreatedBy(System.getProperty("os.name"));
		long idval = bankRepo.save(account).getAcno();
		return "Account no is opened having account number"+idval;
	}

	@Override
	public String withdrawAmount(long acno, double amount) {

		BankAccount account = bankRepo.findById(acno).orElseThrow(()->new IllegalArgumentException("invalid account number"));
        account.setBalance(account.getBalance()- amount);
        //Update the Object
        bankRepo.save(account);
		return "amount is Withdrawn from the account"+acno;
	}

	@Override
	public String depositAmount(long acno, double amount) {
		BankAccount account = bankRepo.findById(acno).orElseThrow(()->new IllegalArgumentException("Invalid Account number"));
		account.setBalance(amount);
		account.setUpDatedBy(System.getProperty("user.name"));
		bankRepo.save(account);
		
		return "amount is Deposited in the account no"+acno;
	}

	@Override
	public BankAccount showAccountDetailsById(long acno) {
		//Load Object
		BankAccount account = bankRepo.findById(acno).orElseThrow(()->new IllegalArgumentException("Invalid Account number"));
		return account;
	}

}
