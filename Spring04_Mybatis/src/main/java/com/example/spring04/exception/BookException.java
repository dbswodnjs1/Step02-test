package com.example.spring04.exception;

/*
 * 	1. RuntimeException 클래스를 상속받은 나만의 예외 클래스
 * 
 * 	2.Member 카테고리 관련 작ㅇ버을 하다가 발생하는 에러를 처리할 예정이다.
 * 
 */

public class BookException  extends RuntimeException{

	//열거형 클래스
	public enum Reason{
		NOT_FOUND, UDATE_FAILED, DELETE_FAILED
	}
	
	//final 필드
	public final Reason reason;
	
	//생성자
	public BookException(Reason reason, String message) {
		//부모 생성자에 예외 메세지를 전달한다.
		super(message);
		//필드에 예외의 원인을 저장한다
		this.reason=reason;
	}
	
	//예외 객체를 편리하게 만들어서 리턴해주는 편의 메소드
	public static BookException notFound(int num) {
		return new BookException(Reason.NOT_FOUND, "도서 번호"+num+" 책이 없습니다");
	}
	
	public static BookException updateFailed(int num) {
		return new BookException(Reason.UDATE_FAILED, "도서 번호"+num+" 책이 없습니다");
	}
	
	public static BookException deleteFailed(int num) {
		return new BookException(Reason.DELETE_FAILED, "도서 번호"+num+" 책이 없습니다");
	}
	
}
