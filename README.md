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

## Question 3 — Polymorphism (Staff Payroll)

This program simulates a payroll system that calculates the salaries
of different types of employees depending on how they are paid.

All four types of employees are stored in a single Employee array.
Each employee calculates their own pay based on their role.

### Classes and Their Functions

- Employee — Receives a fixed monthly salary.
- HourlyEmployee — Receives payment based on the number of hours worked. Any extra hours above 160 are paid at 1.5 times the normal hourly rate.
- CommissionEmployee — Receives a base salary together with a commission on sales.
- Intern — Receives a fixed monthly stipend of GHS 1,200.
- Payroll — Calculates the total payroll, employee bonuses and provides a description of each employee.

### How to Compile and Run

From the repository root, run the following commands.

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Program Output

```text
ID: S001 | Name: Ama | Role: Salaried | Pay: GHS 5000.00
Ama is paid a fixed amount.
ID: S002 | Name: Kojo | Role: Hourly | Pay: GHS 4750.00
Kojo worked 180.0 hours.
ID: S003 | Name: Esi | Role: Commission | Pay: GHS 2500.00
Esi sold GHS 10000.00.
ID: S004 | Name: Yaw | Role: Intern | Pay: GHS 1200.00
Yaw is paid a fixed amount.
Total payroll: GHS 13450.00
Kojo's 10% bonus: GHS 475.00
Kojo's 15% bonus: GHS 712.50
Pay at 160 hours: GHS 4000.00
Rejected: Hours cannot be negative
```

### Compile-time Polymorphism

I implemented compile-time polymorphism through method overloading
in the Payroll class.

```text
calculateBonus(Employee e)
calculateBonus(Employee e, double percent)
```

Both methods have the same name but different parameters.
The first method calculates a default bonus of 10%, while the
second method allows a different percentage to be specified.

The compiler determines which method to use based on the arguments
provided when the method is called.

### Run-time Polymorphism

I implemented run-time polymorphism through method overriding.

The HourlyEmployee and CommissionEmployee classes override the
calculatePay() method because they calculate their salaries
differently from a normal salaried employee.

The subclasses also override the getRole() method to return
their respective roles.

Java determines which implementation of an overridden method to
execute at run time based on the actual object being used.

### Why does each employee print the correct role even though the array type is Employee[]?

Although the array is declared as Employee[], each object stored
in the array retains its actual class.

The toString() method in the Employee class calls getRole() and
calculatePay().

For example, when Java encounters an HourlyEmployee object, it
calls the getRole() and calculatePay() methods in the
HourlyEmployee class.

Similarly, an Intern object uses its own getRole() method but
inherits the calculatePay() method from the Employee class since
its stipend is fixed.

This allows each employee to display the correct role and salary
even though they are all stored in the same array.

## Question 4 — Abstraction (Student Notification Service)

This program simulates a student notification system that allows
the faculty to send notices to students through SMS, email and
push notifications.

Each notification type has its own way of validating recipients
and calculating the cost of sending a message.

### Classes and Their Functions

- Notification — An abstract class that contains the common fields and methods shared by all notification types.
- Schedulable — An interface that allows certain notifications to be scheduled.
- SmsNotification — Validates phone numbers and charges GHS 0.05 for every 160 characters or part of 160.
- EmailNotification — Validates email addresses and sends notifications at no cost.
- PushNotification — Validates device tokens and sends notifications at no cost.
- NotificationService — Stores notifications, sends them, calculates the total cost and schedules eligible notifications.

### How to Compile and Run

From the repository root, run the following commands.

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

### Program Output

```text
SEND TEST
SMS | 0241234567 | Class starts at 9 am. | GHS 0.05
Email | ama@example.com | Results are out. | GHS 0.00
Push | tok_12345678 | New lecture slides available. | GHS 0.00
SMS failed: invalid recipient 1241234567
Email failed: invalid recipient ama.smith@example
Push failed: invalid recipient tok_123
SMS | 0559876543 | The exam venue has changed to ... | GHS 0.10
Total cost: GHS 0.15
SCHEDULE TEST
SMS to 0241234567 scheduled for 2027-01-05 08:00
Email to ama@example.com scheduled for 2027-01-05 08:00
SMS to 0559876543 scheduled for 2027-01-05 08:00
```

### Testing the Abstract Class

I attempted to create an object of the Notification class inside
the main method using the following code.

```text
Notification test = new Notification("0241234567", "Hello");
```

The compiler produced the following error.

```text
java: Notification is abstract; cannot be instantiated
```

### Explanation

The error occurred because Notification was declared as an
abstract class. In Java, an object of an abstract class cannot
be created directly.

The Notification class contains abstract methods such as
getChannel(), isValidRecipient() and getCost() which have no
implementation in the class itself.

Each subclass provides its own implementation of these methods
depending on the type of notification being sent.

For example, an SMS notification requires a phone number, while
an email notification requires an email address.

### Why is Notification an abstract class?

I used an abstract class because all notification types share
certain properties and behaviours.

Every notification has a recipient and a message. They also
share the same send() method.

Using an abstract class allows me to write this common code
once and allow the subclasses to inherit it.

However, since each notification type validates its recipient
and calculates its cost differently, these methods were declared
abstract so that each subclass could provide its own implementation.

### Why is Schedulable an interface?

I used an interface because scheduling is an additional feature
that only some notification types support.

Both SmsNotification and EmailNotification implement the
Schedulable interface because they can be scheduled.

PushNotification does not implement the interface because it
does not support scheduling.

This allows me to provide scheduling functionality to only the
notification types that require it without forcing every
notification to have a schedule() method.

## Acknowledgements

While working on this assignment, I had AI as a study aid to help me make sense of some concepts and error messages, and some support in putting this README together. The code is my own work.