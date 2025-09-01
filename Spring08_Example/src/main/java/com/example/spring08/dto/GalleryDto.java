package com.example.spring08.dto;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class GalleryDto {
	private int num;
	private String title;
	private String writer;
	private String  content;
	private String createdAt;
	//하나의 갤러리 글에 업로드한 사진이 여러개 일수 있다
	//사진 하나당 GallertyImageDto 객체 하나
	//사진이 여러개 이니까 List<GalleryImageDto> type 의 필드가 필요하다
	private List<GalleryImageDto> imageList;
	
	//프로필 이미지를 출력하기 위한 필드
	private String profileImage;
}
