CREATE TABLE IF NOT EXISTS `sys_user` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `username` VARCHAR(50) NOT NULL COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码 (BCrypt)',
    `phone` VARCHAR(255) DEFAULT NULL COMMENT '手机号 (AES加密)',
    `id_card` VARCHAR(255) DEFAULT NULL COMMENT '身份证 (AES加密)',
    `login_count` INT DEFAULT 0 COMMENT '登录次数',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='用户表';

-- 初始管理员账号: admin / admin123 (前端SHA256后发送，后端BCrypt存储)
-- 假设前端 SHA256(admin123admin) = 8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918
-- 后端 BCrypt(8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918)
INSERT INTO `sys_user` (`username`, `password`, `phone`) VALUES 
('admin', '$2a$10$ra1mMhZ33plvzidEhGLLS.8dN6zklQ40RoA/stWGi22AiLa6zAGhK', 'ENC(AES_GCM_PHONE_HERE)');
