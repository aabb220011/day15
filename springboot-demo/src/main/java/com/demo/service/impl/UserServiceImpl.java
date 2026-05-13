package com.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.demo.common.NullValue;
import com.demo.entity.User;
import com.demo.mapper.UserMapper;
import com.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import java.util.concurrent.TimeUnit;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public User getByIdWithCache(Long id) {
        // 1. 查询缓存
        String cacheKey = "user:" + id;
        Object cached = redisTemplate.opsForValue().get(cacheKey);

        // 2. 缓存命中判断
        if (cached != null) {
            if (cached instanceof NullValue) {
                return null;  // 空对象标记，表示数据不存在
            }
            return (User) cached;
        }

        // 3. 查询数据库
        User user = baseMapper.selectById(id);

        // 4. 写入缓存（解决缓存穿透：空对象也缓存）
        if (user == null) {
            // 空对象缓存，TTL 60秒
            redisTemplate.opsForValue().set(cacheKey, new NullValue(), 60, TimeUnit.SECONDS);
        } else {
            redisTemplate.opsForValue().set(cacheKey, user, 3600, TimeUnit.SECONDS);
        }

        return user;
    }
}