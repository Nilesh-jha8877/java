package String.java;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your word: ");
        String s1 = sc.nextLine();

        System.out.println("Enter your word: ");
        String s2 = sc.nextLine();

        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        boolean flag = true;

        if (s1.length() != s2.length()) {
            flag = false;
        } else {
            for (int i = 0; i < arr1.length; i++) {
                if (arr1[i] != arr2[i]) {
                    flag = false;
                    break;
                }
            }
        }

        if (flag == true)
            System.out.println("Valid Anagram");
        else
            System.out.println("Not a Anagram");
    }
}