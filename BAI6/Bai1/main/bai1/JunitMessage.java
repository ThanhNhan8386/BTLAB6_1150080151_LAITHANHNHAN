package bai1;

/**
 * BÀI 1 – Kiểm thử ngoại lệ ArithmeticException
 * Class JunitMessage: xử lý phép chia hai số.
 * Khi chia cho 0 sẽ phát sinh ArithmeticException.
 */
public class JunitMessage {

    /**
     * Thực hiện phép chia a cho b.
     *
     * @param a số bị chia
     * @param b số chia
     * @return thương a / b
     * @throws ArithmeticException khi b = 0 (chia cho 0)
     */
    public static int chia(int a, int b) {
        return a / b;
    }
}
