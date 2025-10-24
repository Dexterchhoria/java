# JVM Guide — Shuruaat (Hinglish)

Yeh file learning ke liye hai — yaha hum JVM (Java Virtual Machine) ko samjhenge, kaise kaam karta hai, aur basic commands jo aapko chahiye hongi.

---

## 1) JVM kya hai? (Short)
- JVM = Java Virtual Machine. Yeh ek runtime engine hai jo Java bytecode (.class files) ko read karke execute karta hai.
- Java ka motto: "Write once, run anywhere" — bytecode portable hai; JVM platform-specific implementations provide karte hain.

## 2) JDK vs JRE vs JVM
- JVM: runtime engine jo bytecode run karta hai.
- JRE: JVM + core libraries (jo run karne ke liye chahiye).
- JDK: JRE + development tools (javac, javap, javadoc, etc.).

## 3) Simple workflow (compile → run)
1. `javac Hello.java`  → yeh .java ko `.class` (bytecode) banata hai.
2. `java Hello`        → JVM start hota hai aur `Hello.class` ko execute karta hai.

Windows example (folder: C:\Users\siddh\Desktop\pl\java):

```cmd
javac "C:\Users\siddh\Desktop\pl\java\HelloWorld.java"
java -cp "C:\Users\siddh\Desktop\pl\java" HelloWorld
```

> Note: `-cp` (classpath) se JVM ko batate hain kaha .class files dhundna hai.

## 4) JVM ke important components (short & simple)
- Class Loader Subsystem
  - .class files ko load karta hai (bootstrap, extension, application class loaders).
- Bytecode Verifier
  - Safety check karta hai — illegal bytecode ko block karta hai.
- Runtime Data Areas
  - Heap: objects store hote hain.
  - Stack: method calls, local variables.
  - Method Area / Metaspace: class metadata.
- Execution Engine
  - Interpreter (bytecode step-by-step) + JIT (Just-In-Time) compiler for hot methods.
- Garbage Collector (GC)
  - Heap memory se unused objects ko remove karta hai. Different GC algorithms available.

## 5) Kyun `javac` chahiye? (Simple)
- JVM native .java source ko directly execute nahi karta.
- `javac` source (.java) ko bytecode (.class) mein convert karta hai. JVM bytecode run karta hai.
- Analogy: C++ mein `g++` compile karta hai native exe; Java mein `javac` compile karta hai bytecode.

## 6) Useful tools/commands
- `javac MyClass.java` — compile.
- `java MyClass` — run (class with main).
- `javap -c MyClass` — show bytecode (disassemble) — useful to see what javac produced.
- `java -version` / `javac -version` — check versions.

Example: inspect bytecode
```cmd
javac HelloWorld.java
javap -c HelloWorld
```

## 7) Common JVM options (quick)
- `-Xmx<size>` and `-Xms<size>` — heap size (max and initial). E.g. `java -Xmx512m MyApp`.
- `-verbose:gc` — GC logging (basic).
- `-XX:+UseG1GC` — use G1 garbage collector (example).
- `-jar yourapp.jar` — run an executable JAR: `java -jar app.jar`.

## 8) Troubleshooting tips
- Agar `javac` not found: JDK install karo aur `PATH` mein `...\jdk-<ver>\bin` add karo.
- Public class name mismatch error: agar `public class Foo` hai to file name `Foo.java` hona chahiye.
- If you see `UnsupportedClassVersionError` — bytecode compiled by newer JDK than your runtime. Update your `java` or compile with `--release` or `-target`.

## 9) Small exercise (practice)
1. Create `HelloJVM.java` with:
```java
public class HelloJVM {
    public static void main(String[] args) {
        System.out.println("Hello from JVM guide!");
    }
}
```
2. Compile & run:
```cmd
javac HelloJVM.java
java HelloJVM
```
3. Inspect bytecode:
```cmd
javap -c HelloJVM
```
Dekho kya `invokestatic` aur `getstatic` jaise bytecode instructions aate hain.

## 10) Short mapping to C++ (why it's useful to compare)
- C++: source → native executable (platform dependent).
- Java: source → bytecode → JVM executes on any platform with a JVM.
- Advantage: portability and runtime services (GC, security).

## 11) Next steps (what will go in this repo)
- JVM internals: deeper into ClassLoader, bytecode verifier, and JIT.
- Memory model & GC: generations, common GCs, tuning flags.
- Tooling: `jvisualvm`, `jcmd`, `jmap`, `jstack` basics.
- Practical: how to profile a tiny app and fix memory leaks.

---

If you want, I can now:
- add a simple `HelloJVM.java` example file next to this markdown and compile/run it for you, or
- continue expanding this guide (ClassLoader next), or
- translate the content fully into Hindi (Devanagari) if you prefer.

Which next step do you want? (type: `create example`, `classloader`, `gc`, or `Hindi`)
