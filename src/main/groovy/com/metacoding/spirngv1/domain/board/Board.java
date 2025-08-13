package com.metacoding.spirngv1.domain.board;

import com.metacoding.spirngv1.domain.reply.Reply;
import com.metacoding.spirngv1.domain.user.User;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;


@Getter
@NoArgsConstructor
@Table(name = "board_tb")
@Entity
public class Board {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String title;
    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user; //FK

    @OneToMany(mappedBy = "board" ,fetch = FetchType.LAZY)
    private List<Reply> replies = new ArrayList<>();

    @Builder
    public Board(Integer id, String title, String content, User user) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.user = user;
    }

    //의미있는 이름으로 setter 만들기
    public void update(String title, String content) {
        this.title = title;
        this.content = content;
    }

}
