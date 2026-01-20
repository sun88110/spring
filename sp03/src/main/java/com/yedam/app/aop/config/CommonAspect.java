package com.yedam.app.aop.config;
import com.yedam.app.upload.web.UploadController;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import com.yedam.app.common.web.CommonControllerAdvice;
import com.yedam.app.emp.service.EmpVO;

@Aspect // AOP설정
//@Component
public class CommonAspect {

    private final UploadController uploadController;

    private final CommonControllerAdvice commonControllerAdvice;

    CommonAspect(CommonControllerAdvice commonControllerAdvice, UploadController uploadController) {
        this.commonControllerAdvice = commonControllerAdvice;
        this.uploadController = uploadController;
    }
	// 포인트 컷 : 조인포인트 중에 Advice(횡단관심)이 적용될 메소드 필터
	@Pointcut("execution(* com.yedam..*Impl.*(..))") // 패키지명.클래스 명은 Impl로 끝나는거. 매개변수는 있어도되고 없어도되고
	public void allpointcut() {
	}

	// Weaving : 포인트 컷 + 타이밍 + Advice(횡단관심)
	@Before("allpointcut()")
	public void beforeLog(JoinPoint jp) { //JoinPoint는 메소드를 가져옴
		String methodName = jp.getSignature().getName();
		EmpVO empVO = (EmpVO) jp.getArgs()[0];
		System.out.println("[사전처리] beforeLog" + methodName);
		System.out.println("[사전처리] beforeLog" + empVO.toString());
	}
	
	@Around("allpointcut()")
	public Object exeuteTime(ProceedingJoinPoint joinPoint) {
		String signaterStr = joinPoint.getSignature().toString();
		System.out.println("=== 시작 : " + signaterStr);
		//공통기능
		System.out.println("=== 핵심 기능 전 실행 : "
										+ System.currentTimeMillis());
		try {
			Object obj = joinPoint.proceed();
			return obj;
		} catch (Throwable e) {
			return e;
		}finally {
			//공통기능
			System.out.println("=== 핵심 기능 후 실행 : " 
											+ System.currentTimeMillis());
			
			System.out.println("=== 끝 : " + signaterStr);
		}
	}
}
