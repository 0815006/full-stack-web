-- 再次修复管理员初始密码（使用正确的 SHA256 预处理后的 BCrypt 密文）
UPDATE `sys_user` SET 
`password` = '$2a$10$IKiMqrNX1FjuT/gK8nt6eeaCedg/CFUR1575G8vJuF/mqzN4vLFum',
`phone` = 'UzqvcqTOA6FBKniL2S/2/Dwogqb9pdhe6S/GnRYwuMS/zboaaQOL'
WHERE `username` = 'admin';
