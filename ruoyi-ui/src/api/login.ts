import { post, get } from '@/utils/request'

export interface LoginData {
  username: string
  password: string
  code?: string
  uuid?: string
}

export interface LoginResult {
  code: number
  msg: string
  data: {
    token: string
  }
}

export interface UserInfo {
  code: number
  msg: string
  data: {
    user: any
    permissions: string[]
    roles: string[]
  }
}

// 登录
export function login(data: LoginData) {
  return post<LoginResult>('/login', data)
}

// 获取用户信息
export function getInfo() {
  return get<UserInfo>('/getInfo')
}

// 获取路由菜单
export function getRouters() {
  return get<any>('/getRouters')
}

// 退出登录
export function logout() {
  return post<any>('/logout')
}
