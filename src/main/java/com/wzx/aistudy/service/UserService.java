package com.wzx.aistudy.service;

import com.wzx.aistudy.dto.LoginDTO;
import com.wzx.aistudy.dto.RegisterDTO;
import com.wzx.aistudy.vo.LoginVO;
import com.wzx.aistudy.vo.UserInfoVO;

public interface UserService {


    LoginVO login(LoginDTO loginDTO);


    UserInfoVO getUserInfo();


    void register(RegisterDTO registerDTO);

}