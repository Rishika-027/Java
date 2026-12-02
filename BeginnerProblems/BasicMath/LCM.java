package BeginnerProblems.BasicMath;

import java.util.Scanner;

public class LCM {
    public static int findGCD(int a, int b) {
        int gcd = 1;

        for (int i = 1; i < Math.min(a, b); i++) {
            if (a % i == 0 && b % i == 0) {
                gcd = i;
            }
        }
        return gcd;
    }

    public static long findLCM(int n1, int n2) {
        int gcdVal = findGCD(n1, n2);

        return (long) (n1 / gcdVal) * n2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();

        LCM lcm = new LCM();
        System.out.println(lcm.findLCM(n1, n2));
    }
}
