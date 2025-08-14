package com.example.usercenter.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.usercenter.exception.BussniesException;
import com.example.usercenter.mapper.UserMapper;
import com.example.usercenter.pojo.PageBean;
import com.example.usercenter.pojo.Result;
import com.example.usercenter.pojo.User;
import com.example.usercenter.pojo.request.UserChangeRequest;
import com.example.usercenter.pojo.request.UserLoginRequest;
import com.example.usercenter.pojo.request.UserRegisterRequest;
import com.example.usercenter.service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.example.usercenter.Common.ErrorCode.*;
import static com.example.usercenter.Common.UserContant.ADMIN_ROLE;
import static com.example.usercenter.Common.UserContant.USER_LOGIN_STATE;

@RestController
@RequestMapping("/user")
@Slf4j
public class UserController {
    @Resource
    private UserService userService;
    @Resource
    private UserMapper userMapper;

    /**
     * 用户注册
     * @param userRegisterRequest
     * @return
     * @Author DDD
     */
    @PostMapping ("/register")
    public Result<Long> userRegister(@RequestBody UserRegisterRequest userRegisterRequest){
        return Result.success(userService.userRegister(userRegisterRequest.getUserAccount(), userRegisterRequest.getUserPassword(), userRegisterRequest.getCheckPassword()));
    }


    /**
     * 用户登录
     * @param userLoginRequest
     * @param request
     * @Author DDD
     * @return 脱敏后的用户数据
     */
    @PostMapping("/login")
    public Result<User> userLogin(@RequestBody UserLoginRequest userLoginRequest, HttpServletRequest request){
        //校验账号是否为空
        if(StringUtils.isAnyBlank(userLoginRequest.getUserAccount(), userLoginRequest.getUserPassword())){
            throw new BussniesException(NULL_ERROR);
        }
        if(userLoginRequest==null){
            throw new BussniesException(NULL_ERROR);
        }

        return Result.success(userService.userLogin(userLoginRequest.getUserAccount(), userLoginRequest.getUserPassword(), request));
    }

    /**
     * 按照用户名查询用户信息
     * 管理员才能查询用户信息
     * 如果没有用户名称，则返回所有用户信息
     * @param username
     * @param request
     * @return 脱敏后的用户数据
     * @Author DDD
     */
    @GetMapping("/search")
    public Result<PageBean<User>> searchUsers(@RequestParam(required = false) String username,
                                              HttpServletRequest request,
                                              @RequestParam(defaultValue = "1") Integer pageNum,
                                              @RequestParam(defaultValue = "10") Integer pageSize) {   log.info("用户名为："+username);

        //校验角色，管理员为1，普通用户为0
        if(!isAdmin(request)){
            throw new  BussniesException(NO_AUTH);

        }

        //创建返回类
        PageBean<User> pageBean=userService.searchUsers(username,pageNum,pageSize);
        //脱敏
        return Result.success(pageBean);

    }

    /**
     * 获取当前用户信息
     * @param request
     * @return 脱敏后的用户信息
     */
    @GetMapping("/current")
    public Result<User> getCurrentUser(HttpServletRequest request){
        User u= (User) request.getSession().getAttribute(USER_LOGIN_STATE);
        if(u==null){
            return null;
        }
        User safetyUser=userService.getSafetyUser(u);
        return Result.success(safetyUser);
    }


    /**
     * 用户注销
     * 移除session中的用户信息
     * @param request
     * @return
     */
    @PostMapping("/logout")
    public Result<Boolean> logout(HttpServletRequest request){
        request.getSession().removeAttribute(USER_LOGIN_STATE);
        return Result.success(true);
    }


    // 删除用户：保留 GET，返回布尔，保留管理员校验
    @GetMapping("/delete")
    public Result<Boolean> deleteUser(@RequestParam Long id, HttpServletRequest request){
        if(!isAdmin(request)){
            throw new BussniesException(NO_AUTH);
        }
        if (id == null || id <= 0) {
            throw new BussniesException(PARAMS_ERROR);
        }
        userMapper.deleteById(id);
        return Result.success(true);
    }

    /**
     * 更新用户信息
      * @param userChangeRequest 用户信息更新请求
     * @param request
     * @return
     */
    @PostMapping("/change")
    public Result<Boolean> changeUserInfo(@RequestBody UserChangeRequest userChangeRequest, HttpServletRequest request){
        return Result.success(userService.ChangeUserInfo(userChangeRequest));
    }

    /**
     * 判断该用户是否为管理员
     * 管理员为1，普通用户为0
     * @param request
     * @return
     */
    public boolean isAdmin(HttpServletRequest request){
        User u= (User) request.getSession().getAttribute(USER_LOGIN_STATE);
//            log.info("用户名为："+u.getUserName());
        //判断是否为管理员,并且登录状态不为空
        return u != null && u.getUserRole() == ADMIN_ROLE;
    }
}
