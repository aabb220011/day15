const db = require('../config/database');

class UserModel {
    async findById(id) {
        const sql = 'SELECT id, username, email, age, create_time FROM user WHERE id = ?';
        const [rows] = await db.query(sql, [id]);
        return rows[0] || null;
    }
    
    async create(userData) {
        const { username, password, email, age } = userData;
        const sql = 'INSERT INTO user (username, password, email, age, create_time) VALUES (?, ?, ?, ?, NOW())';
        const [result] = await db.query(sql, [username, password, email, age]);
        return { id: result.insertId, ...userData };
    }
    
    async update(id, userData) {
        const { username, email, age } = userData;
        const sql = 'UPDATE user SET username = ?, email = ?, age = ? WHERE id = ?';
        await db.query(sql, [username, email, age, id]);
        return { id, ...userData };
    }
    
    async delete(id) {
        const sql = 'DELETE FROM user WHERE id = ?';
        await db.query(sql, [id]);
        return true;
    }
}

module.exports = new UserModel();