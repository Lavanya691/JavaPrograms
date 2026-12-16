import java.util.*;

public class removeTraillingZeroes {
    public static void main(String[] args) {
        Long num = 213470750000L;
        Long reversed = 0L;
        while (num > 0) {
            long digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }
        while (reversed % 10 == 0) {
            reversed /= 10;
        }
        System.out.println(reversed);
    }
}
