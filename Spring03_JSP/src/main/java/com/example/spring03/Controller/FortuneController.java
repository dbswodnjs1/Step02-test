package com.example.spring03.Controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class FortuneController {
	
	@GetMapping("/fortune2") //href="${pageContext.request.contextPath }/fortune2" 경로 확인
	public String fortune2(Model model) {
		/*
		 *  HttpServletRequest 는 HTTP 의 모든 기능을 다루는 객체
		 *  
		 *  Model 은 view page 로 넘길 데이터만 담는 객체 (더 관리하게 사용 할 수 있다.)
		 *  
		 *  Model 객체도 컨트롤러 메소드의 매개변수에 선언만하면 자동으로 spring 이 전달해 준다
		 *  
		 */
		
		String fortuneToday = "동쪽으로 가면 장대비를 만나요!";
		//Model 객체에 담으면 자독으로 HttpServletRequest 객체에 담긴다.
		model.addAttribute("fortuneToday",fortuneToday);
		
		return "fortune"; //최상위 폴더
	}
	
	
	@GetMapping("/fortune")
	public String fortune(HttpServletRequest request) {
		
		//DB 에서 얻어온 오늘의 운세라고 가정하자
		String fortuneToday = "서쪽으로 가면 장대비를 만나요!";
		
		request.setAttribute("fortuneToday", fortuneToday);
		
		
		// /WEB-INF/views/fortune.jsp 페이지로 응답을 위임한다는 의미
		return "fortune";
		
	}

}
