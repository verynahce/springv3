package com.metacoding.spirngv1.DTO;

import com.metacoding.spirngv1.domain.board.Board;
import com.metacoding.spirngv1.domain.reply.Reply;
import com.metacoding.spirngv1.domain.user.User;
import lombok.Data;

@Data
public class ReplyRequestDTO {

    private int userId;
    private int boardId;
    private String comment;



    // DTO → Entity 변환
    public Reply toEntity() {
        return Reply.builder()
                .comment(this.comment)
                .user(User.builder().id(this.userId).build()) // ID만 가진 User
                .board(Board.builder().id(this.boardId).build()) // ID만 가진 Board
                .build();
    }



}
