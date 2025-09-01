package com.example.spring08.aop;

import java.util.Date;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
//AspectJ Expression => 쉽게 말하면, “내가 감시하고 싶은 메서드/클래스의 패턴을 정하는 규칙”
/*
 *  횡단 관심사를 따로 클래스를 만들어서 작성한다 
 */
@Aspect // 관심사는 @Aspect 어노테이션을 이용해서 만든다
@Component
public class TimeAspect {
	@Before("execution(void writeLetter*())")  
	public void start() {
		Date start = new Date();
		long startTime = start.getTime();
		System.out.println("시작 시간:" + startTime);
	}
	@After("execution(void writeLetter*())")
	public void end() {
		Date start = new Date();
		long startTime = start.getTime();
		System.out.println("종료 시간:" + startTime);
	}
}
