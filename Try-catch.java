import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;
public class Example{
    public static void main(String[]args){throws SQLException
        System.out.println(10/0);
        class A{
            int =10;
        }
        class B extends A{
            B ob=(B)new A();  //classcastException
            A ob=null;
         System.out.println(ob.a);  //NullpointerException
         Scanner sc=new Scanner(System.in);
         int a=sc.nextInt();  //hi ---Inputmismatch Exception
         int a[]={10,20,30,40,50};
         System.out.println(a[0]); //10
         System.out.println(a[6]); //ArrayIndexOutOfBoundException
         int a[]=new [-10]; // Negative ArraySize Exception
         String s="hello";
         System.out.println(s.charAt(0));//H
         System.out.println(s.charAt(6)); //StringIndexOutOfBoundException
        }
    }

}