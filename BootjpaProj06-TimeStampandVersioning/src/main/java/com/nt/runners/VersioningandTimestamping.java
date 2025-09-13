package com.nt.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.BankAccount;
import com.nt.service.IBankAccountmgmtService;

@Component
public class VersioningandTimestamping implements CommandLineRunner
{

	@Autowired
    private IBankAccountmgmtService service;
	
	@Override
	public void run(String... args) throws Exception {
		
		/*try {
			BankAccount acc = new BankAccount("raja",30000.0);
			String msg = service.openAccount(acc);
			System.out.println(msg);
		}
		catch(Exception e) {
			e.printStackTrace();
		}*/
		
		try {
			
			BankAccount account = service.showAccountDetailsById(100000000L);
			System.out.println(account);
			System.out.println("-------------------");
			String msg = service.withdrawAmount(100000000L, 200.0);
			System.out.println(msg);
			account = service.showAccountDetailsById(100000000L);
			System.out.println(account);
			System.out.println("modified for::"+account.getUpdateCount()+"times ,opened at::"+account.getCreatedOn()+"lastly Updated at"+account.getLastUpdatedOn());
			
			System.out.println("-------------------------------");
			String msg1 = service.depositAmount(100000000L, 100000);
			account = service.showAccountDetailsById(100000000L);
			System.out.println(account);
			System.out.println("modified for::"+account.getUpdateCount()+"times ,opened at::"+account.getCreatedOn()+"lastly Updated at"+account.getLastUpdatedOn());
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
	}

	}
