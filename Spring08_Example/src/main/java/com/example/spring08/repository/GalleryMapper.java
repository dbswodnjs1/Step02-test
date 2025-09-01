package com.example.spring08.repository;

import java.util.List;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.SelectKey;

import com.example.spring08.dto.GalleryDto;
import com.example.spring08.dto.GalleryImageDto;



@Mapper
public interface GalleryMapper {
	/*
	 *  parameterType 은 int
	 *  SELECT 된 ROW 가 여러개니가 return type 이 List 이고
	 *  List 의 generic type 이 GalleryImageDto 이니까 resultType 은 GalleryImageDto 가 된다
	 * 
	 */
	//이미지 목록
    @Select("""
            SELECT num, saveFileName,
                   TO_CHAR(createdAt, 'YYYY-MM-DD HH24:MI:SS') AS createdAt
            FROM gallery_image
            WHERE galleryNum = #{num}
            ORDER BY num ASC
        """)
    	public List<GalleryImageDto> getImageList(int num);
    
	/*
	 * 메소드의 리턴 type 이 GalleryDto 이기때문에
	 * SELECT 된 ROW 1개의 정보가 자동으로 GalleryDto 객체에 담겨서 리턴된다
	 * 단) SELECT 문의 칼람명과 GalleryDto 의 필드명이 일치히야 자동으로 담기다.
	 * 메소드의 매개변수의 type 이 해당 SELECT 문의 parameterType 으로 설정 된다.
	 */
	// 상세보기
		@Select("""
				SELECT g.num, g.title, g.writer, g.content,
				TO_CHAR(g.createdAt, 'YYYY-MM-DD HH24:MI:SS') AS createdAt, profileImage
				FROM gallery g
				JOIN users u ON g.writer = u.userName
				WHERE g.num = #{num}
			""")
		public GalleryDto getData(int num);
		
	/*
	 * 메소드의 리턴 type 의 SELECT 문의 resultType 으로 설정되기 때문에
	 * SELECT 굉 ROW 의 num 이 리턴된다.
	 */
	
	 //저장할 글번호를 리턴해주는 메소드
    @Select("""
    		
    			SELECT board_seq.NEXTVAL AS num 
    			FROM dual
    			
    			""")
    	public int getSequence();
	
	// 이미지 저장
			@Insert("""
					INSERT INTO gallery_image (num, galleryNum, saveFileName) 
					VALUES(gallery_image_seq.NEXTVAL, #{galleryNum}, #{saveFileName})
					
					""")
			 
			public void insertImage(GalleryImageDto dto);
	
	// 게시글 저장
		@Insert("""
				
				INSERT INTO gallery (num, title, writer, content) 
				VALUES(#{num}, #{title}, #{writer}, #{content})
				
				""")
		
		public void insert(GalleryDto dto);
	
		
		
		
	//게시글 목록
	@Select("""
				SELECT num, title, writer, TO_CHAR(createdAt, 'YYYY-MM-DD HH24:MI:SS') AS createdAt 
				FROM gallery 
				ORDER BY num DESC
			""")
	public List<GalleryDto> getList();
	
	
	
	 // 이미지 목록도 포함하여 gallery 목록 반환
	//mapper xml 에 작성한 내용을 사용해야 하기 때문에 어노테이션 없이 메소드를 만든다 
	public List<GalleryDto> getListWithImages(); // <select id="getListWithImages">
    
    
	
	
	
	
	
    
 
}
    
	

