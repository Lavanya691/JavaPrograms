// import java.util.*;

// public class Rec {

//     public static void main(String[] args) {

//         int n = 2;
//         hw(n);
//     }

//     private static void hw(int n) {
//         if (n == 0) {
//             return;
//         }
//         System.out.println("Hello World" + n);
//         hw(n - 1);
//         System.out.println("Hello World" + n);

//     }
// }

// Output: 
// Hello World2
// Hello World1
// Hello World1
// Hello World2

// import java.util.*;

// public class Rec {
//     private static void ntoone(int n) {
//         if (n == 0) {
//             return;
//         }
//         System.out.println(n);
//         ntoone(n - 1);
//     }

//     public static void main(String[] args) {
//         int n = 3;
//         ntoone(n);
//     }
// }
// method 2
// private static void ntoone(int i, int n) {
// if (i > n) {
// return;
// }
// System.out.println(n);
// ntoone(i, n - 1);
// }

// public static void main(String[] args) {
// int n = 3;
// int i = 1;
// ntoone(i, n);
// Output:
// 5
// 4
// 3
// 2
// 1

// sum of n natural numbers
// import java.util.*;

// public class Rec {
//     public static int NN(int n) {
//         if (n == 0) {
//             return 0;
//         }
//         int val = NN(n - 1);
//         return n + val;
//     }

//     public static void main(String[] args) {
//         int n = 3;
//         int sum = NN(n);
//         System.out.println(sum);
//     }
// }

// factorial
// import java.util.*;

// public class Rec {
//     public static int fact(int i, int n) {
//         if (i == n) {
//             return i;
//         }
//         if (n == 1 || n == 0) {
//             return n;
//         }
//         int res = i * fact(i + 1, n);
//         return res;
//     }

//     public static void main(String[] args) {
//         int n = 5;
//         int i = 1;
//         int ans = fact(i, n);
//         System.out.println(ans);
//     }
// }

// Palindrome
// import java.util.*;

// public class Rec {
//     public static boolean CheckPalindrome(String s, int si, int ei) {
//         if (ei < si) {
//             return true;
//         }
//         if (s.charAt(si) == s.charAt(ei)) {
//             return false;
//         }
//         return CheckPalindrome(s, si + 1, ei - 1);
//     }

//     public static void main(String[] args) {
//         String s = "abbcbba";
//         System.out.println(CheckPalindrome(s, 0, s.length() - 1));
//     }
// }

// digit count
// import java.util.*;
// public class Rec {
//     static int count(int n) {
//         if (n == 0) // base case
//             return 0;

//         return 1 + count(n / 10); // recursive call
//     }
//     public static void main(String[] args) {
//         int n = 98765;
//         System.out.println(count(n));
//     }
// }

// Cutting Rope Length
import java.util.*;

public class Rec {
    public static int ropecutting(int ropelength, int cut1, int cut2, int cut3) {
        if (ropelength == 0) {
            return 1;
        }
        if (ropelength < 0) {
            return 0;
        }
        int possiblecuts = 0;
        possiblecuts += ropecutting(ropelength - cut1, cut1, cut2, cut3);
        possiblecuts += ropecutting(ropelength - cut2, cut1, cut2, cut3);
        possiblecuts += ropecutting(ropelength - cut3, cut1, cut2, cut3);
        return possiblecuts;
    }

    public static void main(String[] args) {
        int ropelength = 5;
        int cut1 = 2;
        int cut2 = 5;
        int cut3 = 1;
        int val = ropecutting(ropelength, cut1, cut2, cut3);
        System.out.println(val);
    }
}