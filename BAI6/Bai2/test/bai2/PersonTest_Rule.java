package bai2;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

/**
 * BÀI 2 – Cách 2: Kiểm thử ngoại lệ bằng ExpectedException Rule.
 * Cho phép kiểm tra thêm message hoặc cause của ngoại lệ.
 */
public class PersonTest_Rule {

    /**
     * Rule ExpectedException: khai báo ngoại lệ mong đợi.
     */
    @Rule
    public ExpectedException thrown = ExpectedException.none();

    /**
     * Cách 2: Dùng @Rule ExpectedException.
     * Có thể expectMessage() để kiểm tra nội dung thông báo lỗi.
     */
    @Test
    public void testAgeAm_Rule() {
        thrown.expect(IllegalArgumentException.class);
        thrown.expectMessage("Tuổi không được âm");
        new Person("Tran Thi B", -5);
    }
}
