package homeworkjava;

import java.util.*;

public class loop {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int s, i;
        int code;

        System.out.println("Pratice program about loop!");
        System.out.println("\t1. For for loop");
        System.out.println("\t2. For while loop");
        System.out.println("\t3. For do/while loop");
        System.out.println("\t4. For label loop");
        System.out.println("\t5. for exit program");
        System.out.println("============================"); sc.nextLine();

        System.out.print("Enter n : ");
        int n = sc.nextInt();

        do {
            

            System.out.print("Enter code :");
            code = sc.nextInt();
            switch (code) {
                case 1: {
                    s = 0;
                    for (i = 1; i <= n; i++) {
                        s = s + i;
                    }
                    System.out.printf("\t.Sum is :%d\n", s);
                    break;
                }
                case 2: {
                    s = 0;
                    i = 1;
                    while (i <= n) {
                        s = s + i;
                        i++;
                    }
                    System.out.printf("\t.Sum is :%d\n", s);
                    break;
                }
                case 3: {
                    s = 0;
                    i = 1;
                    do {
                        s = s + i;
                        i++;
                    } while (i <= n);
                    System.out.printf("\t.Sum is :%d\n", s);
                    break;
                }
                case 4: {
                    s = 0;
                    Xozyer:
                    for (i = 1; i <= n; i++) {
                        while (true) {
                            s = s + i;
                            i += 1;
                            if (i > n) {
                                break Xozyer;

                            }
                        }
                    }
                    System.out.printf("\t.Sum is :%d\n", s);
                    break;
                }
            }
        } while (code != 5);
        System.out.print("Exit program!!");

    }

}
