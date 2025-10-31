package com.kh.start.auth.model.service;

import java.util.Collections;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.kh.start.auth.model.vo.CustomUserDetails;
import com.kh.start.member.model.dao.MemberMapper;
import com.kh.start.member.model.dto.MemberDTO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
	
	// Authentication Manager 이가 실제적으로 사용자의 정보를 조회할 때 메소드를 호출하는 클래스이다.
	
	private final MemberMapper mapper;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		MemberDTO user = mapper.loadUser(username);
		
		// log.info("받은 내용 : {}", user);
		
		if(user == null) {
			throw new UsernameNotFoundException("");
		}
		
		return CustomUserDetails.builder().username(user.getMemberId())
										  .password(user.getMemberPwd())
										  .memberName(user.getMemberName())
										  .authorities(Collections.singletonList(new SimpleGrantedAuthority(user.getRole())))
										  .build();
		
	}
}
