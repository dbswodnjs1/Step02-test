package com.example.spring09.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
//entity 클래스 에서는 @Data 어노테이션 하면은 나중에 문제 발생
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Entity // 테이블명을 지정하지 않으면 클래스명과 동일하게 테이블이 만들어진다
public class Client {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	//고객 번호
	private Long num;
	
	//고객의 이름
	@Column(nullable = false, length = 20) //null 허용하지 않음, 최대길이 20글자
	private String userName;
	
	//등록일
	@CreationTimestamp //최초 저장되는 시점의 시가이 자동으로 들어 가도록
	private LocalDateTime createdAt;
	
	//수정일
	@UpdateTimestamp  // 최초 저장 , 수정되는 시점의 시간이 자동으로 들어가도록
	private LocalDateTime updatedAt;
	
	//생일
	@Column(nullable = true) // 처음에는 비워두었다가 나중에 입력 가능하도록
	private LocalDate birthday; //생일은 시간을 입력하지 않으므로 LocalDate type 으로

}
