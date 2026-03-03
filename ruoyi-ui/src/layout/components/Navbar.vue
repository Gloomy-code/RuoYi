<template>
  <div class="navbar">
    <div class="left-menu">
      <div class="hamburger-container" @click="toggleSidebar">
        <el-icon :size="20">
          <Fold v-if="appStore.sidebar.opened" />
          <Expand v-else />
        </el-icon>
      </div>
      <el-breadcrumb separator="/" class="breadcrumb">
        <el-breadcrumb-item v-for="item in breadcrumbs" :key="item.path">
          {{ item.meta?.title }}
        </el-breadcrumb-item>
      </el-breadcrumb>
    </div>
    
    <div class="right-menu">
      <!-- 刷新 -->
      <div class="right-menu-item" @click="refreshPage">
        <el-icon :size="18"><Refresh /></el-icon>
      </div>
      <!-- 全屏 -->
      <div class="right-menu-item" @click="toggleFullScreen">
        <el-icon :size="18">
          <FullScreen v-if="!isFullscreen" />
          <Aim v-else />
        </el-icon>
      </div>
      <!-- 用户下拉菜单 -->
      <el-dropdown trigger="click" @command="handleCommand" class="avatar-container">
        <div class="avatar-wrapper">
          <el-avatar :size="30" :src="userStore.avatar || defaultAvatar">
            {{ userStore.name?.charAt(0) }}
          </el-avatar>
          <span class="username">{{ userStore.name }}</span>
          <el-icon><CaretBottom /></el-icon>
        </div>
        <template #dropdown>
          <el-dropdown-menu>
            <router-link to="/">
              <el-dropdown-item>首页</el-dropdown-item>
            </router-link>
            <el-dropdown-item command="profile">个人中心</el-dropdown-item>
            <el-dropdown-item divided command="logout">退出登录</el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useAppStore } from '@/stores/app'
import { useUserStore } from '@/stores/user'
import { useTagsViewStore } from '@/stores/tagsView'
import { ElMessageBox } from 'element-plus'

const route = useRoute()
const router = useRouter()
const appStore = useAppStore()
const userStore = useUserStore()
const tagsViewStore = useTagsViewStore()

const defaultAvatar = 'https://cube.elemecdn.com/0/88/03b0d39583f48206768a7534e55bcpng.png'
const isFullscreen = ref(false)

const breadcrumbs = computed(() => {
  return route.matched.filter(item => item.meta?.title)
})

function toggleSidebar() {
  appStore.toggleSidebar()
}

function refreshPage() {
  tagsViewStore.delCachedView(route)
  const { fullPath } = route
  router.replace({ path: '/redirect' + fullPath })
}

function toggleFullScreen() {
  if (!document.fullscreenElement) {
    document.documentElement.requestFullscreen()
    isFullscreen.value = true
  } else {
    document.exitFullscreen()
    isFullscreen.value = false
  }
}

async function handleCommand(command: string) {
  if (command === 'logout') {
    ElMessageBox.confirm('确定要退出登录吗?', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(async () => {
      await userStore.logout()
      router.push('/login')
    })
  } else if (command === 'profile') {
    router.push('/user/profile')
  }
}
</script>

<style lang="scss" scoped>
.navbar {
  height: 50px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  background-color: #fff;
  box-shadow: 0 1px 4px rgba(0, 21, 41, 0.08);
  padding: 0 16px;

  .left-menu {
    display: flex;
    align-items: center;

    .hamburger-container {
      display: flex;
      align-items: center;
      justify-content: center;
      height: 50px;
      cursor: pointer;
      transition: background 0.3s;
      padding: 0 10px;
      margin-left: -16px;
      
      &:hover {
        background: rgba(0, 0, 0, 0.025);
      }
    }

    .breadcrumb {
      margin-left: 10px;
    }
  }

  .right-menu {
    display: flex;
    align-items: center;
    height: 100%;
    
    .right-menu-item {
      display: flex;
      align-items: center;
      justify-content: center;
      padding: 0 12px;
      height: 100%;
      cursor: pointer;
      transition: background 0.3s;
      color: #5a5e66;
      
      &:hover {
        background: rgba(0, 0, 0, 0.025);
      }
    }
    
    .avatar-container {
      height: 100%;
      
      .avatar-wrapper {
        display: flex;
        align-items: center;
        cursor: pointer;
        padding: 0 12px;
        height: 50px;
        transition: background 0.3s;

        &:hover {
          background: rgba(0, 0, 0, 0.025);
        }

        .username {
          margin: 0 8px;
          color: #5a5e66;
          font-size: 14px;
        }
      }
    }
  }
}
</style>
