
public class MemoryLab {

    // 1. StackOverflowError experiment
    static int count = 0;

    static void recursiveMethod() {
        count++;
        recursiveMethod();
    }

    static void stackTest() {
        count = 0;

        try {
            recursiveMethod();
        } catch (StackOverflowError e) {
            System.out.println("StackOverflowError occurred!");
            System.out.println("Recursion depth: " + count);
        }
    }

    // 2. OutOfMemoryError experiment
    static void memoryTest() {
        try {
            java.util.ArrayList<byte[]> list =
                    new java.util.ArrayList<>();

            while (true) {
                list.add(new byte[1024 * 1024]);
            }

        } catch (OutOfMemoryError e) {
            System.out.println("OutOfMemoryError occurred!");
        }
    }

    // 3. String performance comparison
    static void stringTest() {

        int n = 20000;

        long start = System.nanoTime();

        String s = "";
        for (int i = 0; i < n; i++) {
            s += "A";
        }

        long end = System.nanoTime();

        System.out.println("String += time: "
                + (end - start) / 1_000_000.0 + " ms");

        start = System.nanoTime();

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            sb.append("A");
        }

        end = System.nanoTime();

        System.out.println("StringBuilder time: "
                + (end - start) / 1_000_000.0 + " ms");
    }

    // 4. Garbage Collection experiment
    static void gcTest() {

        for (int i = 0; i < 100; i++) {
            byte[] data = new byte[1024 * 1024];
        }

        System.gc();

        System.out.println("Garbage Collection requested.");
    }

    // 5. Integer Cache experiment
    static void integerTest() {

        Integer a = 100;
        Integer b = 100;

        Integer x = 200;
        Integer y = 200;

        System.out.println("100 == 100 : " + (a == b));
        System.out.println("200 == 200 : " + (x == y));

        System.out.println("200 equals 200 : " + x.equals(y));
    }

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Choose an experiment:");
            System.out.println("stack");
            System.out.println("memory");
            System.out.println("string");
            System.out.println("gc");
            System.out.println("integer");
            return;
        }

        switch (args[0]) {

            case "stack":
                stackTest();
                break;

            case "memory":
                memoryTest();
                break;

            case "string":
                stringTest();
                break;

            case "gc":
                gcTest();
                break;

            case "integer":
                integerTest();
                break;

            default:
                System.out.println("Invalid experiment");
        }
    }
}
