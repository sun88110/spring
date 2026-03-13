package com.yedam.app.board.mapper;

import java.util.List;

import com.yedam.app.board.service.BoardVO;

public interface BoardMapper {
	// 전체조회
	public List<BoardVO> selectAll();
	// 단건조회
	public BoardVO selectInfo(BoardVO boardVO);
	// 등록 return int 고정 수정,삭제도 마찬가지
	public int insertInfo(BoardVO boardVO);
}
