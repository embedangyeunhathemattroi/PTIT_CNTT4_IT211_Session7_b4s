package com.example.javawebservice_session07_baitap04.aspect;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Aspect
@Component
public class LoggingExceptionAspect {

    @AfterThrowing(
            pointcut = "execution(* com.example.javawebservice_session07_baitap04.service.*.*(..))",
            throwing = "ex"
    )
    public void logSystemErrorSecretly(JoinPoint joinPoint, RuntimeException ex) {
        String methodName = joinPoint.getSignature().getName();
        String arguments = Arrays.toString(joinPoint.getArgs());

        System.err.println("\n[INTERNAL SYSTEM LOG - CRITICAL]");
        System.err.println("-> Phát hiện lỗi tại hàm: " + methodName);
        System.err.println("-> Tham số đầu vào nhận được: " + arguments);


    }
}