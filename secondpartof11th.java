import java.util.Scanner;

public class secondpartof11th {
public static void main(String[] args){
    firstpartof11th myobj = new firstpartof11th();
    Scanner input = new Scanner(System.in);

    System.out.print("Enter length: ");
    int length = input.nextInt();
    int[] arr = new int[length];
    System.out.print("Enter elements: ");
    for (int i=0; i<length; i++){
        arr[i] = input.nextInt();
    }
    System.out.print("Maximum: "+myobj.findMax(arr, 0));
}
}