const userService = require('../services/userService');

exports.getUser = async (req, res, next) => {
    try {
        const { id } = req.params;
        const user = await userService.getById(id);
        
        if (!user) {
            return res.status(404).json({
                code: 404,
                message: '用户不存在'
            });
        }
        
        res.json({
            code: 200,
            message: 'success',
            data: user
        });
    } catch (error) {
        next(error);
    }
};

exports.createUser = async (req, res, next) => {
    try {
        const userData = req.body;
        const user = await userService.create(userData);
        
        res.status(201).json({
            code: 201,
            message: '创建成功',
            data: user
        });
    } catch (error) {
        next(error);
    }
};

exports.updateUser = async (req, res, next) => {
    try {
        const { id } = req.params;
        const userData = req.body;
        const user = await userService.update(id, userData);
        
        res.json({
            code: 200,
            message: '更新成功',
            data: user
        });
    } catch (error) {
        next(error);
    }
};

exports.deleteUser = async (req, res, next) => {
    try {
        const { id } = req.params;
        await userService.delete(id);
        
        res.json({
            code: 200,
            message: '删除成功',
            data: null
        });
    } catch (error) {
        next(error);
    }
};