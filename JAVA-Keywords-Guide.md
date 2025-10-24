# Java Keywords Guide (Hinglish)

Yeh file image mein diye gaye saare Java keywords ko ek-ek line ki definition (Hinglish) aur ek choti si example ke saath explain karti hai. Har keyword ke liye short definition + one-line example diya gaya hai.

> Note: `const` aur `goto` reserved hain but Java mein use nahi hote.

---

- `abstract` — Kisi class/method ka implementation specify nahi karte; subclass implement karega.
  - Example: `abstract class Shape { abstract void draw(); }`

- `assert` — Runtime mein assumptions check karne ke liye; debugging ke liye.
  - Example: `assert x > 0 : "x must be positive";`

- `boolean` — true/false value type.
  - Example: `boolean flag = true;`

- `break` — loop/switch se bahar nikalne ke liye.
  - Example: `for(int i=0;i<10;i++){ if(i==5) break; }`

- `byte` — 8-bit signed integer type.
  - Example: `byte b = 100;`

- `case` — `switch` statement ka ek branch label.
  - Example: `switch(n){ case 1: System.out.println("one"); break; }`

- `catch` — `try` ke saath exception handle karne ke liye.
  - Example: `try{...} catch(Exception e){ e.printStackTrace(); }`

- `char` — 16-bit Unicode character type.
  - Example: `char c = 'A';`

- `class` — new class banane ke liye keyword.
  - Example: `class Person { String name; }`

- `const` — reserved keyword (not used); future-proofing.
  - Example: `// reserved, not used in Java`

- `continue` — current loop iteration ko skip karke next iteration pe jaata hai.
  - Example: `for(int i=0;i<5;i++){ if(i==2) continue; }`

- `default` — `switch` ka fallback case ya interface method default implementation.
  - Example: `switch(x){ default: System.out.println("other"); }`

- `do` — `do-while` loop ka start; body kam se kam ek baar chalega.
  - Example: `int i=0; do{ i++; } while(i<3);`

- `double` — 64-bit floating point type.
  - Example: `double d = 3.14;`

- `else` — `if` ke false branch ke liye.
  - Example: `if(x>0){} else {}`

- `enum` — named constant set banane ke liye.
  - Example: `enum Day { MON, TUE, WED }`

- `extends` — inheritance show karta hai (subclass extends superclass).
  - Example: `class Dog extends Animal {}`

- `final` — variable constant banata hai / method override rokta hai / class subclassing rokta hai.
  - Example: `final int MAX = 10;`

- `finally` — `try-catch` ke baad guaranteed run hone wala block.
  - Example: `try{} catch(Exception e){} finally{ cleanup(); }`

- `float` — 32-bit floating point type.
  - Example: `float f = 1.23f;`

- `for` — counted/iterative loop.
  - Example: `for(int i=0;i<3;i++) System.out.println(i);`

- `goto` — reserved (not used in Java).
  - Example: `// reserved, not used in Java`

- `if` — conditional branching.
  - Example: `if(x>0) System.out.println("pos");`

- `implements` — class kisi interface ko implement karta hai.
  - Example: `class A implements Runnable { public void run(){} }`

- `import` — external package/class ko current file mein use karne ke liye.
  - Example: `import java.util.List;`

- `instanceof` — object kisi type ka instance hai ya nahi check karta hai.
  - Example: `if(obj instanceof String) {}`

- `int` — 32-bit integer type.
  - Example: `int n = 42;`

- `interface` — method signatures ka group; multiple implement ho sakte hain.
  - Example: `interface I { void m(); }`

- `long` — 64-bit integer type.
  - Example: `long L = 123456789L;`

- `native` — method ka implementation JVM ke bahar (native code) hota hai.
  - Example: `public native void nativeMethod();`

- `new` — naya object/array create karne ke liye.
  - Example: `String s = new String("hi");`

- `package` — source file ka package declaration.
  - Example: `package com.example;`

- `private` — member only class ke andar accessible.
  - Example: `private int secret;`

- `protected` — same package aur subclasses ko accessible.
  - Example: `protected void doIt() {}`

- `public` — kisi bhi jagah se accessible.
  - Example: `public class App { public static void main(String[] a){} }`

- `return` — method se value/flow return karta hai.
  - Example: `int f(){ return 5; }`

- `short` — 16-bit integer type.
  - Example: `short s = 1000;`

- `static` — class-level member, instance se nahi judi hoti.
  - Example: `static int count = 0;`

- `strictfp` — floating point calculations ko platform-independent banata hai.
  - Example: `strictfp class C { double d; }`

- `super` — superclass ka reference ya constructor call.
  - Example: `super();` or `super.toString();`

- `switch` — multi-way branching based on value.
  - Example: `switch(x){ case 1: break; }`

- `synchronized` — thread-safety ke liye lock apply karta hai.
  - Example: `synchronized void m(){}`

- `this` — current object ka reference.
  - Example: `this.name = name;`

- `throw` — explicitly exception throw karta hai.
  - Example: `throw new RuntimeException("err");`

- `throws` — method signature mein declare karta hai ki method exceptions throw kar sakta hai.
  - Example: `void f() throws Exception {}`

- `transient` — serialization mein field ko skip karne ke liye.
  - Example: `transient String sessionId;`

- `try` — exception-prone code block; `catch`/`finally` ke saath use hota hai.
  - Example: `try{ risky(); } catch(Exception e){}`

- `void` — method koi value return nahi karta.
  - Example: `void print(){ System.out.println(); }`

- `volatile` — multi-threading mein variable ka fresh value force karta hai (no caching).
  - Example: `volatile boolean running = true;`

- `while` — condition-based loop.
  - Example: `while(i<5){ i++; }`

---

Agar aap chaho toh main is file ko thoda aur expand karke har keyword ke liye ek full example file bana sakta hoon (practice snippets), ya `const`/`goto` ke bare mein extra note add kar doon ki kyun disabled hain.

Next steps (tell me): `expand` (more examples), `snippets` (create separate .java examples), or `compact` (shorter cheat-sheet).