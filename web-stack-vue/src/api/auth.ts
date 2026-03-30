import request from '../utils/request';

/**
 * 登录接口
 */
export function login(data: any) {
  return request({
    url: '/auth/login',
    method: 'post',
    data
  });
}

/**
 * 获取用户信息
 */
export function getInfo() {
  return request({
    url: '/auth/info',
    method: 'get'
  });
}

/**
 * 登出接口
 */
export function logout() {
  return request({
    url: '/auth/logout',
    method: 'post'
  });
}
