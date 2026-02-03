package bai2;

import org.junit.Test;

/**
 * BÀI 2 – Cách 1: Kiểm thử ngoại lệ bằng @Test(expected = ...)
 * Test PASS khi constructor Person ném đúng IllegalArgumentException khi age < 0.
 */
public class PersonTest_Expected {

    /**
     * Cách 1: Dùng @Test(expected = IllegalArgumentException.class).
     * JUnit coi test thành công nếu trong test có ném đúng ngoại lệ đó.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testAgeAm_Expected() {
        new Person("Nguyen Van A", -1);
    }
}
