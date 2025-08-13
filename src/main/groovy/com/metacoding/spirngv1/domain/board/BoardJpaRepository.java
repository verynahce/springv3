package com.metacoding.spirngv1.domain.board;

import com.metacoding.spirngv1.domain.user.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class BoardJpaRepository {
    private final EntityManager em;


    public List<Board> findAll() {
        Query query = em.createQuery("select b from Board b order by b.id desc",Board.class);
        return query.getResultList();
        }

    public List<Board> findAllV2() {
        Query query = em.createQuery("select b from Board b join fetch b.user order by b.id desc", Board.class);
        return query.getResultList();
    }

    public Board findById(int id){
        return em.find(Board.class,id);
    }
    public Board findByIdJoinUser(int id){
        Query query = em.createQuery("select b from Board b join fetch b.user u where b.id =:id", Board.class);
        query.setParameter("id", id);
        return (Board) query.getSingleResult();
    }

    public Board findByIdJoinUserAndReplies(int id){
        Query query = em.createQuery("select b from Board b join fetch b.user  left join fetch b.replies rt left join fetch rt.user where b.id =:id", Board.class);
        query.setParameter("id", id);
        return (Board) query.getSingleResult();
    }

    public Board save(Board board){
        em.persist(board);
        return board;
    }

    public Board update(Board board){
        Query query = em.createQuery("update Board b set b.title = :title, b.content =:content where b.id =:id");
        query.setParameter("title", board.getTitle());
        query.setParameter("content", board.getContent());
        query.setParameter("id", board.getId());
        query.executeUpdate();
        return board;
    }
    public void deleteById(int id){
        Query query = em.createQuery("delete from Board b where b.id =:id");
        query.setParameter("id", id);

        int result = query.executeUpdate(); //-1, 변경된 행의 개수 ,0
        if (result != 1) {throw new RuntimeException("제거 할 수 없습니다");}
    }


    }



