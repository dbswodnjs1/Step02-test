package com.example.spring09.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.spring09.dto.BookDto;
import com.example.spring09.entity.Book;
import com.example.spring09.entity.Member;
import com.example.spring09.repository.BookRepository;
import com.example.spring09.service.Bookservice;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements Bookservice{

	private final BookRepository bookRepo;

	@Transactional(readOnly=true)
	@Override
	public List<BookDto> getAll() {
		List<BookDto> dtoList=bookRepo.findAllNativeQuery()
				 .stream().map(BookDto::toDto).toList();
		
		return dtoList;
	}

	@Transactional(readOnly = true)
	@Override
	public BookDto getbook(long id) {
		Book entity = bookRepo.findById(id)
				.orElseThrow(()-> new IllegalArgumentException("책 존재하지 않습니다 id="+id));
		
		
		return BookDto.toDto(entity);
	}

	@Transactional
	@Override
	public void addbook(BookDto dto) {
		bookRepo.save(Book.toEntity(dto));
		
	}

	@Transactional
	@Override
	public void updatebook(BookDto dto) {
		Book entity=bookRepo.findById(dto.getId())
				.orElseThrow(()->new IllegalArgumentException("수정할 회원이 존재하지 않아요!"));
		//존재할 경우 entity 객체를 수정하면 DB 에 자동 반영 한다
		entity.setName(dto.getName()); // 객체를 수정하는 것 만으로 DB 가 수정 되는것을 확인 한다.
		entity.setAuthor(dto.getAuthor());
		
	}

	@Transactional
	@Override
	public void deletebook(Long id) {
		if(!bookRepo.existsById(id)) {
			throw new IllegalArgumentException("삭제 할 회원이 조재 하지 않습니다 id"+id);
		}
		
		//번호를 이용해서 삭제 (실패시 예외가 발생하지는 않는다)
		bookRepo.deleteById(id); 
		
	}

	
	

}
