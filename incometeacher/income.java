package incometeacher;

import java.util.*;

public class income {

    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        String choice; String name;

        do {
            System.out.print("Enter name   :");
            name = cin.nextLine();

            System.out.print("Enter Id  :");
            int Id = cin.nextInt();

            System.out.print("Enter salary  :$");
            double salary = cin.nextDouble();

            System.out.print("Enter hour  : ");
            double hour = cin.nextDouble();

            System.out.print("Enter Rate  :$");
            double rate = cin.nextDouble();

            double Total = salary + (hour * rate);

            if (hour <= 0 || rate <= 0) {
                System.out.println("Failed to calculate income");
            } else {
                double tax = 0.0;
                if (Total <= 200)  {
                    tax = 0.02;
                } else if (Total <= 350) {
                    tax = 0.03;
                } else if (Total <= 500) {
                    tax = 0.05;
                } else if (Total <= 700) {
                    tax = 0.07;
                } else {
                    tax = 0.10;
                }
                double TotalTax = Total * tax;
                double TotalIncome = Total - TotalTax;

                System.out.println("================================");
                System.out.printf("Name : %s%n", name);
                System.out.printf("Id : %03d%n", Id);
                System.out.printf("Hours : %.2f%n", hour);
                System.out.printf("Rate : %.2f%n", rate);
                System.out.printf("salary : %.2f%n",salary);
                System.out.printf("Total : %.2f%n", Total);
                System.out.printf("tax : %.0f%%%n", tax * 100);
                System.out.printf("Total Tax : %.2f%n", TotalTax);
                System.out.printf("Total Income : %.2f%n", TotalIncome);
                System.out.println("================================");
            }
            System.out.print("Do you want to continue? (Y/N): ");
            choice = cin.next();
        } while (choice.equalsIgnoreCase("y"));
        
           System.out.println("Program Exited");
           cin.close();
    }
}
