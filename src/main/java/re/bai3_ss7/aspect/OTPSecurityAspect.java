package re.bai3_ss7.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import re.bai3_ss7.annotation.RequiresOTP;

@Aspect
@Component
public class OTPSecurityAspect {

    @Before("@annotation(requiresOTP)")
    public void verifyOTP(JoinPoint joinPoint, RequiresOTP requiresOTP) {

        Object[] args = joinPoint.getArgs();

        String otp = null;

        // Tìm tham số String cuối cùng làm OTP
        for (Object arg : args) {
            if (arg instanceof String) {
                otp = (String) arg;
            }
        }

        // Kiểm tra bẫy dữ liệu
        if (otp == null || otp.trim().isEmpty()) {
            throw new RuntimeException("OTP không được để trống!");
        }

        // Giả lập xác thực OTP
        if (!verifyOtp(otp)) {
            throw new RuntimeException("OTP không hợp lệ!");
        }

        System.out.println("OTP hợp lệ -> Cho phép thực hiện giao dịch.");
    }

    private boolean verifyOtp(String otp) {
        return "123456".equals(otp);
    }
}