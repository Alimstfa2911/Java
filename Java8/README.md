## Detailed Guide: Java 8 Features

### 1️⃣ Lambda Expressions

#### What are they?

A shorter way of writting anonymous functions ( functions without names).

They make java more verbose.

Used mainly with functional interfaces.

Syntax :-

(parameters) -> { body }

Examples -

Collections.sort(names, (a, b) -> a.compareTo(b));

### 2️⃣ Functional Interfaces

#### What are they?

An interface with exactly one abstract method.

Used as the target for lambda expressions.

Marked with @FunctionalInterface

Backbone of lambda and streams

#### Built-in Functional Interfaces (Java 8 provides many in java.util.function):

Predicate<T> → returns boolean (test())

Function<T,R> → converts one type to another (apply())

Consumer<T> → takes input, no return (accept())

Supplier<T> → no input, returns something (get())

### 3️⃣ Streams API

#### What are they ?

A pipeline to process data in a declarative way (what to do, not how).

Works with COllections, Arrays, I/O etc.

Can be sequential or parallel (multi-threaded)

#### Operations

##### Intermediate : 

filter(), map(), sorted(), distinct()

##### Terminal 

collect(), forEach(), reduce(), count()

##### Example

names.stream()
        .filter(n -> n.startsWith("A))
        .sorted()
        .forEach(System.out::println);

##### Why Streams are powerful?

Avoids boilerplate loops.

Easy filtering, mapping, reducing.

Supports parallel processing with .parallelStream().

### 4️⃣ Optional

#### What is it?

A container object that may or may not contain a non-null value.

Helps avoid NullPointerException (NPE).

Example : -

import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args) {
        String name = null;

        Optional<String> opt = Optional.ofNullable(name);
        System.out.println(opt.orElse("Default Name"));
    }
}

Why useful?

Forces developer to think about nulls.

Provides safe methods: isPresent(), ifPresent(), orElse(), orElseThrow().

### 5️⃣ Default & Static Methods in Interfaces

Before Java 8 - Interfaces could only have abstract methods.

Java 8 allows : -

Default methods ( with implementations)

static methods inside interfaces

interface Vehicle {
    default void start() {
        System.out.println("Starting vehicle...");
    }
    static void honk() {
        System.out.println("Beep beep!");
    }
}

class Car implements Vehicle {}

public class DefaultMethodDemo {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();        // default method
        Vehicle.honk();     // static method
    }
}

This made interfaces more powerful → no need for abstract classes in many cases.

### Method References

#### What are they ?

A shorthand for calling a method inside a lambda.

Syntax:

object::instanceMethod

Class::staticMethod

Class::new (constructor reference).


// Lambda
names.forEach(n -> System.out.println(n));

// Method Reference
names.forEach(System.out::println);

