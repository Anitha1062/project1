public class Sample{
    public static void main(String[]args){
        System.out.println("main start");
       System.out.println("m1()");
       System.out.println("main ends");
    }
    static int m1(){
        try{
            System.out.println("Try start");
            System.out.println(3/0);
            ystem.out.println("Try ends");
            return 1;
        }
        catch(ArithmeticException e){
            System.out.println("catch start");
            System.out.println("catch ends"); 
            return 2;
        }
        finally{
            System.out.println("finally");
        }
    }
}