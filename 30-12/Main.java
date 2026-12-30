
    class Parent extends Thread{
        public void run(){
            for(int i =0;i<5;i++){
                System.out.println("hii " +Thread.currentThread().getId());
                try {
                    Thread.sleep(2000);
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        }
    }
    class Child extends Thread{
        public void run(){
            for(int i =0;i<5;i++){
            System.out.println("hello "+Thread.currentThread());
        }
    }
    }
    class Main{
    public static void main(String[] args) {
        Parent p = new Parent();
        
        p.start();
        try {
            p.join();
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println(p.getName());
        Child c = new Child();
        c.setName("CSE");
        c.start();

    }
}