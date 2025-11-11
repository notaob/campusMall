package com.mp.campusmall.VO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
public class LoginVO implements Serializable {

    private Long id;

    private String userName;

    private String token;
}
