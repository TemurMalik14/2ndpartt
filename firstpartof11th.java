//11 fin max arr element
public class firstpartof11th {
    public static int findMax(int[] arr, int n) {

            if (n == arr.length - 1)
                return arr[n];
            int max = findMax(arr, n + 1);
            if (arr[n] > max)
                return arr[n];
            return max;
        }
    }
