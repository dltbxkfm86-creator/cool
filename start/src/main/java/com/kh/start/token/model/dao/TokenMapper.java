package com.kh.start.token.model.dao;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import com.kh.start.token.model.vo.RefreshToken;

@Mapper
public interface TokenMapper {
	
	@Insert("INSERT INTO BOOT_TOKEN VALUE(#{token}, #{memberId}, #{expiration})")
	int saveToken(RefreshToken token);

}
