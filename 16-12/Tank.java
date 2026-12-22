import java.util.*;
public class Tank{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int capacity = sc.nextInt();
        int  l = sc.nextInt();
        int x = capacity;
        int a =0;
        
        int count = 0;
        while(x>=0){
             count++;
            x = x - count;
            x = x+2;
            if(x>capacity){
                a = x - capacity;
                x = x - a;
            }
           

        }
        System.out.print(count);
    }
}