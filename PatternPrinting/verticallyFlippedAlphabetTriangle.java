package PatternPrintingInJAVA;

import java.util.Scanner;

public class verticallyFlippedAlphabetTriangle {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of row and column :");
        int r = sc.nextInt();
        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <=r-i;j++){
                System.out.print("  ");
            }
            for (int k = 1; k <=i ; k++) {
                System.out.print((char)(i+64) + " ");
            }
            System.out.println();
        }
    }
}
