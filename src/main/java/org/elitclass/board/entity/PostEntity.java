package org.elitclass.board.entity;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
public class PostEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private BoardEntity boardId;

    private String title;

    private String content;

    @ManyToOne
    private UserEntity userId;

    private int commentCount;

    private int postDate;

    private int viewCount;

    private int updateDate;

    private int recommendation_count;

}
