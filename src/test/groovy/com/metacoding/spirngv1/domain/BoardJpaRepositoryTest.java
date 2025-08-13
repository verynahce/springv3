package com.metacoding.spirngv1.domain;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.metacoding.spirngv1.domain.board.Board;
import com.metacoding.spirngv1.domain.board.BoardJpaRepository;
import com.metacoding.spirngv1.domain.user.User;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.util.List;

@Import(BoardJpaRepository.class)
@DataJpaTest
public class BoardJpaRepositoryTest {

    @Autowired
    EntityManager em;

    @Autowired
    private BoardJpaRepository boardJpaRepository;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void findAll_test() {
        List<Board> boardLists = boardJpaRepository.findAll();

    }
    @Test
    public void findAll2_test() {
        List<Board> boardLists = boardJpaRepository.findAllV2();

        String email = boardLists.get(0).getUser().getEmail();
        System.out.println("email : " + email);
        int id = boardLists.get(0).getUser().getId();
        System.out.println("id" + id);

    }
    @Test
    public void findById_test(){
    //given
        int id =4;
    //when
        Board board = boardJpaRepository.findByIdJoinUserAndReplies(id);
        System.out.println("--lazy--");
        System.out.println(board.getUser().getUsername());

    }

    @Test
    public void save_test(){
        User user = new User(1, "ssar", "1234", "ssar@nate.com");
        Board board = new Board(null, "title", "content", user);
        boardJpaRepository.save(board);
        System.out.println("결과 : " + board.getId());

    }

    @Test
    public void update_test(){
        //given
        int id =1;
        //when
        Board findBoard = boardJpaRepository.findById(id);
        System.out.println("id1 : " + findBoard.getId());
        System.out.println("title1 : " + findBoard.getTitle());
        findBoard.update("title change","content change");
       // em.flush();
       //boardJpaRepository.update(findBoard);

        System.out.println("id 2: " + findBoard.getId());
        System.out.println("title2 : " + findBoard.getTitle());
        System.out.println("content2 : " + findBoard.getContent());

    }
    @Test
    public void deleteById_test(){
        boardJpaRepository.deleteById(6);


    }
}
