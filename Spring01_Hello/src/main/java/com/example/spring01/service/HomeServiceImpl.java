package com.example.spring01.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/*
 * 	스프링 프레임 워크가 HomeServiceImpl 클래스가 존재하는 패키지(com.example.spring01.service) 를
 *  componenet scan 을 하게 되면 적절한 이노테이션(@Component)이 붙어 있는 
 *  이 클래스로 객체를 생성해서 해당 객체의 참조값을 spring bean container 에서 관리 하게 된다.
 * 
 * 
 *  -어디를 scan 하게 되나?
 *  		@SpringBootApplication , @Component 를
 *  		해당 클래스를 찾아 **스프링 빈(Spring Bean)**으로 등록	
 *      Spring Bean Container(ApplicationContext)에서 싱글톤 객체로 관리
 */



@Component                 // Spring Bean Container 에서 관리 된다.
public class HomeServiceImpl implements HomeService{
	
	//의존 객체 주입 받기
	@Autowired Drill d;
	
	
	//생성자
	public HomeServiceImpl() {
		System.out.println("HomeServiceImpl 객체가 생성됨");
	}
	
	public void clean(String name) {
		System.out.println(name+"의 집을 청소해요");
	}
	public void wash(String name) {
		System.out.println(name+"의 빨래를 해요");
	}

	@Override
	public void hole(String name) {
		System.out.println(name+"에 구멍을 뚫어요!");
		//주입 받은 의존객체를 이용해서 원하는 동작 하기
		d.hole();
		
	}
	
	
}
