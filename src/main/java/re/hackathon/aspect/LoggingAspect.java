package re.hackathon.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    @Before("execution(* re.hackathon.service.MovieService.create(..)) || " +
            "execution(* re.hackathon.service.MovieService.update(..)) || " +
            "execution(* re.hackathon.service.MovieService.partialUpdate(..))")
    public void logMethod(JoinPoint joinPoint) {
        System.out.println("Method called: " + joinPoint.getSignature().getName());
    }
}
