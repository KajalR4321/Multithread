class Person {

    void show() {
        System.out.println("I am Person");
    }
}

class MyTask1 extends Person implements Runnable {

    public void run() {

        for(int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
    }
}

public class example2_runable {

    public static void main(String[] args) {

        MyTask1 obj = new MyTask1();

        obj.show();   // method from Person class

        Thread t1 = new Thread(obj);

        t1.start();
    }
}

