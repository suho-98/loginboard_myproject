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
    
 // 게시글 상세 조회
    public Board findById(Long id) {
        return boardRepository.findById(id)
                .orElse(null);
    }
    
 // 게시글 삭제
    public void delete(Long id) {
        boardRepository.deleteById(id);
    }
    
    public Board update(Long id, Board updateBoard) {
        Board board = boardRepository.findById(id).orElse(null);

        if (board != null) {
            board.setTitle(updateBoard.getTitle());
            board.setContent(updateBoard.getContent());
            return boardRepository.save(board);
        }

        return null;
    }
}