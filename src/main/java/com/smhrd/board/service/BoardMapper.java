package com.smhrd.board.service;

import com.smhrd.board.dto.Board;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BoardMapper {

    public int write(Board board);

    public List<Board> list();

    public Board view(int uid);

    public int update(Board board);

    public  List<Board> search(String text);
}
