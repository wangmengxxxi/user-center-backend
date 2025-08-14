package com.example.usercenter.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.usercenter.Common.ErrorCode;
import com.example.usercenter.exception.BussniesException;
import com.example.usercenter.pojo.PageBean;
import com.example.usercenter.pojo.User;
import com.example.usercenter.pojo.request.UserChangeRequest;
import com.example.usercenter.service.UserService;
import com.example.usercenter.mapper.UserMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import static com.example.usercenter.Common.UserContant.USER_LOGIN_STATE;

/**
* @author DDD
* @description 针对表【user】的数据库操作Service实现
* @createDate 2025-07-21 14:52:44
*/
@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    //TODO：优化返回值

    /***
     * 用户注册的盐值，混淆密码
     */
    private static final String SALT = "dddwmx";


    /**
     * 用户注册
     *
     * @param userAccount
     * @param userPassword
     * @param checkPassword
     * @return 用户id
     * @Author DDD
     */
    @Override
    public long userRegister(String userAccount, String userPassword, String checkPassword) {
        // 1. 校验账号、密码、校验密码是否为空
        if (StringUtils.isAllBlank(userAccount, userPassword, checkPassword)) {
            throw new BussniesException(ErrorCode.NULL_ERROR, "校验账号、密码、校验密码不能为空");
        }
        // 2. 校验账号不少于4位
        if (userAccount.length() < 4) {
            throw new BussniesException(ErrorCode.PARAMS_ERROR, "校验账号不少于4位");
        }
        // 3. 校验密码不少于8位
        if (userPassword.length() < 8) {
            throw new BussniesException(ErrorCode.PARAMS_ERROR, "校验密码不少于8位");
        }
        // 4. 校验密码和校验密码是否相同
        if (!userPassword.equals(checkPassword)) {
            throw new BussniesException(ErrorCode.NO_PASSWORD_ERROR, "校验密码和校验密码不一致");
        }
        // 5. 校验账号不能重复
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.eq("user_account", userAccount); // 数据库列名与代码中使用一致，确保正确查询
        long count = this.count(userQueryWrapper);
        if (count > 0) {
            throw new BussniesException(ErrorCode.ACCOUNT_EXIST, "账号已存在");
        }

        // 6.账号不能包含特殊字符
        String validPattern = "[`~!@#$%^&*()+=|{}':;',\\[\\].<>/?~！@#￥%……&*（）——+|{}【】‘；：”“’？]";
        boolean matcher = userAccount.matches(validPattern);
        if (matcher) {
            throw new BussniesException(ErrorCode.ACCOUNT_ERROR, "账号不能包含特殊字符");
        }
        //7.密码加密（DigestUtils进行MD5加密）

        String encryptPassword = DigestUtils.md5DigestAsHex((SALT + userPassword).getBytes());
        //8.插入数据
        User user = new User();
        user.setUserAccount(userAccount);
        user.setUserPassword(encryptPassword);
        boolean saveResult = this.save(user);
        if (!saveResult) {
            throw new BussniesException(ErrorCode.REGISTER_ERROR, "注册失败");
        }


        //9.返回用户id
        return user.getId();

    }

    /**
     * @param userAccount
     * @param userPassword
     * @param request
     * @return 脱敏后的用户信息
     * @Author DDD
     */
    @Override
    public User userLogin(String userAccount, String userPassword, HttpServletRequest request) {
        //1.账号不少于4位
        if (userAccount.length() < 4) {
            throw new BussniesException(ErrorCode.PARAMS_ERROR, "账号不少于4位");
        }
        //2.密码不少于8位
        if (userPassword.length() < 8) {
            throw new BussniesException(ErrorCode.PARAMS_ERROR, "密码不少于8位");
        }
        //3.账号不包含特殊字符
        String validPattern = "[`~!@#$%^&*()+=|{}':;',\\[\\].<>/?~！@#￥%……&*（）——+|{}【】‘；：”“’？]";
        boolean matcher = userAccount.matches(validPattern);
        if (matcher) {
            throw new BussniesException(ErrorCode.ACCOUNT_ERROR, "账号不能包含特殊字符");
        }

        //4.账号密码非空
        if (StringUtils.isAnyBlank(userAccount, userPassword)) {
            throw new BussniesException(ErrorCode.NULL_ERROR, "账号密码不能为空");
        }

        //5.将密码加密与数据库中密文密码比对

        String encryptPassword = DigestUtils.md5DigestAsHex((SALT + userPassword).getBytes());
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.eq("user_account", userAccount);
        userQueryWrapper.eq("user_password", encryptPassword);
        User user = this.getOne(userQueryWrapper);
        if (user == null) {
            throw new BussniesException(ErrorCode.PASSWORD_ERROR, "密码错误");
        }
        //6.如果user不为空,那么对用户信息进行脱敏处理
        User safetyUser = getSafetyUser(user);

        //设置session,要添加用户状态
        request.getSession().setAttribute(USER_LOGIN_STATE, safetyUser);


        //成功登录,返回脱敏的用户信息
        return safetyUser;
    }

    /**
     * 将用户数据进行脱敏隐藏
     *
     * @param originUser: 原始用户数据
     * @return 脱敏后的用户信息
     * @Author DDD
     */
    @Override
    public User getSafetyUser(User originUser) {
        User safetyUser = new User();
        safetyUser.setId(originUser.getId());
        safetyUser.setUserName(originUser.getUserName());
        safetyUser.setUserAccount(originUser.getUserAccount());
        safetyUser.setAvatarurl(originUser.getAvatarurl());
        safetyUser.setGender(originUser.getGender());
        safetyUser.setPhone(originUser.getPhone());
        safetyUser.setEmail(originUser.getEmail());
        safetyUser.setUserStatus(originUser.getUserStatus());
        safetyUser.setUserRole(originUser.getUserRole());
        safetyUser.setCreateTime(originUser.getCreateTime());
        return safetyUser;
    }

    @Override
    public PageBean<User> searchUsers(String username, Integer pageNum, Integer pageSize) {
        //创建查询条件
        Page<User> page = new Page<>(pageNum, pageSize);



        QueryWrapper queryWrapper = new QueryWrapper();
        //如果名字非空，则模糊查询
        if (StringUtils.isNotBlank(username)) {
            queryWrapper.like("user_name", username);
        }

        Page<User> userList =this.page(page, queryWrapper);

        userList.getRecords().stream().map(user -> this.getSafetyUser(user)).toList();
        //创建返回类
        PageBean<User> pageBean = new PageBean<>(userList.getTotal(), userList.getRecords());
        return pageBean;
    }

    @Override
    public Boolean ChangeUserInfo(UserChangeRequest  userChangeRequest) {
        //todo:用户字段校验
        UpdateWrapper<User> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("id",userChangeRequest.getId());
        updateWrapper.set("user_name",userChangeRequest.getUsername());
        updateWrapper.set("avatarUrl",userChangeRequest.getAvatarUrl());
        updateWrapper.set("gender",userChangeRequest.getGender());
        updateWrapper.set("phone",userChangeRequest.getPhone());
        updateWrapper.set("email",userChangeRequest.getEmail());
        return this.update(updateWrapper);
    }

}



