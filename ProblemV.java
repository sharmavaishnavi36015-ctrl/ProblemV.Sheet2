package Sheet2;

import java.util.Scanner;

public class ProblemV {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
 
        int number = 1;
 
        for (int i = 1; i <= n; i++) {
            System.out.println(number + " " + (number + 1) + " " + (number + 2) + " PUM");
            number = number + 4;
        }
    }
}
