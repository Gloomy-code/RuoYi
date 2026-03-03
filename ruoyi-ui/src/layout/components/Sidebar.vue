<template>
  <div class="sidebar">
    <div class="logo-container" :class="{ collapse: isCollapse }">
      <router-link to="/" class="logo-link">
        <img src="@/assets/logo.svg" alt="logo" class="logo-img" />
        <h1 v-show="!isCollapse" class="logo-title">若依管理系统</h1>
      </router-link>
    </div>
    <el-scrollbar wrap-class="scrollbar-wrapper">
      <el-menu
        :default-active="activeMenu"
        :collapse="isCollapse"
        :unique-opened="true"
        :collapse-transition="false"
        mode="vertical"
        class="sidebar-menu"
      >
        <sidebar-item
          v-for="route in routes"
          :key="route.path"
          :item="route"
          :base-path="route.path"
        />
      </el-menu>
    </el-scrollbar>
  </div>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import { useAppStore } from '@/stores/app'
import { constantRoutes } from '@/router'
import SidebarItem from './SidebarItem.vue'

const route = useRoute()
const appStore = useAppStore()

const isCollapse = computed(() => !appStore.sidebar.opened)
const routes = computed(() => constantRoutes.filter(r => !r.meta?.hidden))
const activeMenu = computed(() => route.path)
</script>

<style lang="scss" scoped>
.sidebar {
  height: 100%;
  display: flex;
  flex-direction: column;
  background-color: #304156;

  .logo-container {
    height: 50px;
    display: flex;
    align-items: center;
    background-color: #2b2f3a;
    overflow: hidden;

    &.collapse {
      justify-content: center;
      .logo-link {
        padding: 0;
      }
    }

    .logo-link {
      display: flex;
      align-items: center;
      padding: 0 20px;
      text-decoration: none;

      .logo-img {
        width: 32px;
        height: 32px;
        flex-shrink: 0;
      }

      .logo-title {
        color: #fff;
        font-size: 14px;
        font-weight: 600;
        margin-left: 12px;
        white-space: nowrap;
        overflow: hidden;
      }
    }
  }

  .sidebar-menu {
    border: none;
    background-color: transparent;
    
    :deep(.el-menu-item) {
      color: #bfcbd9;
      background-color: transparent;
      
      &:hover {
        background-color: #263445;
      }
      
      &.is-active {
        color: #409EFF;
        background-color: #263445;
      }
    }
    
    :deep(.el-sub-menu__title) {
      color: #bfcbd9;
      background-color: transparent;
      
      &:hover {
        background-color: #263445;
      }
    }
    
    :deep(.el-sub-menu .el-menu) {
      background-color: #1f2d3d;
    }
    
    :deep(.el-sub-menu .el-menu-item) {
      background-color: #1f2d3d;
      
      &:hover {
        background-color: #263445;
      }
    }
  }
}
</style>
