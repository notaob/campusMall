package com.mp.campusmall.controller;

import com.mp.campusmall.DTO.LoginDTO;
import com.mp.campusmall.VO.LoginVO;
import com.mp.campusmall.VO.Result;
import com.mp.campusmall.service.TbUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private TbUserService tbUserService;

    /**
     * 登录
     * @param loginDTO
     * @return
     */
    @PostMapping("/login")
    public Result<LoginVO> login(@RequestBody LoginDTO loginDTO) {

        log.info("员工登录：{}", loginDTO);

        return tbUserService.login(loginDTO);

    }

}
