package com.mp.campusmall.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mp.campusmall.DTO.LoginDTO;
import com.mp.campusmall.VO.LoginVO;
import com.mp.campusmall.VO.Result;
import com.mp.campusmall.domain.TbUser;

/**
* @author mkm
* @description 针对表【tb_user】的数据库操作Service
* @createDate 2025-11-10 20:47:32
*/
public interface TbUserService extends IService<TbUser> {

    Result<LoginVO> login(LoginDTO loginDTO);
}
