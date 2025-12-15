package com.springboot.finalproject.Service;

import com.springboot.finalproject.security.LoginVm.RequestLogin;
import com.springboot.finalproject.security.LoginVm.ResponseLogin;
import com.springboot.finalproject.security.SignupVm.RequestSignup;
import com.springboot.finalproject.security.SignupVm.ResponseSignup;

public interface AuthService {
    ResponseLogin login(RequestLogin requestLogin);
    ResponseSignup signup(RequestSignup requestSignup);
}
