package com.min.edu.board;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/board")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    @PostMapping("/write")
    public Board write(@RequestBody Board board) {
        return boardService.write(board);
    }

    @GetMapping("/list")
    public List<Board> list() {
        return boardService.findAll();
    }
    
    @GetMapping("/{id}")
    public Board detail(@PathVariable Long id) {
        return boardService.findById(id);
    }
    
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {

        boardService.delete(id);

        return "게시글 삭제 완료";
        
    }
    
    @PutMapping("/{id}")
    public Board update(@PathVariable Long id, @RequestBody Board updateBoard) {
        return boardService.update(id, updateBoard);
    }
    
    
}