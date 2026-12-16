import java.util.*;
public class Strobogrammatic{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int org = n;
        int rev =0;
        while(n!=0){
            int temp = n%10;
            int digit =0;
            if(temp ==1 || temp == 0 || temp==8){
                digit = temp;
            }
            else if(temp == 6){
                digit = 9;
            }
            else if( temp ==9){
                digit = 6;
            }
            
            rev = rev*10 + digit;
            n/=10;
        }
       
          
        if(rev == org){
            System.out.println("Strobogrammatic");
        }
        else{
            System.out.println("not");
        }
    }
}