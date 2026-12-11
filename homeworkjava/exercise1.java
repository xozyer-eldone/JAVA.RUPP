package homeworkjava;
import java.util.Scanner;
public class exercise1 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.print("Enter x =");
        double x = cin.nextDouble();

        System.out.print("Enter y = ");
        double y = cin.nextDouble();

       double Sum = x + y ;
       double Sub = x - y ;
       double Mul = x * y ;

       if (y==0) {
        System.out.println("x/y=fail");
       }
       else{
        double Div = x / y ;
        System.out.println("​ផលចែកនៃ x / y = " + Div);
       }

       System.out.println("ផលបូកនៃ​​​ x + y = " + Sum);
       System.out.println("ផលដកនៃ​ x - y = " + Sub);
       System.out.println("​ផលគុណនៃ x * y = " + Mul);

        cin.close();
    }
    
}
