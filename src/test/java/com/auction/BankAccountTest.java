package com.auction;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests cho BankAccount.
 *
 * Muc tieu: LINE coverage >= 80% (enforced boi JaCoCo jacoco:check).
 * Moi branch trong source code deu duoc test ca happy path lan exception.
 */
@DisplayName("BankAccount – Unit Tests")
class BankAccountTest {

  private BankAccount alice;
  private BankAccount bob;

  @BeforeEach
  void setUp() {
    alice = new BankAccount("Alice", 1000.0);
    bob   = new BankAccount("Bob",   500.0);
  }

  @Test
  @DisplayName("Constructor: tao thanh cong")
  void constructor_valid() {
    assertEquals("Alice", alice.getOwner());
    assertEquals(1000.0,  alice.getBalance());
  }

  @Test
  @DisplayName("Constructor: owner null → throws")
  void constructor_nullOwner() {
    assertThrows(IllegalArgumentException.class,
        () -> new BankAccount(null, 100));
  }

  @Test
  @DisplayName("Constructor: owner blank → throws")
  void constructor_blankOwner() {
    assertThrows(IllegalArgumentException.class,
        () -> new BankAccount("  ", 100));
  }

  @Test
  @DisplayName("Constructor: so du am → throws")
  void constructor_negativeBalance() {
    assertThrows(IllegalArgumentException.class,
        () -> new BankAccount("Test", -1));
  }

  // ================================================================
  // deposit()
  // ================================================================

  @Test
  @DisplayName("deposit: so tien hop le tang so du")
  void deposit_valid() {
    alice.deposit(200.0);
    assertEquals(1200.0, alice.getBalance());
  }

  @Test
  @DisplayName("deposit: so tien = 0 → throws")
  void deposit_zero() {
    assertThrows(IllegalArgumentException.class,
        () -> alice.deposit(0));
  }

  @Test
  @DisplayName("deposit: so tien am → throws")
  void deposit_negative() {
    assertThrows(IllegalArgumentException.class,
        () -> alice.deposit(-50));
  }

  // ================================================================
  // withdraw()
  // ================================================================

  @Test
  @DisplayName("withdraw: rut hop le giam so du")
  void withdraw_valid() {
    alice.withdraw(300.0);
    assertEquals(700.0, alice.getBalance());
  }

  @Test
  @DisplayName("withdraw: so tien = 0 → throws")
  void withdraw_zero() {
    assertThrows(IllegalArgumentException.class,
        () -> alice.withdraw(0));
  }

  @Test
  @DisplayName("withdraw: rut qua so du → throws InsufficientFunds")
  void withdraw_insufficientFunds() {
    IllegalStateException ex = assertThrows(IllegalStateException.class,
        () -> alice.withdraw(9999.0));
    assertEquals("Insufficient funds", ex.getMessage());
  }

  // ================================================================
  // transfer()
  // ================================================================

  @Test
  @DisplayName("transfer: chuyen tien thanh cong")
  void transfer_valid() {
    alice.transfer(bob, 200.0);
    assertEquals(800.0, alice.getBalance());
    assertEquals(700.0, bob.getBalance());
  }

  @Test
  @DisplayName("transfer: target null → throws")
  void transfer_nullTarget() {
    assertThrows(IllegalArgumentException.class,
        () -> alice.transfer(null, 100));
  }

  @Test
  @DisplayName("transfer: so tien qua lon → throws")
  void transfer_insufficientFunds() {
    assertThrows(IllegalStateException.class,
        () -> alice.transfer(bob, 5000));
  }

  // ================================================================
  // isOverdrawn() & status()
  // ================================================================

  @Test
  @DisplayName("isOverdrawn: false khi con tien")
  void isOverdrawn_false() {
    assertFalse(alice.isOverdrawn());
  }

  @Test
  @DisplayName("status: POSITIVE khi so du > 0")
  void status_positive() {
    assertEquals("POSITIVE", alice.status());
  }

  @Test
  @DisplayName("status: ZERO khi so du = 0")
  void status_zero() {
    BankAccount acc = new BankAccount("Zero", 0);
    assertEquals("ZERO", acc.status());
  }
}