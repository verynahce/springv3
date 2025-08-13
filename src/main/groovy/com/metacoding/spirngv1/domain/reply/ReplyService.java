package com.metacoding.spirngv1.domain.reply;

import com.metacoding.spirngv1.DTO.ReplyRequestDTO;
import com.metacoding.spirngv1.domain.user.User;
import com.metacoding.spirngv1.domain.user.UserJpaRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class ReplyService {

    private final  UserJpaRepository userJpaRepository;
    private final ReplyJpaRepository replyJpaRepository;

    @Transactional
    public void 댓글쓰기(ReplyRequestDTO reqDTO) {
        replyJpaRepository.save(reqDTO.toEntity());
    }

    @Transactional
    public Integer 댓글삭제(int id, User sessionUser) {
       //권한 여부
        Reply reply = replyJpaRepository.findById(sessionUser.getId())
                .orElseThrow(() -> new RuntimeException("댓글이 없습니다."));
        if (!reply.getUser().getId().equals(sessionUser.getId())) {
            throw new RuntimeException("권한이 없습니다");
        }
        //삭제
        replyJpaRepository.delete(id);
        return reply.getBoard().getId();
    }
}
