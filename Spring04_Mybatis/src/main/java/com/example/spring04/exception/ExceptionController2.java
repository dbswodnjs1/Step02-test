package com.example.spring04.exception;

import org.springframework.dao.DataAccessException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

// 예외 처리를 할 컨트롤러에는 @ControllerAdvice 어노테이션을 붙여준다.
@ControllerAdvice
public class ExceptionController2 {
	
	
	@ExceptionHandler(DataAccessException.class)
	public String dataAccess(DataAccessException dae, Model model) {
		model.addAttribute("title","DB 관련 작업중에 예외가 발생 했습니다");
		model.addAttribute("message",dae.getMessage());
		model.addAttribute("status", 500);
		
		//    /WEB-INF/views/error/data-access.jsp 페이지에서 예외 정보를 응답한다.
		return "error/data-access2";
	}
	
	@ExceptionHandler(BookException.class)
	public String bookException (BookException me, Model model) {
		model.addAttribute("title", "Book 관련 작업중에 에러가 발생 했습니다.");
		model.addAttribute("message", me.getMessage());
		model.addAttribute("reason", me.reason.name());
		return "error/book-exception";
		
	}	
	
	
	
}
