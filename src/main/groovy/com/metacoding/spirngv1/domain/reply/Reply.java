package com.metacoding.spirngv1.domain.reply;

import com.metacoding.spirngv1.domain.board.Board;
import com.metacoding.spirngv1.domain.user.User;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Getter
@Table(name ="reply_tb")
@NoArgsConstructor
@Entity
public class Reply {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String comment;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    private Board board;

    @Builder
    public Reply(Integer id, String comment, User user, Board board) {
        this.id = id;
        this.comment = comment;
        this.user = user;
        this.board = board;
    }
}
