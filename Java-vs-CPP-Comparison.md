# Java vs C++ - Comprehensive Comparison

A detailed comparison between Java and C++ programming languages covering syntax, features, and fundamental differences.

## 📋 Table of Contents
- [Basic Syntax](#basic-syntax)
- [Memory Management](#memory-management)
- [Object-Oriented Programming](#object-oriented-programming)
- [Platform & Compilation](#platform--compilation)
- [Performance](#performance)
- [Key Differences Summary](#key-differences-summary)

---

## Basic Syntax

### Hello World Program

**C++:**
```cpp
#include <iostream>
using namespace std;

int main() {
    cout << "Hello, World!" << endl;
    return 0;
}
```

**Java:**
```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

**Key Differences:**
- C++ uses `#include` for libraries; Java uses `import`
- C++ has standalone functions; Java requires everything in classes
- C++ uses `cout`; Java uses `System.out.println()`
- C++ main returns int; Java main returns void

---

## Variables and Data Types

### Primitive Types

**C++:**
```cpp
int age = 25;
float price = 19.99f;
double pi = 3.14159;
char grade = 'A';
bool isActive = true;
```

**Java:**
```java
int age = 25;
float price = 19.99f;
double pi = 3.14159;
char grade = 'A';
boolean isActive = true;  // Note: boolean, not bool
```

**Key Differences:**
- C++ uses `bool`; Java uses `boolean`
- C++ char is 1 byte (ASCII); Java char is 2 bytes (Unicode)
- C++ has unsigned types; Java doesn't
- C++ has pointers; Java has references only

---

## Strings

**C++:**
```cpp
#include <string>

string name = "John";
char cstr[] = "Hello";  // C-style string
name += " Doe";
cout << name.length() << endl;
```

**Java:**
```java
String name = "John";
name = name + " Doe";  // Strings are immutable
System.out.println(name.length());

// Mutable strings
StringBuilder sb = new StringBuilder("Hello");
sb.append(" World");
```

**Key Differences:**
- C++ strings are mutable; Java Strings are immutable
- Java has StringBuilder/StringBuffer for mutable strings
- C++ has both C-style and C++ strings
- Java strings are objects; C++ strings are objects but can be char arrays

---

## Arrays

**C++:**
```cpp
int arr[5] = {1, 2, 3, 4, 5};
int size = sizeof(arr) / sizeof(arr[0]);

// Dynamic array
int* dynArr = new int[10];
delete[] dynArr;

// Vector (dynamic)
vector<int> vec = {1, 2, 3};
vec.push_back(4);
```

**Java:**
```java
int[] arr = {1, 2, 3, 4, 5};
int size = arr.length;

// ArrayList (dynamic)
ArrayList<Integer> list = new ArrayList<>();
list.add(1);
list.add(2);
```

**Key Differences:**
- C++ uses `sizeof()` for size; Java uses `.length`
- C++ has raw arrays and vectors; Java has arrays and ArrayList
- Java arrays are objects; C++ arrays are not
- C++ requires manual memory management for dynamic arrays

---

## Memory Management

### Pointers vs References

**C++:**
```cpp
int x = 10;
int* ptr = &x;        // Pointer
int& ref = x;         // Reference

*ptr = 20;            // Dereference
cout << *ptr << endl;

// Dynamic allocation
int* p = new int(42);
delete p;             // Manual deallocation

// Smart pointers (C++11)
unique_ptr<int> smart(new int(42));
// Automatic deallocation
```

**Java:**
```java
int x = 10;           // Primitive
Integer obj = 20;     // Object reference

// All objects are references
String str = new String("Hello");
// Automatic garbage collection

// No pointers, no manual memory management
```

**Key Differences:**
- C++ has pointers and references; Java only has references
- C++ requires manual memory management; Java has garbage collection
- C++ has `new`/`delete`; Java has `new` only
- C++ can have memory leaks; Java handles memory automatically

---

## Object-Oriented Programming

### Classes and Objects

**C++:**
```cpp
class Person {
private:
    string name;
    int age;
    
public:
    // Constructor
    Person(string n, int a) : name(n), age(a) {}
    
    // Destructor
    ~Person() {
        cout << "Destructor called" << endl;
    }
    
    void display() {
        cout << name << ", " << age << endl;
    }
};

// Usage
Person p("Alice", 25);
Person* ptr = new Person("Bob", 30);
delete ptr;
```

**Java:**
```java
public class Person {
    private String name;
    private int age;
    
    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // No destructor, but finalize (deprecated)
    // Use try-with-resources instead
    
    public void display() {
        System.out.println(name + ", " + age);
    }
}

// Usage
Person p = new Person("Alice", 25);
// No delete needed
```

**Key Differences:**
- C++ has destructors; Java has garbage collection
- C++ can create objects on stack or heap; Java objects always on heap
- C++ uses `->` for pointers, `.` for objects; Java always uses `.`
- C++ has multiple inheritance; Java has single inheritance + interfaces

---

## Inheritance

**C++:**
```cpp
class Animal {
public:
    virtual void makeSound() {
        cout << "Animal sound" << endl;
    }
    virtual ~Animal() {}  // Virtual destructor
};

class Dog : public Animal {
public:
    void makeSound() override {
        cout << "Woof!" << endl;
    }
};

// Multiple inheritance allowed
class FlyingDog : public Dog, public Flyable {
    // ...
};
```

**Java:**
```java
class Animal {
    public void makeSound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Woof!");
    }
}

// Multiple inheritance via interfaces only
class FlyingDog extends Dog implements Flyable {
    // ...
}
```

**Key Differences:**
- C++ supports multiple inheritance; Java doesn't (uses interfaces)
- C++ uses `:` for inheritance; Java uses `extends`
- C++ requires `virtual` for polymorphism; Java methods are virtual by default
- Java has `@Override` annotation; C++ has `override` keyword (C++11)

---

## Interfaces vs Abstract Classes

**C++:**
```cpp
// Abstract class
class Shape {
public:
    virtual double area() = 0;  // Pure virtual
    virtual ~Shape() {}
};

// Can have both abstract and concrete methods
class Rectangle : public Shape {
public:
    double area() override {
        return width * height;
    }
};
```

**Java:**
```java
// Interface (pure abstract)
interface Drawable {
    void draw();  // Abstract by default
    
    // Default method (Java 8+)
    default void display() {
        System.out.println("Displaying");
    }
}

// Abstract class
abstract class Shape {
    abstract double area();
    
    void display() {
        System.out.println("Shape");
    }
}

class Rectangle extends Shape implements Drawable {
    public double area() {
        return width * height;
    }
    
    public void draw() {
        System.out.println("Drawing rectangle");
    }
}
```

**Key Differences:**
- C++ uses pure virtual functions; Java has interfaces
- Java interfaces can have default methods (Java 8+)
- C++ doesn't distinguish interface from abstract class
- Java can implement multiple interfaces

---

## Templates vs Generics

**C++:**
```cpp
// Template
template <typename T>
class Box {
    T value;
public:
    Box(T v) : value(v) {}
    T getValue() { return value; }
};

// Template function
template <typename T>
T getMax(T a, T b) {
    return (a > b) ? a : b;
}

// Usage
Box<int> intBox(42);
Box<string> strBox("Hello");
```

**Java:**
```java
// Generic class
class Box<T> {
    private T value;
    
    public Box(T value) {
        this.value = value;
    }
    
    public T getValue() {
        return value;
    }
}

// Generic method
public static <T extends Comparable<T>> T getMax(T a, T b) {
    return (a.compareTo(b) > 0) ? a : b;
}

// Usage
Box<Integer> intBox = new Box<>(42);
Box<String> strBox = new Box<>("Hello");
```

**Key Differences:**
- C++ templates are compile-time; Java generics use type erasure
- C++ generates code for each type; Java uses single implementation
- C++ templates are more powerful; Java generics are type-safe
- Java generics don't work with primitives (need wrapper classes)

---

## Exception Handling

**C++:**
```cpp
try {
    throw runtime_error("Error occurred");
} catch (runtime_error& e) {
    cout << e.what() << endl;
} catch (...) {
    cout << "Unknown exception" << endl;
}

// Function can throw
void func() throw(int, string) {
    // ...
}
```

**Java:**
```java
try {
    throw new RuntimeException("Error occurred");
} catch (RuntimeException e) {
    System.out.println(e.getMessage());
} finally {
    System.out.println("Always executes");
}

// Checked exceptions must be declared
public void func() throws IOException {
    // ...
}
```

**Key Differences:**
- Java has checked and unchecked exceptions; C++ doesn't distinguish
- Java has `finally` block; C++ doesn't (use RAII instead)
- Java forces handling of checked exceptions
- C++ exception specifications are deprecated

---

## File I/O

**C++:**
```cpp
#include <fstream>

// Write
ofstream outFile("file.txt");
outFile << "Hello" << endl;
outFile.close();

// Read
ifstream inFile("file.txt");
string line;
while (getline(inFile, line)) {
    cout << line << endl;
}
inFile.close();
```

**Java:**
```java
import java.io.*;

// Write
FileWriter writer = new FileWriter("file.txt");
writer.write("Hello\n");
writer.close();

// Read
BufferedReader reader = new BufferedReader(
    new FileReader("file.txt")
);
String line;
while ((line = reader.readLine()) != null) {
    System.out.println(line);
}
reader.close();

// Try-with-resources (Java 7+)
try (BufferedReader br = new BufferedReader(
        new FileReader("file.txt"))) {
    // Automatically closes
}
```

**Key Differences:**
- Java has try-with-resources for automatic closing
- C++ uses stream operators; Java uses methods
- Java has more built-in file handling classes
- C++ file handling is simpler but less feature-rich

---

## Multithreading

**C++:**
```cpp
#include <thread>
#include <mutex>

mutex mtx;

void threadFunc() {
    mtx.lock();
    cout << "Thread running" << endl;
    mtx.unlock();
}

int main() {
    thread t1(threadFunc);
    thread t2(threadFunc);
    
    t1.join();
    t2.join();
}
```

**Java:**
```java
// Extending Thread
class MyThread extends Thread {
    public void run() {
        System.out.println("Thread running");
    }
}

// Implementing Runnable
class MyRunnable implements Runnable {
    public void run() {
        System.out.println("Thread running");
    }
}

// Usage
Thread t1 = new MyThread();
Thread t2 = new Thread(new MyRunnable());

t1.start();
t2.start();

// Synchronized method
public synchronized void method() {
    // Thread-safe
}
```

**Key Differences:**
- C++ uses `std::thread` (C++11); Java has Thread class
- Java has `synchronized` keyword; C++ uses mutex
- Java has built-in thread support; C++ added it in C++11
- Java has more high-level concurrency utilities

---

## Platform & Compilation

### Compilation Process

**C++:**
```
Source Code (.cpp) → Compiler → Machine Code (.exe/.out)
- Platform-specific compilation
- Direct machine code execution
- Faster execution
```

**Java:**
```
Source Code (.java) → Compiler → Bytecode (.class) → JVM → Execution
- Platform-independent bytecode
- JVM interprets/JIT compiles
- "Write Once, Run Anywhere"
```

**Key Differences:**
- C++ compiles to native code; Java compiles to bytecode
- C++ is platform-dependent; Java is platform-independent
- C++ is generally faster; Java has JVM overhead
- Java requires JVM installed; C++ executables are standalone

---

## Key Differences Summary

| Feature | C++ | Java |
|---------|-----|------|
| **Paradigm** | Multi-paradigm | Object-oriented |
| **Platform** | Platform-dependent | Platform-independent |
| **Compilation** | Native machine code | Bytecode (JVM) |
| **Memory Management** | Manual (new/delete) | Automatic (Garbage Collection) |
| **Pointers** | Yes | No (references only) |
| **Multiple Inheritance** | Yes | No (interfaces instead) |
| **Operator Overloading** | Yes | No |
| **Templates/Generics** | Templates (powerful) | Generics (type erasure) |
| **Default Methods** | Virtual by choice | Virtual by default |
| **Preprocessor** | Yes (#define, #include) | No |
| **Goto Statement** | Yes | No (reserved but not used) |
| **Destructors** | Yes | No (finalize deprecated) |
| **Unsigned Types** | Yes | No |
| **Sizeof Operator** | Yes | No |
| **Performance** | Generally faster | Slightly slower (JVM) |
| **Learning Curve** | Steeper | Easier |
| **Use Cases** | System programming, games, embedded | Enterprise, web, Android |

---

## When to Use What?

### Use C++ When:
- ✅ Performance is critical (games, real-time systems)
- ✅ Low-level system programming needed
- ✅ Direct hardware access required
- ✅ Memory control is important
- ✅ Building operating systems, drivers, embedded systems

### Use Java When:
- ✅ Platform independence is needed
- ✅ Building enterprise applications
- ✅ Web applications and services
- ✅ Android mobile development
- ✅ Rapid development is priority
- ✅ Automatic memory management preferred

---

## Code Examples Side by Side

### Example 1: Simple Class

**C++:**
```cpp
class Rectangle {
private:
    double width, height;
public:
    Rectangle(double w, double h) : width(w), height(h) {}
    double area() { return width * height; }
};

Rectangle rect(5.0, 3.0);
cout << rect.area() << endl;
```

**Java:**
```java
class Rectangle {
    private double width, height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    public double area() {
        return width * height;
    }
}

Rectangle rect = new Rectangle(5.0, 3.0);
System.out.println(rect.area());
```

### Example 2: Collections

**C++:**
```cpp
#include <vector>
#include <map>

vector<int> numbers = {1, 2, 3, 4, 5};
numbers.push_back(6);

map<string, int> ages;
ages["Alice"] = 25;
ages["Bob"] = 30;
```

**Java:**
```java
import java.util.*;

ArrayList<Integer> numbers = new ArrayList<>();
numbers.add(1);
numbers.add(2);

HashMap<String, Integer> ages = new HashMap<>();
ages.put("Alice", 25);
ages.put("Bob", 30);
```

---

## Conclusion

Both C++ and Java are powerful languages with their own strengths:

- **C++** offers more control, better performance, and is ideal for system-level programming
- **Java** provides platform independence, automatic memory management, and is excellent for enterprise applications

Choose based on your project requirements, performance needs, and development priorities!
