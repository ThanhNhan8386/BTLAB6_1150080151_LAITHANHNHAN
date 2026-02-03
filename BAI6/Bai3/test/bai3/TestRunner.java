package bai3;

import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

/**
 * BÀI 3 – Lớp TestRunner để chạy test (ErrorCollectorExample).
 * Chạy bằng: java bai3.TestRunner hoặc qua Maven: mvn test
 */
public class TestRunner {

    public static void main(String[] args) {
        Result result = JUnitCore.runClasses(ErrorCollectorExample.class);

        System.out.println("Số test chạy: " + result.getRunCount());
        System.out.println("Số test fail: " + result.getFailureCount());
        System.out.println("Thời gian (ms): " + result.getRunTime());

        for (Failure failure : result.getFailures()) {
            System.out.println("FAIL: " + failure.getDescription());
            System.out.println("  " + failure.getMessage());
            if (failure.getException() != null) {
                failure.getException().printStackTrace();
            }
        }

        System.out.println(result.wasSuccessful() ? "TẤT CẢ TEST PASS" : "CÓ TEST FAIL");
    }
}
