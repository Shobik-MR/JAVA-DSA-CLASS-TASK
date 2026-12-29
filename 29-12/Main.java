import java.util.*;
class Main{

    static void age(int n ) throws Exception{
        if(n<18){
            throw new Exception("not eligible");
        }else{
            System.out.print("eligible");
        }
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        try{
              age(n);
        }
        catch (Exception e){
          System.out.println(e);
        }

    }
}