import java.util.Scanner;

public class secondpart12th {
       public static void main (String[] args){
    firstpart12thtask myobj = new firstpart12thtask();//myobj orqali first part bilan 2nd oynani bog'layabmiz
           Scanner input = new Scanner(System.in);//inputni scanner qilib  olyabmiz
           System.out.print("Enter the length: ");//ekranga enter length chiqaryabmzi
           int n = input.nextInt();//n ni o'zgaruvchi sifatida olyabmiz
           int[] arr = new int[n];// array ochyabmiz
           System.out.print("Enter elements: ");//ekranga enter elements chiqarib olyabmiz
           for (int i=0; i<n; i++){//loop bilan 0dan n gacha sonlarni aylantirib olyabmiz
               arr[i] = input.nextInt();//arrayni ichiga elementlarni solyabmiz
           }
           System.out.print("sum: "+myobj.arrsum(arr, 0));//ekranga sumni chiqaryabmiz
       }
}
