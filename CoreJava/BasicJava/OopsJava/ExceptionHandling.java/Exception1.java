class Hello {
    public static void main(String[] args) {
        int a = 2;
        int b = 0;
        try {
            int div = a / b;
            System.out.println(div);
        } catch (ArithmeticException e) {
            e.printStackTrace();
            System.out.println(e);
            System.out.println(e.getMessage());
        }

    }
}
