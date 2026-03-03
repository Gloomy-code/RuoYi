import { get, post, put, del } from '@/utils/request'

// 查询菜单列表
export function listMenu(params?: any) {
  return get<any>('/system/menu/list', params)
}

// 查询菜单详细
export function getMenu(menuId: number) {
  return get<any>(`/system/menu/${menuId}`)
}

// 新增菜单
export function addMenu(data: any) {
  return post<any>('/system/menu', data)
}

// 修改菜单
export function updateMenu(data: any) {
  return put<any>('/system/menu', data)
}

// 删除菜单
export function delMenu(menuId: number) {
  return del<any>(`/system/menu/${menuId}`)
}
