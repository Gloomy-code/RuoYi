import { get, post, put, del } from '@/utils/request'

// 查询部门列表
export function listDept(params?: any) {
  return get<any>('/system/dept/list', params)
}

// 查询部门树
export function treeselect() {
  return get<any>('/system/dept/tree')
}

// 查询部门详细
export function getDept(deptId: number) {
  return get<any>(`/system/dept/${deptId}`)
}

// 新增部门
export function addDept(data: any) {
  return post<any>('/system/dept', data)
}

// 修改部门
export function updateDept(data: any) {
  return put<any>('/system/dept', data)
}

// 删除部门
export function delDept(deptId: number) {
  return del<any>(`/system/dept/${deptId}`)
}
