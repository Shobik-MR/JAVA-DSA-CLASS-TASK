import java.util.*;
public class Recursive{
    static int sum(int a,int b){
     if(b==0){
        return a;
     }

     return sum(b,a%b);
    } 
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(sum(a,b));
    }
}