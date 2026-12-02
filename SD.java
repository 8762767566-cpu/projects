public class SD {
    static void test(int[] data, int idx) {
        try {
            System.out.println("1. try: start");
            System.out.println("2. value = " + data[idx]);
            System.out.println("3. try: end");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("4. catch: " + e.getMessage());
        } finally {
            System.out.println("5. finally: always executed");
        }
        System.out.println("6. after try-catch-finally\n");
    }
    public static void main(String[] args) {
        int[] d = {10, 20, 30};
        System.out.println("--- Case 1: no exception ---");  test(d, 1);
        System.out.println("--- Case 2: exception ---");     test(d, 7);
    }
}