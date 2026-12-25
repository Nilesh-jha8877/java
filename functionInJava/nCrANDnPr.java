package FunctionsInJAVA;

import java.util.Scanner;

public class nCrANDnPr {
    static int sahil(int y) {
        int f=1;
        for (int i = 1; i <=y; i++) {
            f*=i;
        }
        return f;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of n :");
        int n=sc.nextInt();
        System.out.println("Enter the value of r :");
        int r= sc.nextInt();
        int x=sahil(n)/(sahil(r)*sahil(n-r));
        int z=sahil(n)/sahil(n-r);

        System.out.println("ncr"+ x);
        System.out.println("npr"+ z);

    }
}
