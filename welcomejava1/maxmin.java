package welcomejava1;
import java.util.*;
public class maxmin {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number 1 :");
        int num1 = sc.nextInt();

        System.out.print("Enter number 2 :");
        int num2 = sc.nextInt();

        int max, min;
        if (num1 >= num2){
             max = num1;
             min = num2;
        }
        else{
             max = num2;
             min = num1;
        }
        System.out.printf("Number 1 is : %d\n", num1);
        System.out.printf("Number 2 is : %d\n", num2);
        System.out.println("Maximum ("+ num2 + "," + num1 + ")=" +max);
        System.out.printf("Minimum (%d,%d)=%d\n",num1,num2,min);
        

        sc.close();
    }
    
}
