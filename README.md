# DCIT 201 — Assignment 1
## Object-Oriented Programming Principles in Java

**Name:** Appiah Kwame Oheneba Agyabinti  
**Student ID:** 22449802  
**Course:** DCIT 201

**GitHub Repository:**  
https://github.com/Blamo-x/dcit201-assignment1-java-22449802

## Question 1 — Encapsulation (Mobile Money Wallet)

This program simulates a simple mobile money wallet that allows
users to deposit, withdraw and transfer money, as well as change
their PIN.

### How to run

From the main repository folder, run the following commands.

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Why is there no setBalance()?

I did not include a setBalance() method because users should not
be able to change their balance whenever they want. The system
automatically updates the balance through successful deposits,
withdrawals and transfers. Providing a setter would allow users
to bypass these transaction rules.

### Why is there no getPin()?

The PIN is sensitive information and should remain private.
Providing a getPin() method could allow an unauthorised person
to retrieve a user's PIN. Once the PIN is set, it cannot be
retrieved through the wallet's public methods. However, it can
be changed by providing the correct old PIN.

### What could go wrong if balance were public?

If balance were public, someone could directly change their
balance without performing any transaction. For example, a user
could make themselves a trillionaire overnight by simply changing
their balance. This would make transaction records unreliable
and defeat the purpose of encapsulation.

### Program Output

```text
INITIAL WALLETS
Ama Mensah (024****567): GHS 0.00
Kwame Appiah (055****543): GHS 0.00

DEPOSIT TESTS
Valid deposit: true
Negative deposit: false
Zero deposit: false

WITHDRAWAL TESTS
Wrong PIN: false
Valid withdrawal: true
Negative withdrawal: false
Zero withdrawal: false
Insufficient balance: false

TRANSFER TESTS
Valid transfer: true
Self transfer: false
Null receiver: false
Wrong PIN: false
Daily limit exceeded: false

PIN CHANGE TESTS
Wrong old PIN: false
Invalid new PIN: false
Valid PIN change: true
Using old PIN: false
Using new PIN: true

INVALID WALLET TESTS
Invalid Phone Number
Invalid pin

WALLET DETAILS
Owner: Ama Mensah
Phone: 0241234567
Masked phone: 024****567
Balance: 5400.0

TRANSACTION COUNTS
Ama: 4
Kwame: 1

FINAL WALLETS
Ama Mensah (024****567): GHS 5400.00
Kwame Appiah (055****543): GHS 1500.00
```