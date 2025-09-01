package com.example.spring04.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.spring04.dto.BookDto;
import com.example.spring04.service.Bookservice;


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
	public String edit(int num, Model model) {
		//수정할 회원의 정보를 얻어와서
		BookDto dto=service.getbook(num);
		model.addAttribute("dto",dto);
		//view page 로 forward 이동해서 응답
		return "book/edit";
	}
	
	@GetMapping("/book/delete")
	public String delete(int num) {
		service.deletebook(num);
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
