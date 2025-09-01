package com.example.spring05;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TestController {
	
	
	@GetMapping("/javascript")
	public String javascript(Model model) {
		//로그인여부
		model.addAttribute("isLogin", false);
		//나이
		model.addAttribute("age", 15);
		//이름
		model.addAttribute("name", "김구라");
		
		//회원 한명의 정보 
		MemberDto dto=MemberDto.builder()
				.num(1)
				.name("김구라")
				.addr("노량진")
				.build();
		// 해당 데이터를 Model 객체에 담고 
		model.addAttribute("dto", dto);
		
		//DB 에서 select 한 결과라고 가정하자 
		MemberDto dto1=MemberDto.builder().num(1).name("김구라").addr("노량진").build();
		MemberDto dto2=MemberDto.builder().num(2).name("해골").addr("행신동").build();
		MemberDto dto3=MemberDto.builder().num(3).name("원숭이").addr("상도동").build();
		
		// read only List 
		List<MemberDto> list=List.of(dto1, dto2, dto3);
		
		//Model 객체에 "list" 라는 키값으로 담기
		model.addAttribute("list", list);
		
		return "javascript";
	}
	
	@GetMapping("/unescape")
	public String unescape(Model model) {
		
		
		//html 형식의 문자열을  template 페이지에 전달 할 일도 있다
		String conetent="""
				<ul>
					<li>one</li>
					<li>two</li>
					<li>three</li>
				</ul>
				""";
		model.addAttribute("content", conetent);
		
		return "unescape";
	}
	
	
	
	@GetMapping("/print-num")
	public String printNum(Model model) {
		
		//테스트를 위한 데이터
		model.addAttribute("start", 6);
		model.addAttribute("end", 10);
		
		return "print-num";
	}
	
	
	@GetMapping("/include-test")
	public String includeTest(Model model) {
		//테스트를 위한 데이터 전달
		model.addAttribute("title", "오늘의 운세");
		model.addAttribute("content", "동쪽으로 가면 귀인을 만나요");
		
		return "include-test";
	}
	
	
	
	/*
	 * 컨트롤러의 메소드에 UserDto 를 선언하면 폼 전송되는 파라미터가 자동으로 추출되어서
	 * UserDto 의 필드에 담긴체로 전달 된다.
	 * 
	 * @ModelAttribute 어노테이션  이용하면 view page 에서 해당 객체에 담긴 값을 활용 할 수 있다. / 모델에 추가됨
	 */
	
	@PostMapping("/save")
	public String save(@ModelAttribute("dto") UserDto dto) {
		// "dto" 라는 키값으로 UserDto 객체게 Model 객체에 자동으로 담긴다.
		return "save";
		
	}
	
	@GetMapping("/form")
	public String form() {
		
		return "form";
		
	}
	
	
	
	@GetMapping("/if")
	public String ifTest(Model model) {
		
		//view page 에서 if 문을 테스트 할 값을 model 객체에 담기
		model.addAttribute("scope", 75);
		model.addAttribute("age", 25);
		model.addAttribute("role", "staff");

		return "if";
	}
	
	
	@GetMapping("/member/list")
	public String memberList(Model model) {
		// 불러올 회원 정보 가정
		MemberDto dto1 = MemberDto.builder().num(1).name("김구라").addr("노량진").build();
		MemberDto dto2 = MemberDto.builder().num(2).name("해골").addr("강남").build();
		MemberDto dto3 = MemberDto.builder().num(3).name("아무개").addr("역삼").build();
		
		List<MemberDto> list = List.of(dto1,dto2,dto3);
		
		model.addAttribute("list", list);
		return "member/list";
	}
	
	
	@GetMapping("/member/detail")
	public String memberDetail(Model model) {
		
		//DB에서  불러온 회원 한명의 정보라고 가정하자
		MemberDto dto = MemberDto.builder().num(1).name("김구라").addr("노량진").build();
		//응답에 필요한 정보를 Model 객체에 담는다
		model.addAttribute("dto", dto);
		
		// /templates/member/detail.html Thymeleaf 페이지로 응답하기
		return "member/detail";
	}

}
