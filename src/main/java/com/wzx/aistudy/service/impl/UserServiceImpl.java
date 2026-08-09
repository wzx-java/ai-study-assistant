package com.wzx.aistudy.service.impl;

import com.wzx.aistudy.dto.LoginDTO;
import com.wzx.aistudy.dto.RegisterDTO;
import com.wzx.aistudy.entity.User;
import com.wzx.aistudy.exception.BusinessException;
import com.wzx.aistudy.repository.UserRepository;
import com.wzx.aistudy.service.UserService;
import com.wzx.aistudy.utils.JwtUtils;
import com.wzx.aistudy.utils.UserContext;
import com.wzx.aistudy.vo.LoginVO;
import com.wzx.aistudy.vo.UserInfoVO;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;
import com.wzx.aistudy.constant.ErrorCode;
import com.wzx.aistudy.enums.UserStatusEnum;
import com.wzx.aistudy.utils.ConvertUtils;
import org.springframework.transaction.annotation.Transactional;


@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final JwtUtils jwtUtils;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserServiceImpl(
            UserRepository userRepository,
            BCryptPasswordEncoder passwordEncoder,
            JwtUtils jwtUtils) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;

    }


    @Override
    public LoginVO login(LoginDTO loginDTO) {

        User user = userRepository.findByUsername(loginDTO.getUsername())
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.PARAM_ERROR,
                        "用户名或密码错误"
                ));

        if (!passwordEncoder.matches(
                loginDTO.getPassword(),
                user.getPassword()
        )) {


            throw new BusinessException(
                    ErrorCode.PARAM_ERROR,
                    "用户名或密码错误"
            );

        }


        // 账号状态校验
        if (UserStatusEnum.DISABLED.getCode()
                .equals(user.getStatus())) {


            throw new BusinessException(
                    ErrorCode.FORBIDDEN,
                    "账号已被禁用"
            );

        }


        String token = jwtUtils.generateToken(
                user.getId(),
                user.getUsername()
        );


        return new LoginVO(
                token,
                user.getId(),
                user.getUsername()
        );

    }


    @Override
    public UserInfoVO getUserInfo() {


        Long userId = UserContext.getUserId();


        User user = userRepository.findById(userId)
                .orElseThrow(
                        () -> new BusinessException(
                                ErrorCode.NOT_FOUND,
                                "用户不存在"
                        )
                );


        return ConvertUtils.toUserInfoVO(user);
    }


    @Transactional
    @Override
    public void register(RegisterDTO registerDTO) {

        Optional<User> optionalUser =
                userRepository.findByUsername(registerDTO.getUsername());


        if (optionalUser.isPresent()) {

            throw new BusinessException(
                    ErrorCode.PARAM_ERROR,
                    "用户名已存在"
            );

        }

        User user = new User();

        user.setUsername(registerDTO.getUsername());

        user.setNickname(
                registerDTO.getUsername()
        );

        user.setPassword(
                passwordEncoder.encode(
                        registerDTO.getPassword()
                )
        );

        user.setStatus(
                UserStatusEnum.NORMAL.getCode()
        );

        userRepository.save(user);

    }
}