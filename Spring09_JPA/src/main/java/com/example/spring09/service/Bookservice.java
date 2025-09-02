package com.example.spring09.service;

import java.util.List;

import com.example.spring09.dto.BookDto;


public interface Bookservice {
	public List<BookDto> getAll();
	public BookDto getbook(long id);
	public void addbook(BookDto dto);
	public void updatebook(BookDto dto);
	public void deletebook(Long id);
}
