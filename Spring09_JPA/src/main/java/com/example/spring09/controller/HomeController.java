package com.example.spring09.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller //이 어노테이션이 있어서 HomeController 객체는  자동 생성 되고 bean 으로 관리 한다

public class HomeController {
	
	//@Controller 어노테이션 으로 bean 이 되는 객체 는 클라이언트의 요청을처리 할 수 있다
	@GetMapping("/")
	public String home(Model model) {//컨트롤러 메소드의 매개 변수에 Model을 선언하면 객체가 자동으로 전달 된다
		//응답에 필요한 데이터는 Model 객체에 담는다
		//Model 객체에 담ㅇ면 자동으로 HttpSevletRequest 객체에 담긴다.
		List<String> notice = List.of("공지 사항압니다!", "어쩌구...", "저쩌구...");
		//"notice" 라는 키값으로 List<String> type 을 담는다.
		model.addAttribute("notice", notice);
		/*
		 *  여기서 "home" 이라는 문자열을 리턴하면
		 *  접수두어로 "/WEB-INF/views/" 가 놓고
		 *  접미어로 "/.jsp"가 붙어서
		 *  "/WEB-INF/views/home.jsp" 라는 view page가 구성이 된다.
		 *  따라서 jsp 페이지를 응답이 위임되어서 응답하게 되는 것이다.
		 *  home.jsp 페이제에서는 request 영역에 "notice " 라는 키값으로 담긴 데이터를
		 *  EL 표현식을 이용해서 추출 할 수 있다 => ${requestScope .notice} 또는 ${ notice} 
		 */
		return "home";
	}

}
