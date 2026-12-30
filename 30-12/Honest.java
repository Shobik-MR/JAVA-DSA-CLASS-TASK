import java.util.*;
public class Honest{
    static char getChar(int day,int pos){
        if(day==1){
            return 'H';
        }
        int block =(pos-1)/3+1;
        int off = (int)((pos-1)%3);
        if(off==0){
            return getChar(day-1,block);
        }
        else if(off == 1){
            return 'L';
        }
        else{
            return 'H';
        }
    }


    static int CountH(int day,int k){
        if(k==0){
            return 0;
        }
        if(day ==1){
            return 1;
        }
        int q = k/3;
        int r = k%3;
        int count = q + CountH(day-1,q);
        if(r>0){
            char ch = getChar(day-1,q+1);
            if(ch == 'H'){
                count++;
            }
        }
        if(r==3){
            count++;
        }
        return count;
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
     System.out.println(CountH(n,k));
    }
}