-- 修复管理员初始密码和手机号加密数据
UPDATE `sys_user` SET 
`password` = '$2a$10$nRqIOLf94PyaiA2n4tQmLebIMDiSW7zhRP6xDkwcymEa9u86DOd1a',
`phone` = 'PMRKw6QXVj50YeBYfq9sgJlVRp/WCZzo+fAx+2sr+R+c2IUqld8M'
WHERE `username` = 'admin';
