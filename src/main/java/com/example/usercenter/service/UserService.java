package com.example.usercenter.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.usercenter.pojo.PageBean;
import com.example.usercenter.pojo.User;
import com.example.usercenter.pojo.request.UserChangeRequest;
import jakarta.servlet.http.HttpServletRequest;

/**
* @author DDD
* @description 针对表【user】的数据库操作Service
* @createDate 2025-07-21 14:52:44
*/
public interface UserService extends IService<User> {


    /**
     * @param userAccount
     * @param userPassword
     * @param checkPassword
     * @return 注册成功的用户 id
     * @Author DDD
     */
    public long userRegister(String userAccount, String userPassword, String checkPassword);


    /**
     * @param userAccount
     * @param userPassword
     * @param request
     * @return  登录成功的用户信息
     * @Author DDD
     */
    public User userLogin(String userAccount, String userPassword, HttpServletRequest request);
    /**
     * @param originUser
     * @return 脱敏后的用户信息
     * @Author DDD
     *  */
    public User getSafetyUser(User originUser);

    /**
     * 查询相关用户信息
     * @param username
     * @param pageNum
     * @param pageSize
     * @return
     */
    public PageBean<User> searchUsers(String username,
                                      Integer pageNum,
                                      Integer pageSize);

    /**
     * 修改用户信息
     * @param userChangeRequest
     * @return
     */
    public  Boolean ChangeUserInfo(UserChangeRequest userChangeRequest);

}
