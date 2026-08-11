package com.wzx.aistudy.controller;

import com.wzx.aistudy.common.Result;
import com.wzx.aistudy.dto.LoginDTO;
import com.wzx.aistudy.service.UserService;
import com.wzx.aistudy.vo.LoginVO;
import com.wzx.aistudy.vo.UserInfoVO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.wzx.aistudy.dto.RegisterDTO;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/user")
@Tag(
        name = "用户模块",
        description = "用户登录、注册、个人信息接口"
)
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(
            summary = "用户登录",
            description = "用户输入用户名和密码，验证通过后返回JWT Token"
    )
    @PostMapping("/login")
    public Result<LoginVO> login(@Valid @RequestBody LoginDTO loginDTO) {

        return Result.success(userService.login(loginDTO));

    }

    @Operation(
            summary = "获取当前用户信息",
            description = "根据JWT Token解析当前登录用户身份并返回用户信息"
    )
    @GetMapping("/info")
    public Result<UserInfoVO> getUserInfo() {

        return Result.success(userService.getUserInfo());

    }

    @Operation(
            summary = "用户注册",
            description = "创建用户账号，密码使用BCrypt进行加密存储"
    )
    @PostMapping("/register")
    public Result<Void> register(
            @Valid @RequestBody RegisterDTO registerDTO) {

        userService.register(registerDTO);

        return Result.success(null);

    }
}