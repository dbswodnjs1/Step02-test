package com.example.spring09.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.spring09.dto.BookDto;
import com.example.spring09.service.Bookservice;


import lombok.RequiredArgsConstructor;


@Controller
@RequiredArgsConstructor
public class BookController {
	
	private final Bookservice service;
	
	
	
	
	

	@PostMapping("/book/update")
	public String update(BookDto dto){
		//수정할 회원의 정보가 MemberDto 객체에 담겨서 전달 된다.
		service.updatebook(dto);
		return "book/update";
		
	}
	
	@GetMapping("/book/edit")
	public String edit(Long id, Model model) {
		//수정할 회원의 정보를 얻어와서
		BookDto dto=service.getbook(id);
		model.addAttribute("dto",dto);
		//view page 로 forward 이동해서 응답
		return "book/edit";
	}
	
	@GetMapping("/book/delete")
	public String delete(Long id) {
		
		 // id가 null인지 먼저 확인
	    if (id == null) {
	        // null인 경우, 다른 페이지로 리다이렉트하여 오류 방지
	        return "redirect:/book/list"; 
	    }
		
		service.deletebook(id);
		return "/book/delete";
	}
	
	
	@GetMapping("/book/new-form")
	public String newForm() {
		return "book/new-form";
	}
	
	@PostMapping("/book/save")
	public String save(BookDto dto) {
		
		service.addbook(dto);
		
		return "redirect:/book/list";
	}
	
	@GetMapping("/book/list")
	public String list(Model model) {
		List<BookDto> list = service.getAll();
		
		model.addAttribute("list",list);
		
		return "book/list";
	}
	
	
}
