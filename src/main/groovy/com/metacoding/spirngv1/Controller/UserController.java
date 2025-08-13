package com.metacoding.spirngv1.Controller;

import ch.qos.logback.core.model.Model;
import com.metacoding.spirngv1.DTO.JoinRequestDTO;
import com.metacoding.spirngv1.DTO.LoginRequestDTO;
import com.metacoding.spirngv1.domain.user.User;
import com.metacoding.spirngv1.domain.user.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@RequiredArgsConstructor
@Controller
public class UserController {

    private final UserService userService;
    private final HttpSession session;


    @GetMapping("/join-form")
    public String joinForm(){
        return "user/join-form";
    }

    @GetMapping("/login-form")
    public String loginForm(){
        return "user/login-form";
    }

    @PostMapping("/join")
    public String join(JoinRequestDTO reqDTO){
        userService.회원가입(reqDTO);
        return "redirect:/login-form";
    }

    @PostMapping("/login")
    public String login( LoginRequestDTO reqDTO){

       User sessionUser = userService.로그인(reqDTO);
       session.setAttribute("sessionUser", sessionUser);
      return "redirect:/board";
    }

    public String logout(){
        //통으로 날린다
        session.invalidate();
        //키값만 날린다
        //session.removeAttribute("sessionUser");
        return "redirect:/login-form";
    }
}
