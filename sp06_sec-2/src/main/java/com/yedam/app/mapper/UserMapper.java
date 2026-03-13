package com.yedam.app.mapper;

import java.util.List;

import com.yedam.app.service.RoleDTO;
import com.yedam.app.service.UserDTO;

public interface UserMapper {
	UserDTO getUser(String loginId);
	List<RoleDTO> getRole(Long id);
}
