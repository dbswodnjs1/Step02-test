package com.example.spring08.aop;

import org.springframework.stereotype.Component;

import com.example.spring08.dto.MemberDto;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class Messenger {
	public void sendGreeting(String msg) {
		
		log.debug("오늘의 인사" + msg);
	}
	
	public void sendMember(MemberDto dto) {
		if(dto != null) {
			log.debug(dto.toString());
		}
		System.out.println(dto);
		
	}
	
	public String getMessenge() {
		log.debug("getMessenge() 메소드가 수행 됩니다");
		return "열실히 공부 하자";
	}
}
