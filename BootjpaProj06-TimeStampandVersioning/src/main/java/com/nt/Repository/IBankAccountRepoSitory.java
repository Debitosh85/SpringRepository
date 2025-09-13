package com.nt.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.BankAccount;

public interface IBankAccountRepoSitory extends JpaRepository<BankAccount, Long>
{
         
}
