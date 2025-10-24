// 20 - Multithreading in Java

// THREAD BY EXTENDING THREAD CLASS
class MyThread extends Thread {
    private String name;
    
    public MyThread(String name) {
        this.name = name;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(name + ": " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

// THREAD BY IMPLEMENTING RUNNABLE
class MyRunnable implements Runnable {
    private String name;
    
    public MyRunnable(String name) {
        this.name = name;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(name + ": " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

// SYNCHRONIZED METHOD
class Counter {
    private int count = 0;
    
    public synchronized void increment() {
        count++;
    }
    
    public int getCount() {
        return count;
    }
}

public class Multithreading {
    public static void main(String[] args) {
        // EXTENDING THREAD CLASS
        System.out.println("--- Extending Thread ---");
        MyThread t1 = new MyThread("Thread-1");
        MyThread t2 = new MyThread("Thread-2");
        
        t1.start();
        t2.start();
        
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
        
        // IMPLEMENTING RUNNABLE
        System.out.println("\n--- Implementing Runnable ---");
        Thread t3 = new Thread(new MyRunnable("Runnable-1"));
        Thread t4 = new Thread(new MyRunnable("Runnable-2"));
        
        t3.start();
        t4.start();
        
        try {
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
        
        // LAMBDA WITH THREAD
        System.out.println("\n--- Lambda with Thread ---");
        Thread t5 = new Thread(() -> {
            System.out.println("Lambda thread running");
        });
        t5.start();
        
        // SYNCHRONIZED EXAMPLE
        System.out.println("\n--- Synchronized ---");
        Counter counter = new Counter();
        
        Thread inc1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });
        
        Thread inc2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });
        
        inc1.start();
        inc2.start();
        
        try {
            inc1.join();
            inc2.join();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
        
        System.out.println("Final count: " + counter.getCount());
    }
}
