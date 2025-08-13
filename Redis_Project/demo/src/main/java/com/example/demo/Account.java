package com.example.demo;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Account {

  @Id
  private Long accountId;
  private String owner;
  private BigDecimal balance;


  public Account() {
}
  public Account(Long accountId, String owner, BigDecimal balance) {
    this.accountId = accountId;
    this.owner = owner;
    this.balance = balance;
}
  public Long getAccountId() {
    return accountId;
  }
  public void setAccountId(Long accountId) {
    this.accountId = accountId;
  }
  public String getOwner() {
    return owner;
  }
  public void setOwner(String owner) {
    this.owner = owner;
  }
  public BigDecimal getBalance() {
    return balance;
  }
  public void setBalance(BigDecimal balance) {
    this.balance = balance;
  }
  @Override
  public String toString() {
    return "Account [accountId=" + accountId + ", owner=" + owner + ", balance=" + balance + "]";
  }

  


    
}
