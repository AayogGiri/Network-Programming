class MyThread extends Thread {
    public void run() {
        System.out.println("Thread running");
    }
}
class MyTask implements Runnable {
    public void run() {
        System.out.println("Thread running new");
    }
}
public class Test {
    public static void main(String[] args) {
        MyThread t = new MyThread();
        MyTask t1=new MyTask();
        t.start();
        t1.run();
    }
}
