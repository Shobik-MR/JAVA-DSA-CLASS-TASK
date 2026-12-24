
public class Main {
  private int b = 1000;
  void  deposit(int a){
    b+=a;
  }
  void  withdraw(int a){
    if(b>=a){
      b-= a;
      System.out.println(b);
    }
    else{
      System.out.println("Invalid");
    }
  }
  int getBalance(){
    return b;
  }
  void setBalance(int a){
    b = a;
    System.out.println(b);
  }
    public static void main(String[] args) {
         Main m = new Main();
         m.deposit(200);
         m.withdraw(100);
         m.setBalance(23400);
         System.out.println(m.getBalance());

    }
}