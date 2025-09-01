package com.example.spring04.repository;

import java.util.List;

import com.example.spring04.dto.BookDto;


public interface BookDao {
	public List<BookDto> sellectAll();
	public void insert(BookDto dto);
	// update, deleteByNum 는 수정 ,삭제된 row 의 갯수를 리턴하는 모양으로 Dao 메소드를 정의한다
	public int update(BookDto dto);
	public int deleteByNum(int num);
	public BookDto getByNum(int num);
	
}
