package com.music.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.music.entity.Consumer;
import com.music.mapper.ConsumerMapper;
import com.music.result.Result;
import com.music.service.ConsumerService;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import javax.servlet.http.HttpSession;

@Service
public class ConsumerServiceImpl extends ServiceImpl<ConsumerMapper, Consumer> implements ConsumerService {
    @Override
    public Consumer login(String username, String password) {
       /*
       //根据用户名查询用户
       //（因为我使用了Mybatisplus，基础增删改查语句在IService里面都有，但是我有补充的语句，我要在这一层补上）
        LambdaQueryWrapper<Consumer> wrapper = new LambdaQueryWrapper<>();//相当于一个包装器包装了查询Consumer这个表这个方法
        wrapper.eq(Consumer::getUsername,username);//eq就是=的意思，在查询的基础上执行“where username=？”
        Consumer consumer = this.getOne(wrapper);//this表示当前Service，getone表示执行wrapper得到一条结果
        */
        Consumer consumer = baseMapper.selectByUsername(username);
        // 2. 判断用户是否存在
        if (consumer == null) {
            throw new RuntimeException("用户名不存在");
        }
        // 3. 判断密码是否正确（注意：实际项目要加密存储，这里先写明文示例）
        if (!password.equals(consumer.getPassword())) {
            throw new RuntimeException("密码错误");
        }
        // 4. 登录成功，返回用户信息（后续可以存到 Session/Redis）
        return consumer;
    }

    //注册
    @Override
    public String register(String username, String password, String repassword) {
        // 1. 非空校验
        if (username == null || username.trim().isEmpty()) {
            return "用户名不能为空";
        }
        if (password == null || password.isEmpty()) {
            return "密码不能为空";
        }

        // 2. 两次密码一致
        if (!password.equals(repassword)) {
            return "两次密码输入不一致";
        }

        // 3. 查询用户名是否存在（MP 自带方法）
        LambdaQueryWrapper<Consumer> query = new LambdaQueryWrapper<>();
        query.eq(Consumer::getUsername, username);

        // 直接用 this.getOne(query) 代替 mapper.selectOne
        Consumer exist = this.getOne(query);

        if (exist != null) {
            return "用户名已被注册";
        }

        // 4. 密码加密
        String encodePwd = DigestUtils.md5DigestAsHex(password.getBytes());

        // 5. 保存用户（MP 自带 save 方法）
        Consumer consumer = new Consumer();
        consumer.setUsername(username);
        consumer.setPassword(encodePwd);

        // 直接用 this.save(实体) 代替 mapper.insert
        this.save(consumer);

        return "success";
    }

    @Override
    public String updateConsumer(String newUsername, String newPassword, HttpSession session) {
        // 1. 获取当前登录用户（权限校验：必须登录才能修改）
        Consumer loginUser = (Consumer) session.getAttribute("consumer");
        if (loginUser == null) {
            return "请先登录";
        }

        // 2. 非空校验（用户名必填）
        if (newUsername == null || newUsername.trim().isEmpty()) {
            return "新用户名不能为空";
        }


        // 3. 校验新用户名是否已被其他用户占用
        LambdaQueryWrapper<Consumer> query = new LambdaQueryWrapper<>();
        query.eq(Consumer::getUsername, newUsername);
        // 排除自己（自己改回原用户名是允许的）
        query.ne(Consumer::getId, loginUser.getId());
        Consumer exist = this.getOne(query);

        if (exist != null) {
            return "新用户名已被占用";
        }

        // 4. 组装修改后的用户信息
        Consumer updateUser = new Consumer();
        updateUser.setId(loginUser.getId()); // 要修改的用户ID（当前登录用户）
        updateUser.setUsername(newUsername); // 新用户名

        // 5. 执行修改（MyBatis-Plus 自带 updateById 方法）
        this.updateById(updateUser);

        // 6. 更新Session中的用户信息（避免Session和数据库不一致）
        session.setAttribute("consumer", updateUser);

        return "success";
    }

}
