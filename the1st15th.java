public class the1st15th {
    public static int countChar(String a, char sign, int i) {
        if(i==a.length()){
            return 0;
        }else{
            int leftovern = countChar(a, sign, i + 1);
            if (a.charAt(i) == sign) {
                return leftovern + 1; // hozirgi harf mos kelsa, 1 qo'shing
            } else {
                return leftovern; // mos kelmasa, o'zgarishsiz qaytaring
            }
        }
    }
        }

