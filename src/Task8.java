import java.util.Scanner;

class Fraction {
    int numerator;
    int denominator;

    int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    Fraction add(Fraction other) {
        Fraction res = new Fraction();
        res.numerator = this.numerator * other.denominator + other.numerator * this.denominator;
        res.denominator = this.denominator * other.denominator;

        int g = gcd(Math.abs(res.numerator), Math.abs(res.denominator));
        res.numerator /= g;
        res.denominator /= g;
        return res;
    }
}

public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Fraction f1 = new Fraction();
        f1.numerator = sc.nextInt();
        f1.denominator = sc.nextInt();

        Fraction f2 = new Fraction();
        f2.numerator = sc.nextInt();
        f2.denominator = sc.nextInt();

        Fraction sum = f1.add(f2);
        System.out.println(sum.numerator + "/" + sum.denominator);
    }
}