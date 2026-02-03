package bai2;

import org.junit.Test;

/**
 * BÀI 2 – Cách 3: Kiểm thử ngoại lệ bằng try-catch trong test.
 * Bắt ngoại lệ, kiểm tra loại và message, fail nếu không ném.
 */
public class PersonTest_TryCatch {

    /**
     * Cách 3: Dùng try-catch.
     * Gọi code có thể ném ngoại lệ trong try; bắt trong catch.
     * Nếu không ném ngoại lệ thì gọi fail() để test FAIL.
     */
    @Test
    public void testAgeAm_TryCatch() {
        try {
            new Person("Le Van C", -10);
            org.junit.Assert.fail("Phải ném IllegalArgumentException khi age < 0");
        } catch (IllegalArgumentException e) {
            org.junit.Assert.assertTrue(
                e.getMessage().contains("Tuổi không được âm")
            );
        }
    }
}
