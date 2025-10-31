package com.kh.start.auth.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.start.auth.model.service.AuthService;
import com.kh.start.member.model.dto.MemberDTO;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
public class AuthController {
	
	private final AuthService authService;	
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@Valid @RequestBody MemberDTO member) {
		
		Map<String, String> loginResponse = authService.login(member);
		return ResponseEntity.ok(loginResponse);
	}
	
	// 로그인 방식 : 웹어플리케이션은 대부분 인증과정이 포함되어 있다.
	// - 세션 기반 로그인방식
	// - 토근 기반 로그인방식 (토큰 = 문자) JSON WEB TOKEN (JWT)
	// - 토큰을 서버가 아니라 고객이 가진다. 
	
	/*
	 * JWT 프로세스 
	 * 
	 * 01. 사용자 인증 (LOGIN)
	 * ID, PW 사용해서 로그인 -> 성공시 JWT 생성 -> 응답데이터에 JWT 보내준다.
	 * 
	 * 02. 클라이언트 (브라우저)
	 * 응답받은 JWT 토큰을 저장소에 보관한다. 
	 * 
	 * 03. 클라이언트 입장 (토큰 발급 이후)
	 * 요청에 JWT 헤더에 포함시켜서 서버에 전송한다.
	 * 
	 * 04. 서버 입장 (토큰 검증)
	 * 클라이언트가 보내준 JWT 서명을 검증하고 토근의 유효성검사를 한다. 
	 * 유효성감사를 통과하면 클래임을 확인해서 권한체크를 하고 요청을 처리한다. 
	 */
}
