package Week04;
import java.util.Scanner;
public class Assignment07 {
    public static String reverse(String text){
        StringBuilder reversed = new StringBuilder();
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed.append(text.charAt(i));
        }
        return reversed.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        System.out.println("Reversed version is "+reverse(text));
    }
}
