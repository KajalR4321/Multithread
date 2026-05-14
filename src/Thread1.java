// the drawback is that not use for multiple inheritance that's why use second type
class MyThread extends Thread{
  public void run(){
      for(int i=1;i<=5;i++){

          System.out.println("Thread is running " + i);

          try {
              Thread.sleep(1000);
          } catch (InterruptedException e) {
              System.out.println("error aa gya bhago");
          }
      }
  }

}
public class Thread1 {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();

        t1.start();


    }
}
