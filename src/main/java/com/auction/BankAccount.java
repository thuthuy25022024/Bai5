package com.auction;

/**
 * BankAccount – minh hoa class co nhieu branches de demo JaCoCo.
 *
 * Moi method co it nhat 2 branches (happy path + exception/edge case),
 * tat ca duoc cover boi BankAccountTest.java de dat >= 80% line coverage.
 */
public class BankAccount {

  private final String owner;
  private double balance;

  public BankAccount(String owner, double initialBalance) {
    if (owner == null || owner.isBlank()) {
      throw new IllegalArgumentException("Owner name must not be blank");
    }
    if (initialBalance < 0) {
      throw new IllegalArgumentException("Initial balance cannot be negative");
    }
    this.owner  = owner;
    this.balance = initialBalance;
  }

  // ----------------------------------------------------------------
  // Deposit
  // ----------------------------------------------------------------
  public void deposit(double amount) {
    if (amount <= 0) {
      throw new IllegalArgumentException("Deposit amount must be positive");
    }
    this.balance += amount;
  }

  // ----------------------------------------------------------------
  // Withdraw
  // ----------------------------------------------------------------
  public void withdraw(double amount) {
    if (amount <= 0) {
      throw new IllegalArgumentException("Withdrawal amount must be positive");
    }
    if (amount > this.balance) {
      throw new IllegalStateException("Insufficient funds");
    }
    this.balance -= amount;
  }

  // ----------------------------------------------------------------
  // Transfer
  // ----------------------------------------------------------------
  public void transfer(BankAccount target, double amount) {
    if (target == null) {
      throw new IllegalArgumentException("Target account must not be null");
    }
    this.withdraw(amount);   // reuses withdraw validation
    target.deposit(amount);  // reuses deposit validation
  }

  // ----------------------------------------------------------------
  // Getters
  // ----------------------------------------------------------------
  public String getOwner()   { return owner; }
  public double getBalance() { return balance; }

  // ----------------------------------------------------------------
  // Utility
  // ----------------------------------------------------------------
  public boolean isOverdrawn() { return balance < 0; }

  public String status() {
    if (balance == 0)   return "ZERO";
    if (balance > 0)    return "POSITIVE";
    return "NEGATIVE";
  }
}