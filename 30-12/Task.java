import java.util.*;
 class Counter{
    int count =0;
    void increment(){
        count++;
    }
}
class MyThread  extends Thread{
  Counter c;
  MyThread(Counter c){
    this.c = c;
  }

  public void run() {
    Thread t = Thread.currentThread();

        System.out.println("Thread Name: " + t.getName());
        System.out.println("Thread ID: " + t.getId());
        for (int i = 0; i < 1000; i++) {
            c.increment();
        }
    }
}
public class Task{
  public static void main(String[] args){
    Counter c = new Counter();
     MyThread t1 = new MyThread(c);
        MyThread t2 = new MyThread(c);
        MyThread t3 = new MyThread(c);
        t1.setName("First Thread");
        t2.setName("Second Thread");
        t3.setName("Third Thread");

        t1.start();
        t2.start();
        t3.start();
   try{
        t1.join();
        t2.join();
        t3.join();
   }
   catch(Exception e){
    System.out.println(e);
   }
        System.out.println("Final Counter Value: " + c.count);

    
  }
}