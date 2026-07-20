//9th reversea number
public class the1stpart {
    public static int pal(int n, int rev){
        if (n==0)
            return rev;
        return pal(n/10, rev*10+n%10);
    }
}


