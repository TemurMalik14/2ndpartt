public class The1stpart {
    public static boolean wordPalindrome(String n) {

        if (n.length() <= 1) {//agar nlength 1ga teng yoki kichik bo'lsa
            return true;//to'g'ri qaytarilad
        }

        String first = n.substring(0, 1);           // birinchi harf
        String last = n.substring(n.length() - 1);    // oxirgi harf

        if (first !=last) {//agar birinchi harf oxirgi harfga teng bo'lmasa noto'g'ri qaytar
            return false;
        }

        return wordPalindrome(n.substring(1, n.length() - 1)); // o'rtasini qoldirib qayta chaqiramiz
    }
}
