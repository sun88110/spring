package com.yedam.app.mybatis.mapper;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import com.yedam.app.mybatis.common.MybatisSqlSessionFactory;
import com.yedam.app.mybatis.service.EmpVO;

public class EmpMapperImpl implements EmpMapper {
	private SqlSessionFactory factory = MybatisSqlSessionFactory.getSqlSessionFactory();

	@Override
	public List<EmpVO> selectAll() {
		// try-with-resources : 자동으로 자원을 닫아줌
		try (SqlSession session = factory.openSession()) { // factory.openSession(false)를 넣는다면 반환하지않음
			List<EmpVO> list = session.selectList("com.yedam.app.mybatis.mapper.EmpMapper.selectAll"); //여기에는 네임 스페이스를 넣어줘야됨 emp-map.xml에 있는
			return list;
		}
	}

	@Override
	public EmpVO selectInfo(EmpVO emp) {
		try (SqlSession session = factory.openSession()){
			EmpVO find = session.selectOne("com.yedam.app.mybatis.mapper.EmpMapper.selectInfo", emp);
			return find;
		}
	}

	@Override
	public int insertInfo(EmpVO emp) {
		try (SqlSession session = factory.openSession(true)){
			int result = session.insert("com.yedam.app.mybatis.mapper.EmpMapper.insertInfo", emp);
			return result;
		}
	}

	@Override
	public int updateInfo(EmpVO emp) {
		try (SqlSession session = factory.openSession(true)){
			int result = session.update("com.yedam.app.mybatis.mapper.EmpMapper.updateInfo", emp);
			return result;
		}
	}

	@Override
	public int deleteInfo(int empId) {
		try (SqlSession session = factory.openSession(true)){
			int result = session.delete("com.yedam.app.mybatis.mapper.EmpMapper.deleteInfo", empId);
			return result;
		}
	}

}
