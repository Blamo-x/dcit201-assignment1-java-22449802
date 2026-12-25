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
## Question 2 — Inheritance (Vehicle Fare System)

This program simulates a transport system where different types of
vehicles calculate their fares depending on their type and additional
features.

The Vehicle class serves as the parent class and contains the common
fields and methods shared by all vehicles. The subclasses inherit
these properties and override methods where necessary.

### Class Hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Classes and Their Functions

- Vehicle — Calculates the normal fare using the base fare and a rate of GHS 1.50 per kilometre.
- Trotro — Uses a reduced rate of GHS 0.80 per kilometre and includes route information.
- Taxi — Has a fixed capacity of four passengers and charges an additional 20% when air-conditioned.
- IntercityBus — Includes the transport company's name and inherits the normal fare calculation.
- VipBus — Extends IntercityBus and charges 1.5 times the normal fare. It also displays Wi-Fi availability.

### How to Compile and Run

From the repository root, run the following commands.

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Sample Output

```text
VEHICLE FARE TESTS
Distance: 20.0 km

Reg: GR-1001-24 | Capacity: 5
Fare: GHS 40.00

Reg: GR-2002-24 | Capacity: 15 | Route: Madina - Accra
Fare: GHS 21.00

Reg: GR-3003-24 | Capacity: 4 | A/C: Yes
Fare: GHS 54.00

Reg: GR-3004-24 | Capacity: 4 | A/C: No
Fare: GHS 45.00

Reg: GR-4004-24 | Capacity: 50 | Company: STC
Fare: GHS 60.00

Reg: GR-5005-24 | Capacity: 45 | Company: VIP | Wi-Fi: Yes
Fare: GHS 90.00

Reg: GR-5006-24 | Capacity: 45 | Company: VIP | Wi-Fi: No
Fare: GHS 90.00

GETTER TESTS
Registration: GR-6006-24
Capacity: 50
Company: STC

ZERO DISTANCE TEST
GR-1001-24: GHS 10.00
GR-2002-24: GHS 5.00
GR-3003-24: GHS 18.00
GR-3004-24: GHS 15.00
GR-4004-24: GHS 30.00
GR-5005-24: GHS 45.00
GR-5006-24: GHS 45.00
```

### Testing the final Keyword

I attempted to override the getRegistrationNumber() method in the
Taxi class using the following code.

```java
@Override
public String getRegistrationNumber(){
    return "FAKE-123";
}
```

The compiler produced the following error.

```text
java: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```

### Explanation

The error occurred because getRegistrationNumber() was declared final
in the Vehicle class. This means that although the Taxi class inherits
the method, it cannot override it.

Allowing subclasses to override this method could result in a vehicle
returning a different registration number from the one originally
assigned to it.

Declaring the method final ensures that all subclasses use the same
implementation inherited from Vehicle.