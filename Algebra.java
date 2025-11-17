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

    // ----------- BASIC OPERATIONS --------------

    public static int plus(int x1, int x2) {
        if (x2 >= 0) {
            for (int i = 0; i < x2; i++) x1++;
        } else {
            for (int i = 0; i < -x2; i++) x1--;
        }
        return x1;
    }

    public static int minus(int x1, int x2) {
        return plus(x1, -x2);
    }

    // ----------- MULTIPLICATION --------------

    public static int times(int x1, int x2) {
        int result = 0;
        boolean neg = false;

        if (x1 < 0) { x1 = -x1; neg = !neg; }
        if (x2 < 0) { x2 = -x2; neg = !neg; }

        for (int i = 0; i < x2; i++) {
            result = plus(result, x1);
        }

        return neg ? -result : result;
    }

    // ----------- POWER ------------------------

    public static int pow(int x, int n) {
        if (n == 0) return 1;

        boolean negBase = x < 0;
        x = x < 0 ? -x : x;

        int result = x;

        for (int i = 1; i < n; i++) {
            result = times(result, x);
        }

        // If base was negative and exponent odd → negative result
        if (negBase && (n % 2 == 1)) result = -result;

        return result;
    }

    // ----------- DIVISION ---------------------

    public static int div(int x1, int x2) {

        if (x2 == 0) return 0; // undefined but safe

        boolean neg = false;
        if (x1 < 0) { x1 = -x1; neg = !neg; }
        if (x2 < 0) { x2 = -x2; neg = !neg; }

        int q = 0;
        while (x1 >= x2) {
            x1 = minus(x1, x2);
            q++;
        }

        return neg ? -q : q;
    }

    // ----------- MODULO -----------------------

    public static int mod(int x1, int x2) {
        boolean neg = x1 < 0;
        x1 = x1 < 0 ? -x1 : x1;
        x2 = x2 < 0 ? -x2 : x2;

        while (x1 >= x2) {
            x1 = minus(x1, x2);
        }

        return neg ? -x1 : x1;
    }

    // ----------- SQUARE ROOT -------------------

    public static int sqrt(int x) {
        int i = 1;
        while (minus(times(i, i), x) <= 0) {
            i = plus(i, 1);
        }
        return minus(i, 1);
    }
}
