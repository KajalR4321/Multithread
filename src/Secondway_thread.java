// this method is reliable for multiple inheritance   it means interface we can use
//it contain only one method run();
//Runnable is a functional interface because it contains only one method:

class MyTask implements Runnable{
    public void run(){
        for(int i=1; i<=5; i++){


        System.out.println("Task is running" + i);
        }
    }



}
public class Secondway_thread {
    public static void main(String[] args) {
        MyTask obj= new MyTask();

        Thread t1=new Thread(obj);
        t1.start();

    }
}
