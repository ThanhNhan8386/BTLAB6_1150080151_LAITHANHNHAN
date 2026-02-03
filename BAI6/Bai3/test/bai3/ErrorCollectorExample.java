package bai3;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ErrorCollector;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

import static org.hamcrest.CoreMatchers.*;
import static org.junit.Assert.*;

/**
 * BÀI 3 – Lớp kiểm thử sử dụng @Rule ErrorCollector.
 * ErrorCollector thu thập nhiều lỗi trong 1 test thay vì dừng ngay tại lỗi đầu tiên.
 * Dùng addError(Throwable) để ghi nhận lỗi.
 */
@RunWith(JUnit4.class)
public class ErrorCollectorExample {

    @Rule
    public ErrorCollector collector = new ErrorCollector();

    /**
     * Minh họa: nhiều assertion trong một test.
     * Nếu dùng assert thông thường, test dừng ở lỗi đầu tiên.
     * Dùng ErrorCollector.addError() thì tất cả lỗi đều được ghi nhận.
     */
    @Test
    public void testNhieuLoiDuocGhiNhan() {
        // Giả lập nhiều kiểm tra; mỗi lỗi được add vào collector
        collector.checkThat("Giá trị 1", 1, equalTo(1));

        try {
            assertEquals("Phải bằng 2", 2, 3);
        } catch (AssertionError e) {
            collector.addError(e);
        }

        try {
            assertTrue("Phải true", false);
        } catch (AssertionError e) {
            collector.addError(e);
        }

        try {
            assertThat(10, is(not(10)));
        } catch (AssertionError e) {
            collector.addError(e);
        }

        // Nếu có lỗi đã add, test sẽ fail và báo tất cả lỗi
    }
}
