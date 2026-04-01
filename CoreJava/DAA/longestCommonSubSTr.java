// import java.util.Arrays;
// import java.util.*;


// class Demo {
//     public static void main(String[] args) {
//         String str1 = "ABCDGH";
//         String str2 = "AEDFHR";
//         int m = str1.length();
//         int n = str2.length();

//         System.out.println("Length of LCS is " + lcs(str1, str2, m, n));
//     }

//     public static int lcs(String str1, String str2, int m, int n) {
//         int[][] dp = new int[m + 1][n + 1];

//         for (int i = 0; i <= m; i++) {
//             for (int j = 0; j <= n; j++) {
//                 if (i == 0 || j == 0)
//                     dp[i][j] = 0;
//                 else if (str1.charAt(i - 1) == str2.charAt(j - 1))
//                     dp[i][j] = dp[i - 1][j - 1] + 1;
//                 else
//                     dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
//             }
//         }

//         return dp[m][n];
//     }
// }
