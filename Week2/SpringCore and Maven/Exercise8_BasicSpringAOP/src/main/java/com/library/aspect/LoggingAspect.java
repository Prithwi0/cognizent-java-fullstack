/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.aspectj.lang.JoinPoint
 *  org.aspectj.lang.ProceedingJoinPoint
 *  org.aspectj.lang.annotation.After
 *  org.aspectj.lang.annotation.AfterReturning
 *  org.aspectj.lang.annotation.AfterThrowing
 *  org.aspectj.lang.annotation.Around
 *  org.aspectj.lang.annotation.Aspect
 *  org.aspectj.lang.annotation.Before
 *  org.aspectj.lang.annotation.Pointcut
 */
package com.library.aspect;

import java.util.Arrays;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class LoggingAspect {
    @Pointcut(value="execution(* com.library.service.*.*(..))")
    public void serviceMethods() {
    }

    @Pointcut(value="execution(* com.library.repository.*.*(..))")
    public void repositoryMethods() {
    }

    @Before(value="serviceMethods()")
    public void logBeforeServiceMethod(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        System.out.println("\n[AOP @Before] >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println("[AOP @Before] Class  : " + className);
        System.out.println("[AOP @Before] Method : " + methodName + "()");
        if (args.length > 0) {
            System.out.println("[AOP @Before] Args   : " + Arrays.toString(args));
        } else {
            System.out.println("[AOP @Before] Args   : none");
        }
        System.out.println("[AOP @Before] Proceeding to execute method...");
    }

    @After(value="serviceMethods()")
    public void logAfterServiceMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("[AOP @After]  Method '" + methodName + "()' finished execution (success or exception).");
        System.out.println("[AOP @After]  <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<\n");
    }

    @AfterReturning(pointcut="repositoryMethods()", returning="result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("  [AOP @AfterReturning] Method '" + methodName + "()' returned successfully.");
        System.out.println("  [AOP @AfterReturning] Return value: " + (result != null ? result.toString() : "void/null"));
    }

    @AfterThrowing(pointcut="execution(* com.library.*.*.*(..))", throwing="exception")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable exception) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("[AOP @AfterThrowing] Method '" + methodName + "()' threw exception: " + exception.getMessage());
    }

    @Around(value="repositoryMethods()")
    public Object logAroundRepositoryMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        System.out.println("  [AOP @Around] Entering: " + className + "." + methodName + "()");
        long startTime = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;
        System.out.println("  [AOP @Around] Exiting : " + className + "." + methodName + "() | Execution time: " + executionTime + " ms");
        return result;
    }
}
