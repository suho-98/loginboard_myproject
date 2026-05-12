package com.min.edu.board;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardService {

    private final BoardRepository boardRepository;

    // 게시글 작성
    public Board write(Board board) {
        return boardRepository.save(board);
    }

    // 게시글 전체 조회
    public List<Board> findAll() {
        return boardRepository.findAll();
    }
}