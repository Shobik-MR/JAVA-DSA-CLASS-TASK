public class Reverse{
    static int sum(int n , int rev){
    if(n<=0){
        return rev;
    }
    return sum(n/10,rev*10+(n%10));
    }
    public static void main(String [] args){
System.out.print(sum(1230,0));
    }
}