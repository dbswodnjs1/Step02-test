package com.example.spring04.service;

import java.util.List;

import com.example.spring04.dto.BookDto;



public interface Bookservice {
	public List<BookDto> getAll();
	public BookDto getbook(int num);
	public void addbook(BookDto dto);
	public void updatebook(BookDto dto);
	public void deletebook(int num);
}
