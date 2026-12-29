import java.util.*;
public class Student{
       private int Mark = 50;
       String name ;
      
        Student(String name){
              this.name= name;
             
       }
      public void setMark(int n){
        Mark  = n;

      }
      public int getMark(){
       return Mark;
      }
      void display(){
       System.out.println(name +" "+ Mark);
      }

       public static void main(String [] args){
        Scanner sc =new Scanner(System.in);
        String name = sc.nextLine();
        int n = sc.nextInt();
        Student s = new Student(name);
        s.setMark(n);
        System.out.println("retreive "+s.getMark());
        s.display();

       }
}