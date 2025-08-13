package com.metacoding.spirngv1.domain.reply;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@RequiredArgsConstructor
@Repository
public class ReplyJpaRepository {
    private final EntityManager em;

    public  Reply save(Reply reply) {
        em.persist(reply);
        return reply;

    }

    public void delete(int id) {
        Query query = em.createQuery("delete from Reply where id = :id");
        query.setParameter("id", id);
        query.executeUpdate();

    }

    public Optional<Reply> findById(int id) {
        Reply reply = em.find(Reply.class, id);
        return Optional.ofNullable(reply);
    }
}
