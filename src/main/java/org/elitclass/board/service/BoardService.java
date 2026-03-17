package org.elitclass.board.service;

import lombok.RequiredArgsConstructor;
import org.elitclass.board.DTO.BoardDTO;
import org.elitclass.board.entity.BoardEntity;
import org.elitclass.board.repository.BoardRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardService {

    private final BoardRepository boardRepository;

    public List<BoardEntity> getBoardAll(){

        return boardRepository.findAll();
    }

    public void saveBoard(BoardDTO value){
        int dateInt = Integer.parseInt(
                LocalDate.now()
                        .format(java.time.format.DateTimeFormatter.BASIC_ISO_DATE)
        );

        boardRepository.save(
                BoardEntity.builder()
                        .title(value.getTitle())
                        .description(value.getDescription())
                        .createDate(dateInt)
                        .build()
        );
    }


    public BoardEntity getBoardById(Long id) {
        return boardRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("not found id: "+ id)
        );

    }

    public void updateBoard(Long id, BoardDTO boardDTO) {
        BoardEntity board = boardRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("not found id: "+ id)
        );

        if(boardDTO.getTitle() != null){
            board.setTitle(boardDTO.getTitle());
        }

        if(boardDTO.getDescription() != null){
            board.setDescription(boardDTO.getDescription());
        }

        boardRepository.save(board);
    }
}
