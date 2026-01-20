package com.yedam.app.aop.mapper;

import org.apache.ibatis.annotations.Insert;

public interface AaaMapper {
	@Insert("Insert INTO aaa VALUES (#{value})")
	public int aaaInsert(String value);
}
