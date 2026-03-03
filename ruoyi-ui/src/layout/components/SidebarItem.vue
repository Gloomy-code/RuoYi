<template>
  <template v-if="!item.meta?.hidden">
    <!-- 只有一个子菜单或无子菜单 -->
    <el-menu-item
      v-if="hasOneShowingChild(item) && (!onlyOneChild?.children || onlyOneChild?.noShowingChildren)"
      :index="resolvePath(onlyOneChild?.path || '')"
    >
      <el-icon v-if="onlyOneChild?.meta?.icon || item.meta?.icon">
        <component :is="onlyOneChild?.meta?.icon || item.meta?.icon" />
      </el-icon>
      <template #title>
        <span>{{ onlyOneChild?.meta?.title || item.meta?.title }}</span>
      </template>
    </el-menu-item>
    
    <!-- 有多个子菜单 -->
    <el-sub-menu v-else :index="resolvePath(item.path)">
      <template #title>
        <el-icon v-if="item.meta?.icon">
          <component :is="item.meta.icon" />
        </el-icon>
        <span>{{ item.meta?.title }}</span>
      </template>
      <sidebar-item
        v-for="child in item.children"
        :key="child.path"
        :item="child"
        :base-path="resolvePath(child.path)"
      />
    </el-sub-menu>
  </template>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import type { RouteRecordRaw } from 'vue-router'

interface Props {
  item: RouteRecordRaw
  basePath: string
}

const props = defineProps<Props>()

const onlyOneChild = ref<RouteRecordRaw | null>(null)

function hasOneShowingChild(parent: RouteRecordRaw): boolean {
  const showingChildren = (parent.children || []).filter(item => {
    if (item.meta?.hidden) {
      return false
    } else {
      onlyOneChild.value = item
      return true
    }
  })
  
  if (showingChildren.length === 1) {
    return true
  }
  
  if (showingChildren.length === 0) {
    onlyOneChild.value = { ...parent, path: '', noShowingChildren: true } as any
    return true
  }
  
  return false
}

function resolvePath(routePath: string): string {
  if (routePath.startsWith('/')) {
    return routePath
  }
  if (props.basePath.endsWith('/')) {
    return props.basePath + routePath
  }
  return props.basePath + '/' + routePath
}
</script>
