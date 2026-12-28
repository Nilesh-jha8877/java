package FunctionsInJAVA;

import java.util.Scanner;

public class SwapUsingFunction {
    static void swap(int a ,int b) {
    int temp;
    temp=a;
     a=b;
     b=temp;
        System.out.println("After swapping value of a and b :"+a+" "+b);
    }
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of a :");
        int a=sc.nextInt();
        System.out.println("Enter the value of b :");
        int b= sc.nextInt();
        System.out.println("before swapping value of a and b :"+a+" "+b );
        swap(a,b);
    }
}
