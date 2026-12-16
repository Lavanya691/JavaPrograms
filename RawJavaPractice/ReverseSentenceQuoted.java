import java.util.Scanner;

public class ReverseSentenceQuoted {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String input = sc.nextLine();

        String[] words = input.trim().split("\\s+");
        StringBuilder reversed = new StringBuilder("\"");
        for (int i = words.length - 1; i >= 0; i--) {
            reversed.append(words[i]);
            if (i != 0) {
                reversed.append(" ");
            }
        }
        reversed.append("\"");
        System.out.println(reversed.toString());
        sc.close();
    }
}
