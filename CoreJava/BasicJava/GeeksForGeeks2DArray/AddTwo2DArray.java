package GeeksForGeeks2DArray;

class Demo {
    public static void main(String[] args) {
        int arr[][] = {
                { 1, 2, 3 },
                { 4, 3, 2 }
        };

        int brr[][] = {
                { 7, 6, 4 },
                { 2, 3, 6 }
        };

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                int sum = arr[i][j] + brr[i][j];
                System.out.print(sum + " ");
            }
            System.out.println();
        }
    }
}