package com.example.spring08.controller;

import java.util.List;

import org.apache.ibatis.annotations.Update;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.spring08.dto.MemberDto;
import com.example.spring08.repository.MemberDao;
import com.example.spring08.service.MemberService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MemberController {
	
	// 필요한  의존 객체를 주입 받는다
	private final MemberService service;
	
	@PostMapping("/member/update")
	public String update(MemberDto dto){
		//수정할 회원의 정보가 MemberDto 객체에 담겨서 전달 된다.
		service.updateMember(dto);
		return "member/update";
		
	}
	
	@GetMapping("/member/edit")
	public String edit(int num, Model model) {
		//수정할 회원의 정보를 얻어와서
		MemberDto dto=service.getMember(num);
		//Model 객체에 담고
		model.addAttribute("dto",dto);
		//view page 로 forward 이동해서 응답
		return "member/edit";
	}
	
	
	@GetMapping("member/delete")
	public String delete(int num) {
		/*
		 * 매개변수 int num 을 선언하면 요청 파라미터 중에서 num 이라는 파라미터 명으로 전달 되는
		 * 문자열을 자동추출해서  Integer.parseInt() 를 수행새서 실제 int 값으로 바군다음
		 * 해당 값을 매개변수에 전달해 준다.
		 * int 값으로 바꿀수 없는 문자열이 넘어 오면 에러가 발생한다
		 * 
		 */
		
	
		service.deleteMember(num);
		return "/member/delete";
	}
	
	@GetMapping("/member/new-form")
    public String newForm() {
		//현재 여기서 수행할 로직은 없고 view page 의 위치만 리턴해준다.
        return "member/new-form";  // 폼 보여주기
    }
	
	  @PostMapping("/member/save")
	    public String save(MemberDto dto) {
		  /*
		   * 매개변수에 MemberDto 를 선언하면 폼 전송되는 파라미터가 자동 추출되어서
		   * MemberDto 객체에 담긴 재료 전달도니다.
		   * 단 MemberDto 클래스의 필드명과 폰 전송되는 파라미터 명이 간아야 한다.
		   * private String name <=> <input type="text" name="name"/>
		   * private String addr <=> <input type="text" name="addr"/>
		   * 
		   */
		  	service.addMember(dto); // DB에 회원 추가
	          
	        //회원 목록보기로 "/memeber/list" 요청을 다시 하라는 redirect 응답하기
	        //redirect: 리다이렉트 경로 처럼 redirect: 으로 시작하는 문자열을 리턴 하면 된다.
	        return "redirect:/member/list"; // 등록 후 목록 페이지로 이동
	    }
	
	
	
	@GetMapping("/member/list")
	public String list(Model model) {
		//회원 목록
		List<MemberDto> list = service.getAll();
				
		//응답에 필요한 객체를 Model 객체에 담는다.
		model.addAttribute("list",list);
		
		
		// "/WEB-INF/views/member/list.jsp" 에서 응답하기
		return "member/list";
	}
	
	
	 

	  
}
