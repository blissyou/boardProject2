package org.elitclass.board.controller;

import lombok.RequiredArgsConstructor;
import org.elitclass.board.DTO.BoardDTO;
import org.elitclass.board.entity.BoardEntity;
import org.elitclass.board.service.BoardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/board")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;


    // Read
    @GetMapping("/helloWorld")
    public String helloWorld() {
        return "helloWorld 심우현 바보";
    }

    @GetMapping("/all")
    public List<BoardEntity> getALlBoard(){
        return boardService.getBoardAll();
    }

    // http://localhost:8080/board/get/2
    @GetMapping("/get/{id}")
    public BoardEntity getBoardById(@PathVariable Long id){

        return boardService.getBoardById(id);

    }

    // Create
    @PostMapping("/save")
    public void saveBoard(@RequestBody BoardDTO boardDTO) {
        boardService.saveBoard(boardDTO);
    }

    // Update
    @PutMapping("/{id}")
    public void updateBoard(@PathVariable Long id,@RequestBody BoardDTO boardDTO){
        boardService.updateBoard(id, boardDTO);
    }

    // Delete






//    @GetMapping("/get-all")
//    public List<BoardEntity> getAll(){
//       return boardService.getAllBoard();
//    }
//
//    @GetMapping("/get/{id}")
//    public BoardEntity getBoardById(@PathVariable Long id){
//        return boardService.getBoardById(id);
//    }
//
//    @PostMapping("/save")
//    public void saveBoard(@RequestBody BoardEntity boardEntity){
//        boardService.saveBoard(boardEntity);
//    }
//
//    @DeleteMapping("/delete/{id}")
//    public void deleteBoard(@PathVariable Long id){
//        boardService.deleteBoard(id);
//    }
//
//    @PutMapping("/update/{id}")
//    public void updateBoard(@PathVariable Long id, @RequestBody BoardEntity boardEntity){
//        boardService.updateBoard(id, boardEntity);
//    }




}
