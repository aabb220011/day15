const userModel = require('../models/userModel');
const redisClient = require('../config/redis');

class UserService {
    async getById(id) {
        // 1. 查询缓存
        const cacheKey = `user:${id}`;
        const cached = await redisClient.get(cacheKey);
        
        if (cached) {
            const parsed = JSON.parse(cached);
            // 空对象标记处理
            if (parsed._null) {
                return null;
            }
            return parsed;
        }
        
        // 2. 查询数据库
        const user = await userModel.findById(id);
        
        // 3. 写入缓存（解决缓存穿透）
        if (!user) {
            // 缓存空对象，TTL 60秒
            await redisClient.setex(cacheKey, 60, JSON.stringify({ _null: true }));
            return null;
        }
        
        await redisClient.setex(cacheKey, 3600, JSON.stringify(user));
        return user;
    }
    
    async create(userData) {
        const result = await userModel.create(userData);
        return result;
    }
    
    async update(id, userData) {
        const result = await userModel.update(id, userData);
        // 更新后删除缓存
        await redisClient.del(`user:${id}`);
        return result;
    }
    
    async delete(id) {
        const result = await userModel.delete(id);
        // 删除后清除缓存
        await redisClient.del(`user:${id}`);
        return result;
    }
}

module.exports = new UserService();