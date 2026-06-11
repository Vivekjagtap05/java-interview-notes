# OOP Concepts

## What is OOP?

Object-Oriented Programming is a programming paradigm based on objects and classes.

## Four Pillars of OOP

### 1. Encapsulation

Binding data and methods together.

```java
class Employee {
    private int salary;

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
}
```

### 2. Inheritance

One class acquires properties of another class.

```java
class Animal {
    void eat() {
        System.out.println("Eating");
    }
}

class Dog extends Animal {
}
```

### 3. Polymorphism

Same method behaves differently.

#### Method Overloading

```java
class MathUtil {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}
```

#### Method Overriding

```java
class Animal {
    void sound() {
        System.out.println("Animal Sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Bark");
    }
}
```

### 4. Abstraction

Hides implementation details.

```java
abstract class Vehicle {
    abstract void start();
}
```

## Class vs Object

Class:

* Blueprint

Object:

* Instance of class
