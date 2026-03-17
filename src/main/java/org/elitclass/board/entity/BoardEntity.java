package org.elitclass.board.entity;

import jakarta.persistence.*;
import lombok.*;

// get 생성자와 set 생성자를 한방에 처리
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity(name = "board")
public class BoardEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private int createDate;
}