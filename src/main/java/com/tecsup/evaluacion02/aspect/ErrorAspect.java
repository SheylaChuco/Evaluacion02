package com.tecsup.evaluacion02.aspect;
import com.tecsup.evaluacion02.service.AuditoriaService;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ErrorAspect {
    @Autowired
    private AuditoriaService auditoriaService;

    @AfterThrowing(
            pointcut = "execution(* com.tecsup.evaluacion02.service.*.*(..))",
            throwing = "ex"
    )
    public void capturarError(JoinPoint joinPoint, Exception ex) {
        System.out.println("❌ ERROR AOP en " + joinPoint.getSignature().getName()
                + ": " + ex.getMessage());

        auditoriaService.registrar(
                "ERROR",
                joinPoint.getSignature().getName(),
                "ERROR: " + ex.getMessage()
        );
    }
}
