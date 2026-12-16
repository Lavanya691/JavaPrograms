import java.util.*;

public class AtmNotes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Amount : ");
        int amount = sc.nextInt();

        int thousand = amount / 1000;
        amount = amount % 1000;

        int fivehundread = amount / 500;
        amount = amount % 500;

        int hundread = amount / 100;
        amount = amount % 100;

        System.out.println("Number of thousand notes are : " + thousand);
        System.out.println("Number of fivehundread notes are : " + fivehundread);
        System.out.println("Number of hundread notes are : " + hundread);
    }

}
