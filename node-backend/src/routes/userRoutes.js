const express = require('express');
const router = express.Router();
const userController = require('../controllers/userController');

// GET /api/users/:id - 获取用户
router.get('/:id', userController.getUser);

// POST /api/users - 创建用户
router.post('/', userController.createUser);

// PUT /api/users/:id - 更新用户
router.put('/:id', userController.updateUser);

// DELETE /api/users/:id - 删除用户
router.delete('/:id', userController.deleteUser);

module.exports = router;