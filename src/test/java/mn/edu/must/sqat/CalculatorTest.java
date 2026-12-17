package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    @DisplayName("multiply: 0-ээр үржүүлэх")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(5, 0));
        assertEquals(0, calc.multiply(0, 5));
    }

    @Test
    @DisplayName("multiply: нэг тоо нь сөрөг")
    void multiplyNegative() {
        assertEquals(-12, calc.multiply(-3, 4));
    }

    @Test
    @DisplayName("multiply: хоёр сөрөг тооны үржвэр эерэг")
    void multiplyTwoNegatives() {
        assertEquals(12, calc.multiply(-3, -4));
    }

    @Test
    @DisplayName("multiply: int-ээс хэтрэхэд тойрсон утга буцаана (BVA)")
    void multiplyOverflowWrapsAround() {
        assertEquals(-2, calc.multiply(Integer.MAX_VALUE, 2));
    }

    @Test
    @DisplayName("divide: үлдэгдэлгүй хуваалт")
    void divideExact() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: сөрөг үр дүн 0 рүү таслагдана")
    void divideNegativeTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: хуваагдагч 0")
    void divideZeroDividend() {
        assertEquals(0, calc.divide(0, 5));
    }

    @Test
    @DisplayName("divide: 0-ийн хөрш хуваагч 1 ба -1 (BVA)")
    void divideByNeighboursOfZero() {
        assertEquals(7, calc.divide(7, 1));
        assertEquals(-7, calc.divide(7, -1));
    }

    @Test
    @DisplayName("divide: 0-д хуваахад exception")
    void divideByZeroThrows() {
        IllegalArgumentException ex =
            assertThrows(IllegalArgumentException.class, () -> calc.divide(1, 0));
        assertEquals("0-д хуваах боломжгүй: a = 1", ex.getMessage());
    }

    @Test
    @DisplayName("divide: MIN_VALUE / -1 нь int-ээс хэтэрч MIN_VALUE буцаана (BVA)")
    void divideMinValueByMinusOneOverflows() {
        assertEquals(Integer.MIN_VALUE, calc.divide(Integer.MIN_VALUE, -1));
    }

    @Test
    @DisplayName("percentOf: энгийн хувь")
    void percentOfBasic() {
        assertEquals(25.0, calc.percentOf(1, 4), 1e-9);
    }

    @Test
    @DisplayName("percentOf: бутархай хувь таслагдахгүй")
    void percentOfKeepsFraction() {
        assertEquals(12.5, calc.percentOf(1, 8), 1e-9);
    }

    @Test
    @DisplayName("percentOf: суурь 0 үед 0")
    void percentOfZeroBase() {
        assertEquals(0.0, calc.percentOf(5, 0), 1e-9);
    }

    @Test
    @DisplayName("percentOf: сөрөг тооны хувь сөрөг")
    void percentOfNegative() {
        assertEquals(-25.0, calc.percentOf(-1, 4), 1e-9);
    }

    @Test
    @DisplayName("percentOf: 100%-иас их хувь")
    void percentOfAboveHundred() {
        assertEquals(150.0, calc.percentOf(3, 2), 1e-9);
    }
}
