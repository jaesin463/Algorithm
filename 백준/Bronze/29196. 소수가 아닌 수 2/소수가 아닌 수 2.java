import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double inputDecimal = scanner.nextDouble();

        int decimalPart = (int) (inputDecimal * 1_000_000_000); // 10^9

        int[] fraction = convertToFraction(decimalPart);
        System.out.println("YES");
        System.out.println(fraction[0] + " "+fraction[1]);
    }

    // 최대공약수 계산
    static int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }

    // 소수를 기약분수로 변환
    static int[] convertToFraction(int decimalPart) {
        int numerator = decimalPart;
        int denominator = 1_000_000_000;

        int gcdValue = gcd(numerator, denominator);
        numerator /= gcdValue;
        denominator /= gcdValue;

        int[] result = {numerator, denominator};
        
        return result;
    }
}
