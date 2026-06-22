package corejava.basics;

/*
 * Varargs (variable arguments) — pass any number of args of one type.
 *
 * Rules to remember:
 *   - The varargs parameter must be the LAST parameter.
 *   - A method can have at most ONE varargs parameter.
 *   - Inside the method, `c` is just an array (int[]).
 *
 * Run: java VarargsDemo.java
 */
public class VarargsDemo {

    // a and b are required; c soaks up everything else (possibly zero values).
    static int sum(int a, int b, int... c) {
        int total = a + b;
        for (int n : c) {
            total += n;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(sum(10, 20));              // 30  (c is empty)
        System.out.println(sum(10, 20, 1, 2, 3, 4, 5)); // 45
    }
}
