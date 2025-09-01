package com.example.spring04.repository;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.spring04.dto.BookDto;
import com.example.spring04.exception.BookException;
import com.example.spring04.exception.MemberException;
import com.example.spring04.service.Bookservice;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements Bookservice{

	private final BookDao dao;
	
	@Override
	public List<BookDto> getAll() {
		
		return dao.sellectAll();
	}

	@Override
	public BookDto getbook(int num) {
		BookDto dto=dao.getByNum(num);
		if(dto==null) {
			
			throw BookException.notFound(num);
			
		}
		return dto;
	}

	@Override
	public void addbook(BookDto dto) {
		dao.insert(dto);
	}

	@Override
	public void updatebook(BookDto dto) {
		int rowCount = dao.update(dto);
		
		if(rowCount == 0) {
			throw BookException.updateFailed(dto.getNum());
			
		}
	}

	@Override
	public void deletebook(int num) {
		int rowCount = dao.deleteByNum(num);
		
		if(rowCount == 0 ) {
			throw BookException.deleteFailed(num);
		}
	}

}
