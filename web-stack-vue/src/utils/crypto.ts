import CryptoJS from 'crypto-js';

/**
 * 前端 SHA-256 加密 (password + username)
 */
export const encryptPassword = (password: string, username: string): string => {
  return CryptoJS.SHA256(password + username).toString();
};
