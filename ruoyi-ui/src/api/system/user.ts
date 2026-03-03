import { get, post, put, del } from '@/utils/request'

// 查询用户列表
export function listUser(params: any) {
  return get<any>('/system/user/list', params)
}

// 查询用户详细
export function getUser(userId: number) {
  return get<any>(`/system/user/${userId}`)
}

// 新增用户
export function addUser(data: any) {
  return post<any>('/system/user', data)
}

// 修改用户
export function updateUser(data: any) {
  return put<any>('/system/user', data)
}

// 删除用户
export function delUser(userIds: number | number[]) {
  return del<any>(`/system/user/${userIds}`)
}

// 重置密码
export function resetUserPwd(userId: number, password: string) {
  return put<any>('/system/user/resetPwd', { userId, password })
}

// 修改用户状态
export function changeUserStatus(userId: number, status: string) {
  return put<any>('/system/user/changeStatus', { userId, status })
}
