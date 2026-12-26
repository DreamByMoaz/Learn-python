public class Main {
    static int add(int a, int b) {
        return a + b;
    }

    static int subtract(int a, int b) {
        return a - b;
    }

    static boolean isEven(int n) {
        return n % 2 == 0;
    }

    static int[] minMax(int a, int b) {
        if (a < b) {
            return new int[] {a, b};
        }
        return new int[] {b, a};
    }

    public static void main(String[] args) {
        System.out.println(add(2, 3));
        System.out.println(isEven(4));
        int[] result = minMax(7, 3);
        System.out.println(result[0] + " " + result[1]);
        System.out.println(subtract(10, 4));
    }
}
