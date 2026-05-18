Multithreading is a process where multiple threads run simultaneously within a program to perform different tasks at the same time. It helps improve application performance, responsiveness, and efficient CPU utilization.

A thread is the smallest unit of execution inside a process.

Key Features
Executes multiple tasks concurrently
Improves performance and speed
Better resource utilization
Used for background tasks, animations, games, servers, etc.
Real-Life Example

Imagine a music app:

One thread plays music
Another downloads songs
Another updates the UI

All tasks run together without stopping each other.

Ways to Create Threads in Java
1. Extending Thread Class
class MyThread extends Thread {
    public void run() {
        System.out.println("Thread is running");
    }

    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
    }
}
2. Implementing Runnable Interface
class MyRunnable implements Runnable {
    public void run() {
        System.out.println("Runnable thread running");
    }

    public static void main(String[] args) {
        Thread t1 = new Thread(new MyRunnable());
        t1.start();
    }
}
Thread Lifecycle
New → Thread created
Runnable → Ready to run
Running → Executing
Blocked/Waiting → Waiting for resource
Terminated → Execution finished
Important Methods
Method	Description
start()	Starts thread
run()	Contains thread task
sleep()	Pauses thread
join()	Waits for another thread
isAlive()	Checks if thread is running
Advantages of Multithreading
Faster execution
Better CPU usage
Improved user experience
Supports parallel processing
Disadvantages
Complex debugging
Synchronization issues
Deadlock possibility
More memory usage
Simple Example
class A extends Thread {
    public void run() {
        for(int i=1; i<=5; i++) {
            System.out.println("Thread A: " + i);
        }
    }
}

class B extends Thread {
    public void run() {
        for(int i=1; i<=5; i++) {
            System.out.println("Thread B: " + i);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        A t1 = new A();
        B t2 = new B();

        t1.start();
        t2.start();
    }
    }
