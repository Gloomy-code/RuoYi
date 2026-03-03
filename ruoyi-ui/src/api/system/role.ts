import { get, post, put, del } from '@/utils/request'

// 查询角色列表
export function listRole(params: any) {
  return get<any>('/system/role/list', params)
}

// 查询所有角色
export function listAllRole() {
  return get<any>('/system/role/all')
}

// 查询角色详细
export function getRole(roleId: number) {
  return get<any>(`/system/role/${roleId}`)
}

// 新增角色
export function addRole(data: any) {
  return post<any>('/system/role', data)
}

// 修改角色
export function updateRole(data: any) {
  return put<any>('/system/role', data)
}

// 删除角色
export function delRole(roleIds: number | number[]) {
  return del<any>(`/system/role/${roleIds}`)
}

// 修改角色状态
export function changeRoleStatus(roleId: number, status: string) {
  return put<any>('/system/role/changeStatus', { roleId, status })
}
