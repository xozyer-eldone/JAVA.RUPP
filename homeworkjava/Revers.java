package homeworkjava;
import java.util.Scanner;
public class Revers {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = cin.nextLine();
        String reversed = new StringBuilder(input).reverse().toString();
        System.out.println("Reversed string: " + reversed);
        

        cin.close();
    }
    
}

