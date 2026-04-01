package GeeksForGeeks2DArray;

class Demo {
    public static void main(String[] args) {
        int arr[][] = {
                { 8, 9, 4 },
                { 2, 6, 12 },
                { 7, 2, 10 }
        };

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - 1; j++) {
                if (j + 1 < arr.length && arr[j][i] > arr[j + 1][i]) {
                    int temp = arr[j][i];
                    arr[j][i] = arr[j + 1][i];
                    arr[j + 1][i] = temp;
                }
            }
        }

        // Print the sorted array
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
