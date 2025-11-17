public class Algebra {
    public static void main(String args[]) {
        System.out.println(plus(2,3));
        System.out.println(minus(7,2));
        System.out.println(minus(2,7));
        System.out.println(times(3,4));
        System.out.println(plus(2,times(4,2)));
        System.out.println(pow(5,3));
        System.out.println(pow(3,5));
        System.out.println(div(12,3));
        System.out.println(div(5,5));
        System.out.println(div(25,7));
        System.out.println(mod(25,7));
        System.out.println(mod(120,6));
        System.out.println(sqrt(36));
        System.out.println(sqrt(263169));
        System.out.println(sqrt(76123));
    }

    public static int plus(int x1, int x2) {
        for (int i = 0; i < x2; i++) {
            x1++;
        }
        return x1;
    }

    public static int minus(int x1, int x2) {
        for (int i = 0; i < x2; i++) {
            x1--;
        }
        return x1;
    }

    public static int times(int x1, int x2) {
        int temp = x1;
        for (int i = 1; i < x2; i++) {
            x1 = plus(x1, temp);
        }
        return x1;
    }

    public static int pow(int x, int n) {
        if (n == 0) return 1;

        int temp = x;
        for (int i = 1; i < n; i++) {
            x = times(x, temp);
        }
        return x;
    }

    public static int div(int x1, int x2) {
        if (x1 < x2) return 0;

        int count = 0;
        while (x1 >= x2) {
            x1 = minus(x1, x2);
            count++;
        }
        return count;
    }

    public static int mod(int x1, int x2) {
        while (x1 >= x2) {
            x1 = minus(x1, x2);
        }
        return x1;
    }

    // FIXED √ FUNCTION
    public static int sqrt(int x) {
        int i = 1;

        while (minus(times(i, i), x) <= 0) {
            i = plus(i, 1);
        }

        return minus(i, 1);
    }
}
