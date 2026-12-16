// import java.util.*;

// public class GcdOrHcf {
//     public static void main(String[] args) {
//         int a = 13;
//         int b = 7;
//         int GCD = Math.min(a, b);
//         while (!(a % GCD == 0 && b % GCD == 0)) {
//             GCD--;
//         }
//         System.out.println(GCD);
//     }
// }

import java.util.*;

public class GcdOrHcf {
    public static void main(String[] args) {
        int a = 4;
        int b = 6;

        while (a != b) {
            if (a > b) {
                a = a - b;
            } else {
                b = b - a;
            }
        }
        System.out.println(b);
    }
}