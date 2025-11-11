package com.mp.campusmall.service.impl;



import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mp.campusmall.Constant.JwtClaimsConstant;
import com.mp.campusmall.Constant.MessageConstant;
import com.mp.campusmall.DTO.LoginDTO;
import com.mp.campusmall.Utils.JwtUtil;
import com.mp.campusmall.VO.LoginVO;
import com.mp.campusmall.VO.Result;
import com.mp.campusmall.domain.TbUser;
import com.mp.campusmall.mapper.TbUserMapper;
import com.mp.campusmall.service.TbUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import properties.JwtProperties;

import javax.security.auth.login.AccountLockedException;
import java.util.HashMap;
import java.util.Map;

/**
* @author mkm
* @description 针对表【tb_user】的数据库操作Service实现
* @createDate 2025-11-10 20:47:32
*/
@Service
public class TbUserServiceImpl extends ServiceImpl<TbUserMapper, TbUser> implements TbUserService {

    @Autowired
    private TbUserMapper userMapper;
    @Autowired
    private JwtProperties jwtProperties;

    @Override
    public Result<LoginVO> login(LoginDTO loginDTO) {

        String username = loginDTO.getUsername();

        String password = loginDTO.getPassword();

        //根据用户名查询数据库
        TbUser user = userMapper.getByUsername(username);

/*        // 使用MyBatis Plus的条件构造器替代自定义SQL
        TbUser user = this.getOne(new QueryWrapper<TbUser>().eq("phone", username));*/


        //判断用户是否存在
        if (user == null){
            //密码错误
            throw new IllegalArgumentException(MessageConstant.PASSWORD_ERROR);
        }

        password = DigestUtils.md5DigestAsHex(password.getBytes());
        //判断密码是否正确
        if (!user.getPassword().equals(password)){
            //账号被锁定
            throw new IllegalArgumentException(MessageConstant.ACCOUNT_LOCKED);
        }

        //登录成功后，生成jwt令牌
        Map<String,Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.USER_ID,user.getId());
        String token = JwtUtil.createJWT(
                jwtProperties.getUserSecretKey(),
                jwtProperties.getUserTtl(),
                claims
        );

        LoginVO loginVO = LoginVO.builder()
                .id(user.getId())
                .userName(user.getPhone())
                .token(token)
                .build();

        return Result.success(loginVO);
    }
}




