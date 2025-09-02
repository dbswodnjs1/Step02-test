package com.example.spring09.entity;

import com.example.spring09.dto.BookDto;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// entity 클래스 에서는 @Data 어노테이션 하면은 나중에 문제 발생
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
@Entity(name = "BOOK_INFO")
public class Book {
	
	// num 이라는 필드에 대해서 2 개의 어노테이션
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	private String name;
	private String author;
	
	//dto를 Entity 로 변경 하는 메소드
	public static Book toEntity(BookDto dto) {
		
		/*
		 *  Member entity 의 num 이라는 필드에 값이 null 이어야지
		 *  
		 *  .save() 할 때 새로운 row 가 추가된다.
		 *  
		 *  따라서 dto 에 num 이 만일 0 이면 0을 넣는것이 아니고 null 을 넣어 주어야 .save() 가 우리가
		 *  의도하는 바 대로 동작 한다.
		 * 
		 */
		
		return Book.builder()
				.id(dto.getId() == 0 ? null : dto.getId())
				.name(dto.getName())
				.author(dto.getAuthor())
				.build();
		
	}
}
