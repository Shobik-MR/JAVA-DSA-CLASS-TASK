public class Gcd{
    static int sum(int a , int b){
   if(b==0){
    return a;
   }
   return sum(b,a%b);
    }
    public static void main(String [] args){
System.out.print(sum(24,16));
    }
}