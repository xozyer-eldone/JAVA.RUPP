package incometeacher;

import java.util.*;

public class income2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double income,
                hour,
                salary,
                rate;

        double total,
                tax,
                totalTax,
                totalIncome;

        String name;
        String career;
        String choice;

        int id;

        do {
        System.out.print("Enter your name: ");
        name = sc.nextLine();
        
        System.out.print("Enter your career:");
        career = sc.nextLine();

        System.out.print("Enter your ID:");
        id = sc.nextInt();

        System.out.print("Enter your hour worked: ");
        hour = sc.nextDouble();

        System.out.print("Enter your rate:"+"$");
        rate = sc.nextDouble();

        System.out.print("Enter your salary:" + "$");
        salary = sc.nextDouble();

        total = salary + (hour * rate);

        if (hour <= 0 || rate <= 0 || salary <= 0) {
            System.out.print("Invalid input. Please enter positive values. \n");
        }
        else {
        if (total <= 120) {
            totalTax = total * 0.0;
        } else if (total <= 200) {
            totalTax = total * 0.02;
        } else if (total <= 350) {
            totalTax = total * 0.05;
        } else if (total <= 500) {
            totalTax = total * 0.07;
        } else if (total <= 700) {
            totalTax = total * 0.09;
        } else {
            totalTax = total * 0.10;
        }

        tax = totalTax / total * 100;
        totalIncome = total - totalTax;

        System.out.printf("==========<Data and information per person>==========%n");
        System.out.printf("Name: %s%n", name);
        System.out.printf("ID: %03d%n", id);
        System.out.printf("Career: %s%n", career);
        System.out.printf("Hour worked: %.2f hours%n", hour);
        System.out.printf("Rate: %.2f$%n", rate);
        System.out.printf("Salary: %.2f$%n", salary);
        System.out.printf("Total: %.2f$%n", total);
        System.out.printf("Tax: %.0f%%%n", tax);
        System.out.printf("Total Tax: %.2f$%n", totalTax);
        System.out.printf("Total Income: %.2f$%n", totalIncome);
        System.out.printf("=====================================================%n");

    }

    System.out.print("Do you want to continue? (Y/N):  \n");
    choice = sc.next();  
    sc.nextLine();  

    } while (choice.equalsIgnoreCase(choice));
   
    System.out.println("Program exited.");
    sc.close();
    }
}
 