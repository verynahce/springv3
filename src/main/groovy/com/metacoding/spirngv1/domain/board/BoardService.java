package com.metacoding.spirngv1.domain.board;

import com.metacoding.spirngv1.DTO.BoardDetailResponseDTO;
import com.metacoding.spirngv1.DTO.BoardResponseDTO;
import com.metacoding.spirngv1.DTO.BoardSaveRequestDTO;
import com.metacoding.spirngv1.DTO.BoardUpdateRequestDTO;
import com.metacoding.spirngv1.domain.user.User;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

//비지니스로직, 트랜잭션관리. 응답dto 생성
@Transactional
@RequiredArgsConstructor
@Service
public class BoardService {

    private final BoardJpaRepository boardJpaRepository;

    //List
    public List<BoardResponseDTO> 게시글목록(){
        List<Board> boardList = boardJpaRepository.findAll();

        List<BoardResponseDTO> resDT0s =  new ArrayList<>();
        for(Board board : boardList){
            BoardResponseDTO  boardResponseDTO = new BoardResponseDTO();
            boardResponseDTO.setId(board.getId());
            boardResponseDTO.setTitle(board.getTitle());
            resDT0s.add(boardResponseDTO);
        }
        return resDT0s;
    }

    //Detail
    public BoardDetailResponseDTO 게시글상세(int id){

        Board board = boardJpaRepository.findByIdJoinUserAndReplies(id);
        //dto 전환 (조인문으로 쿼리 튜닝)
        BoardDetailResponseDTO resDTO = new BoardDetailResponseDTO(board);
        return resDTO;


    }

    @Transactional
    public void 게시글쓰기(BoardSaveRequestDTO boardSaveRequestDTO, User sessionUser){

        Board board = new Board(null,boardSaveRequestDTO.getTitle(),boardSaveRequestDTO.getContent(),sessionUser);
        boardJpaRepository.save(board);
    }

    @Transactional
    public void 게시글삭제(int id, User sessionUser){
        //권한 체크 가 들어가야한다.

        //비즈니스  로직
        Board board = boardJpaRepository.findById(id);
        if(board == null){ throw new RuntimeException("게시글을 찾을 수 없습니다.");}
        if(board.getUser().getId() !=  sessionUser.getId()) {throw new RuntimeException("권한 없어요");}
         boardJpaRepository.deleteById(id);

    }
    @Transactional
    public void 게시글수정(int id, BoardUpdateRequestDTO boardUpdateRequestDTO, User sessionUser){

        //비즈니스  로직
        Board board = boardJpaRepository.findById(id);
        if(board == null){ throw new RuntimeException("게시글을 찾을 수 없습니다.");}
        if(board.getUser().getId() !=  sessionUser.getId()) {throw new RuntimeException("권한 없어요");}

        //상태변경
        board.update(boardUpdateRequestDTO.getTitle(),boardUpdateRequestDTO.getContent());

        //트랜잭션하면서 저절로 상태 변경이 된다.! =em.flush
    }
}
