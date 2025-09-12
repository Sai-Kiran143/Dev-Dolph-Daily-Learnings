class Th1 extends Thread{
    @Override
    public void run()  {
        for (int i=1;i<=10;i++) {
            System.out.println("Thread1");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
class Th2 extends Thread{

    public void run() {
            for (int i=1;i<=10;i++){
            System.out.println("Thread2");
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
    }
}
public class MultiThrd {
    public static void main(String[] args) {
        Th1 th1=new Th1();
        Th2 th2=new Th2();
        th1.start();
        th2.start();
    }

}
