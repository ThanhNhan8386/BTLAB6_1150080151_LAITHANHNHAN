package bai1;

import org.junit.Test;

/**
 * BÀI 1 – Class kiểm thử AirthematicTest.
 * Sử dụng @Test(expected = ArithmeticException.class) để kiểm tra
 * khi chia cho 0 thì có ném đúng ArithmeticException hay không.
 */
public class AirthematicTest {

    /**
     * Test chia cho 0 phải ném ArithmeticException.
     * @Test(expected = ArithmeticException.class) đảm bảo test PASS
     * khi và chỉ khi ngoại lệ ArithmeticException được ném ra.
     */
    @Test(expected = ArithmeticException.class)
    public void testChiaCho0() {
        JunitMessage.chia(10, 0);
    }
}
