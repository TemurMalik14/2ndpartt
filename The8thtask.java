public class The8thtask {
    public static int reverse(int n) {
        if (n == 0) {

            return n;

        }
        System.out.print(n % 10);
        reverse(n / 10);

        return n;
    }
    }

