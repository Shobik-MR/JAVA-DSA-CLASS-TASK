import java.util.*;
public class Task{
    private String name ;
    private int mark,n1,n2,n3;
   
    Task(int n1, int n2,int n3,String name){
        this.n1 = n1;
        this.n2 = n2;
        this.n3 = n3;
        this.name = name;

    }
    abstract class Avg{
        abstract int total();

      int avg(int t){
        return t/3;
      }
    }
    class Total extends Avg{
        
        @Override
        int  total(){
            return n1 + n2 + n3;
        }

    }
   


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();
        Task t = new Task(n1,n2,n3,s);
        Task.Total obj = t.new Total();
        int total = obj.total();
        int avg = obj.avg(total);
        System.out.println(t.name);
        System.out.println(total);
        System.out.println(avg);
    }
}