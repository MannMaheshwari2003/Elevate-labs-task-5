# Elevate Labs Task 5 - Bank Account Simulation

A simple Java console program demonstrating OOP: classes, inheritance, and method overriding using a bank account simulation.

## Run
`powershell
cd "C:\Users\mann maheshwari\Desktop\Elevate Labs\Task 5"
javac src\bank\*.java
java -cp src bank.Main
`

## Classes
- Account (abstract): deposit, withdraw (abstract), 	ransferTo, history
- SavingsAccount: enforces minimumBalance
- CheckingAccount: allows overdraft up to a limit
- Transaction: typed records with timestamps

## Interview Q Quick Answers
1. Inheritance: mechanism to derive a class from another to reuse/extend behavior.
2. 	his: reference to the current object instance.
3. Overriding vs Overloading: overriding changes behavior in subclass with same signature; overloading provides multiple methods with same name but different params in same class.
4. Instantiation: creating an object in memory via 
ew/constructor.
5. Single vs Multiple inheritance: Java supports single inheritance of classes (one superclass) but multiple via interfaces.
6. Encapsulation: bundling data and methods; restricting access via access modifiers and getters/setters.
7. Constructor overloading: multiple constructors with different parameter lists.
8. Static methods cannot be overridden (they can be hidden), because they belong to class, not instance.
9. Runtime polymorphism: method calls resolved at runtime based on actual object type (dynamic dispatch of overridden methods).
10. Class defines blueprint; object is an instance of a class.

## License
MIT
