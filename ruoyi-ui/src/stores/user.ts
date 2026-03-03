import { defineStore } from 'pinia'
import { login, getInfo, logout, LoginData } from '@/api/login'
import { getToken, setToken, removeToken } from '@/utils/auth'

interface UserState {
  token: string
  name: string
  avatar: string
  permissions: string[]
  roles: string[]
}

export const useUserStore = defineStore('user', {
  state: (): UserState => ({
    token: getToken() || '',
    name: '',
    avatar: '',
    permissions: [],
    roles: []
  }),

  actions: {
    // 登录
    async login(loginData: LoginData) {
      const res = await login(loginData)
      const token = res.data.token
      setToken(token)
      this.token = token
      // 登录成功后立即获取用户信息
      await this.getInfo()
    },

    // 获取用户信息
    async getInfo() {
      const res = await getInfo()
      const { user, permissions, roles } = res.data
      this.name = user.nickName || user.userName
      this.avatar = user.avatar
      this.permissions = permissions
      this.roles = roles as any
      return res.data
    },

    // 退出登录
    async logout() {
      try {
        await logout()
      } catch (error) {
        // 忽略退出接口错误，确保能清除本地状态
        console.warn('退出接口调用失败', error)
      }
      this.resetToken()
    },

    // 重置Token
    resetToken() {
      removeToken()
      this.token = ''
      this.name = ''
      this.avatar = ''
      this.permissions = []
      this.roles = []
    }
  }
})
