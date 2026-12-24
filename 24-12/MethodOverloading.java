class MethodOverloading{
    void car(int a , int b){
          System.out.println(a+b);
    }
    void car(int a,int b,int c){
        System.out.println(a+b+c); 
    }
    int car(int a){
 return a;
    }
    public static void main(String [] args){
    MethodOverloading m = new MethodOverloading();
     m.car(10,5);
    }
}