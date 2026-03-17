package org.elitclass.board.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class CommentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int commentDate;

    private String context;

    @ManyToOne
    private UserEntity userId;

    private Long commentId;

    private Long boardId;
}
