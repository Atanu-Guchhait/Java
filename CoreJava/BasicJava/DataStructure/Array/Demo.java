package DataStructure.Array;

class Demo {
    static void printArray(int[] arr) {
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Creating and passing an anonymous array
        printArray(new int[] { 1, 2, 3, 4, 5 });
    }
}
