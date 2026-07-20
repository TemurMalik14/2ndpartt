import java.util.Scanner;

public class the8thtask2ndpart {
    public static void  main(String[] args) {
        The8thtask myobj = new The8thtask();
        Scanner input = new Scanner(System.in);
       System.out.print("Enter n: ");
        int n = input.nextInt();
        int result =myobj.reverse(n);
        System.out.println("\n");
    }
}
