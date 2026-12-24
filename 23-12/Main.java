import java.util.Scanner;

public class Main {
    public static ]\ fib(int n, int a ,int b) {
        if (n <= 0){
            return;
        }
        System.out.print(a+" ");
       fib(n-1,b,a+b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
      
        
          fib(n,0,1);
    }
}