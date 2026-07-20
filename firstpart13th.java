public class firstpart13th {
    public static void printarr(int []arr, int n) {
        if (n == arr.length) {
            return;
        }
        System.out.print(arr[n] + " ");
            printarr(arr, n + 1);
        }

    }

