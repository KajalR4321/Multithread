//it is more flexible than both less numb code it mainly uses in runnable and function interface
//

public class Lamda_thirdway {
    public static void main(String[] args) {

        Thread obj = new Thread(() -> {
            for(int i = 1; i <= 10; i++)
            {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        obj.start();
    }

}
