package com.example.spring09.dto;




import com.example.spring09.entity.Book;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class BookDto {
	private long id;
	private String name;
	private String author;
	
	// Entity 를 매개변수로 전달 하면 dto 를 리턴하는 static 메소드 만들어 두기
	public static BookDto toDto(Book entity) {
		return BookDto.builder()
				.id(entity.getId())
				.name(entity.getName())
				.author(entity.getAuthor())
				.build();
		
	}
}
