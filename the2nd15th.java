import java.util.Scanner;

public class the2nd15th {

    public static void main(String[] args) {
        the1st15th myobj = new the1st15th();

        Scanner input = new Scanner(System.in);
        System.out.print("enter word: ");
        String word = input.nextLine();

        System.out.print("enter what youre searching: ");
        String wordString = input.nextLine();
        char sign = wordString.charAt(0);

        int answer = myobj.countChar(word, sign, 0);

        System.out.println("'" + sign + "' word " +  " were this many"+answer);
    }
}

