import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {

    public static boolean isSubsequence(String a, String b) {

        int i = 0;
        int j = 0;

        while (i < a.length() && j < b.length()) {

            if (a.charAt(i) == b.charAt(j)) {
                i++;
            }

            j++;
        }

        return i == a.length();
    }

    public static void main(String[] args) throws java.lang.Exception {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        for (int k = 0; k < t; k++) {

            String s = sc.next();
            String s1 = sc.next();

            if (isSubsequence(s, s1) || isSubsequence(s1, s)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}