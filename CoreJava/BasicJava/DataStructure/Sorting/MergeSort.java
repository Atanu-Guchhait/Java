// package DataStructure.Sorting;

// import java.util.Arrays;

// class Demo {
//     public static void Conquer(int arr[], int si, int mid, int ei) {
//         int merged[] = new int[ei - si + 1];
//         int idx1 = si;
//         int idx2 = mid + 1;
//         int x = 0;

//         while (idx1 <= mid && idx2 <= ei) {
//             if (arr[idx1] < arr[idx2]) {
//                 merged[x] = arr[idx1];
//                 x++;
//                 idx1++;
//             } else {
//                 merged[x] = arr[idx2];
//                 x++;
//                 idx2++;
//             }
//         }

//         while (idx1 <= mid) {
//             merged[x] = arr[idx1];
//             x++;
//             idx1++;
//         }

//         while (idx2 <= ei) {
//             merged[x] = arr[idx2];
//             x++;
//             idx2++;
//         }

//         for (int i = 0, j = si; i < merged.length; i++, j++) {
//             arr[j] = merged[i];
//         }
//     }

//     public static void Divide(int arr[], int si, int ei) {
//         if (si >= ei) {
//             return;
//         } else {
//             int mid = (si + ei) / 2;
//             Divide(arr, si, mid);
//             Divide(arr, mid + 1, ei);
//             Conquer(arr, si, mid, ei);
//         }
//     }

//     public static void main(String[] args) {
//         int arr[] = { 12, 34, 67, 79, 34 };
//         int si = 0;
//         int ei = arr.length - 1;
//         System.out.println(Arrays.toString(arr));
//     }
// }