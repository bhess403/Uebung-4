package h2;

public class H2_Main {

    public static void main(String[] args) {

        boolean x = false, y = false, a = false, b = false, c = false;
        int input = 10; // 0 | 1 | 10 | 11

        if (input == 10 || input == 11) {
            x = true;
        } else {
            x = false;
        }

        if (input == 11 || input == 1) {
            y = true;
        } else {
            y = false;
        }

        if (x && y) {
            a = true;
        }

        if (x || x != y) {
            b = true;
        }

        if (x == true && y == false || !x && !y) {
            c = true;
        }

        System.out.println("x: " + x);
        System.out.println("y: " + y);
        System.out.println("a: " + a);
        System.out.println("b: " + b);
        System.out.println("c: " + c);

    }
}
