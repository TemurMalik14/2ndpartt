public class the2ndpart {
    public static void main(String[] args) {
        The1stpart myobj = new The1stpart();//2ta oynani birlashtiryabmiz
        String word = "level";//level so'zini kiritayabmiz

        boolean answer = The1stpart.wordPalindrome(word);// boooleanbilan answer ni o'zgarivchi sifatida olyabmiz

        if (answer) {//agar javob
            System.out.println("Palindrome"+word);//palindrome ekranga chiqqadi
        } else {//aks holda
            System.out.println("Not Palindrome"+word);//not palindrome ekranga chiqadi
        }
    }
}

