public class Constructor{
    String name;
    int age;
    Constructor(){ //string n , int a ;
     name="java";
     age = 18;
    }
    //void display(){
    //System.out.print(name);
    //}

    public static void main(String [] args){
     Constructor m = new Constructor();//"java",18
     System.out.print(m.name);
     System.out.print(m.age);
     //m.display();

    }
}