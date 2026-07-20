import java.util.Scanner;

public class the2ndpart {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        the1stpart myobj = new the1stpart();

        System.out.print("Sonni kiriting: ");
        int s = input.nextInt();

        int reverse = myobj.pal(s,0);
        if (s == reverse) {
            System.out.println(s + " - palindrom ");
        } else {
            System.out.println(s + " - not palindrom ");
        }
    }
}
