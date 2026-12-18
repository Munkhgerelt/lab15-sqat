package mn.edu.must.sqat;

/** Энгийн тооны машин. */
public final class Calculator {
    /** Хоёр тооны нийлбэр. */
    public int add(int a, int b) {
        return a + b;
    }

    /** Хоёр тооны ялгавар. */
    public int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Хоёр тооны үржвэр.
     * Үржвэр {@code int} төрөлд багтахгүй бол Java-гийн дүрмээр үр дүнгийн доод 32 битийг буцаана.
     */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Бүхэл хуваалт. Бутархай хэсгийг тэг рүү чиглүүлэн тасална.
     *
     * @throws IllegalArgumentException хуваагч тэг бол
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        return a / b;
    }
    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }
}
