// Week 2 – OOP Concepts
// 1. Create a class Student with attributes name, marks, and roll number.

// public class Student {

//     String name;
//     int marks;
//     int rollNumber;

//     void display() {
//         System.out.println("Student Name: " + name);
//         System.out.println("Student Marks: " + marks);
//         System.out.println("Roll Number: " + rollNumber);
//     }

//     public static void main(String[] args) {

//         Student s1 = new Student();

//         s1.name = "Ritu";
//         s1.marks = 85;
//         s1.rollNumber = 101;

//         s1.display();
//     }
// }

//2. Implement a BankAccount class with deposit() and withdraw() methods


// public class BankAccount {

//     int balance = 1000;

//     void deposit(int amount) {
//         balance = balance + amount;
//         System.out.println("Deposited: " + amount);
//     }

//     void withdraw(int amount) {

//         if (amount <= balance) {
//             balance = balance - amount;
//             System.out.println("Withdrawn: " + amount);
//         } else {
//             System.out.println("Insufficient Balance");
//         }
//     }

//     void displayBalance() {
//         System.out.println("Available Balance: " + balance);
//     }

//     public static void main(String[] args) {

//         BankAccount account = new BankAccount();

//         account.displayBalance();
//         account.deposit(500);
//         account.withdraw(300);
//         account.displayBalance();
//     }
// }

//3. Demonstrate inheritance using classes Vehicle → Car.


// class Vehicle {

//     void start() {
//         System.out.println("Vehicle is starting");
//     }
// }

// public class Car extends Vehicle {

//     void drive() {
//         System.out.println("Car is driving");
//     }

//     public static void main(String[] args) {

//         Car c = new Car();

//         c.start();
//         c.drive();
//     }
// }

//4. Create an interface Shape with area() and perimeter() methods.

// interface Shape {

//     double area();

//     double perimeter();
// }

// public class Rectangle implements Shape {

//     double length = 10;
//     double width = 5;

//     public double area() {
//         return length * width;
//     }

//     public double perimeter() {
//         return 2 * (length + width);
//     }

//     public static void main(String[] args) {

//         Rectangle r = new Rectangle();

//         System.out.println("Area: " + r.area());
//         System.out.println("Perimeter: " + r.perimeter());
//     }
// }

//5. Write a program showing method overloading and overriding.

class Calculator {

    // Method Overloading
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class AdvancedCalculator extends Calculator {

    // Method Overriding
    @Override
    int add(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println("Overloading (2 numbers): " + c.add(10, 20));

        System.out.println("Overloading (3 numbers): " + c.add(10, 20, 30));

        AdvancedCalculator ac = new AdvancedCalculator();

        System.out.println("Overriding: " + ac.add(10, 20));
    }
}
