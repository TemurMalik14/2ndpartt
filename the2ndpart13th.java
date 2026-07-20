import java.util.Scanner;

public class the2ndpart13th {
    public static void main(String[] args) {
        firstpart13th myobj = new firstpart13th();
        Scanner input = new Scanner(System.in);
        System.out.print("Enter length: ");
        int n = input.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }


        myobj.printarr(arr, 0);

    }
    }


