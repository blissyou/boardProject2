package org.elitclass.board.DTO;

import jakarta.persistence.GeneratedValue;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BoardDTO {
    private String title;
    private String description;
}
