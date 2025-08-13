package com.metacoding.spirngv1.domain.user;

import com.metacoding.spirngv1.DTO.JoinRequestDTO;
import com.metacoding.spirngv1.DTO.LoginRequestDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class UserService {
    private final UserJpaRepository userJpaRepository;

    @Transactional
    public void 회원가입(JoinRequestDTO reqDTO) {

        //1.username 중복확인
        User findUser = userJpaRepository.findByName(reqDTO.getUsername());
        if (findUser != null) {
            //직접 예외를 하겠다. (직접 에러를 조절할 줄 알아야합니다)
            throw new RuntimeException("username이 존재합니다" + reqDTO.getUsername());
        }
        //2.insert
        User user = new User(null, reqDTO.getUsername(), reqDTO.getPassword(), reqDTO.getEmail());
        userJpaRepository.save(user);
    }

    //트랜잭션 걸지마세요 로그인에는
    public User 로그인(LoginRequestDTO reqDTO) {
        User findUser = userJpaRepository.findByName(reqDTO.getUsername());


        //필터링 하듯이 짜면 간단해진다. (if else로 하면 육안으로 확인하기 어렵다. )
        if (findUser == null) throw new RuntimeException("username 이 틀렸습니다." + reqDTO.getUsername());
        if (!findUser.getPassword().equals(reqDTO.getPassword())) throw new RuntimeException("password가 틀렸습니다.");

        return findUser;
    }


}
