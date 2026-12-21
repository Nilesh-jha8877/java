package FunctionsInJAVA;

public class LarjestOfThreeNo {
    static int larjest(int a ,int b ,int c) {
    if (a>b && a>c) return a;
    else if (b>c && b>a)  return b;
    else return c;

    }
    static void main(String[] args) {
        System.out.println(larjest(7,9,10));
    }
}
