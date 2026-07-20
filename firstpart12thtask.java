public class firstpart12thtask {
    public static int arrsum(int []arr, int n){
        if (n == arr.length) // shart beryabmiz agar n arr lengthga teng bo'lsa to'xtaymiz
            return 0; //boshqa qolgan elementlar yo'q , 0 qaytaramiz
        return arr[n]+arrsum(arr, n+1); //hozirgi elementni (arr[n]) qolgan elementlar yig'indisiga (arrsum) qo'shyabmiz
    }
    }
//12th find summ task
