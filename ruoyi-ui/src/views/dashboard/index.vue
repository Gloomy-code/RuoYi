<template>
  <div class="dashboard-container">
    <!-- 统计卡片 -->
    <el-row :gutter="16">
      <el-col :sm="12" :lg="6">
        <div class="stat-card" style="background: linear-gradient(to right, #1890ff, #36cfc9)">
          <div class="stat-icon">
            <el-icon :size="50"><User /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-number">{{ userCount }}</div>
            <div class="stat-label">用户总数</div>
          </div>
        </div>
      </el-col>
      <el-col :sm="12" :lg="6">
        <div class="stat-card" style="background: linear-gradient(to right, #52c41a, #95de64)">
          <div class="stat-icon">
            <el-icon :size="50"><Document /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-number">{{ menuCount }}</div>
            <div class="stat-label">菜单数量</div>
          </div>
        </div>
      </el-col>
      <el-col :sm="12" :lg="6">
        <div class="stat-card" style="background: linear-gradient(to right, #faad14, #ffc53d)">
          <div class="stat-icon">
            <el-icon :size="50"><UserFilled /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-number">{{ roleCount }}</div>
            <div class="stat-label">角色数量</div>
          </div>
        </div>
      </el-col>
      <el-col :sm="12" :lg="6">
        <div class="stat-card" style="background: linear-gradient(to right, #f5222d, #ff7875)">
          <div class="stat-icon">
            <el-icon :size="50"><OfficeBuilding /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-number">{{ deptCount }}</div>
            <div class="stat-label">部门数量</div>
          </div>
        </div>
      </el-col>
    </el-row>

    <el-row :gutter="16" style="margin-top: 16px">
      <!-- 系统简介 -->
      <el-col :lg="16" :md="24">
        <el-card shadow="hover" class="box-card">
          <template #header>
            <div class="card-header">
              <span>系统简介</span>
            </div>
          </template>
          <div class="system-intro">
            <el-row>
              <el-col :span="24">
                <h2>
                  <el-icon color="#409EFF" style="vertical-align: middle;"><Promotion /></el-icon>
                  RuoYi-Vue 若依前后端分离管理系统
                </h2>
                <p>基于 SpringBoot、Spring Security、JWT、Vue3 & Element Plus 的前后端分离权限管理系统</p>
                <el-divider />
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :sm="12">
                <h4><el-icon><Monitor /></el-icon> 前端技术</h4>
                <ul class="tech-list">
                  <li><el-tag type="primary">Vue 3.4</el-tag> 渐进式JavaScript框架</li>
                  <li><el-tag type="primary">Vite 5</el-tag> 下一代前端构建工具</li>
                  <li><el-tag type="primary">Element Plus</el-tag> 基于Vue3的组件库</li>
                  <li><el-tag type="primary">TypeScript</el-tag> JavaScript的超集</li>
                  <li><el-tag type="primary">Pinia</el-tag> Vue状态管理工具</li>
                </ul>
              </el-col>
              <el-col :sm="12">
                <h4><el-icon><Platform /></el-icon> 后端技术</h4>
                <ul class="tech-list">
                  <li><el-tag type="success">Spring Boot 3.2</el-tag> 应用开发框架</li>
                  <li><el-tag type="success">Spring Security</el-tag> 安全框架</li>
                  <li><el-tag type="success">JWT</el-tag> 无状态认证</li>
                  <li><el-tag type="success">MyBatis-Plus</el-tag> 持久层框架</li>
                  <li><el-tag type="success">MySQL 8.0</el-tag> 关系型数据库</li>
                </ul>
              </el-col>
            </el-row>
          </div>
        </el-card>
      </el-col>
      
      <!-- 快捷操作 -->
      <el-col :lg="8" :md="24">
        <el-card shadow="hover" class="box-card">
          <template #header>
            <div class="card-header">
              <span>快捷入口</span>
            </div>
          </template>
          <div class="quick-nav">
            <router-link to="/system/user" class="quick-nav-item">
              <el-icon :size="24" color="#1890ff"><User /></el-icon>
              <span>用户管理</span>
            </router-link>
            <router-link to="/system/role" class="quick-nav-item">
              <el-icon :size="24" color="#52c41a"><UserFilled /></el-icon>
              <span>角色管理</span>
            </router-link>
            <router-link to="/system/menu" class="quick-nav-item">
              <el-icon :size="24" color="#faad14"><Menu /></el-icon>
              <span>菜单管理</span>
            </router-link>
            <router-link to="/system/dept" class="quick-nav-item">
              <el-icon :size="24" color="#f5222d"><OfficeBuilding /></el-icon>
              <span>部门管理</span>
            </router-link>
          </div>
        </el-card>
        
        <el-card shadow="hover" class="box-card" style="margin-top: 16px">
          <template #header>
            <div class="card-header">
              <span>版本信息</span>
            </div>
          </template>
          <el-descriptions :column="1" border size="small">
            <el-descriptions-item label="版本号">v1.0.0</el-descriptions-item>
            <el-descriptions-item label="构建时间">2024-01-01</el-descriptions-item>
            <el-descriptions-item label="当前用户">{{ userStore.name }}</el-descriptions-item>
          </el-descriptions>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { useUserStore } from '@/stores/user'

const userStore = useUserStore()

const userCount = ref(1024)
const menuCount = ref(128)
const roleCount = ref(32)
const deptCount = ref(16)
</script>

<style lang="scss" scoped>
.dashboard-container {
  .stat-card {
    display: flex;
    align-items: center;
    padding: 20px;
    border-radius: 8px;
    color: #fff;
    margin-bottom: 16px;
    
    .stat-icon {
      margin-right: 20px;
      opacity: 0.8;
    }
    
    .stat-info {
      .stat-number {
        font-size: 28px;
        font-weight: bold;
        line-height: 1.2;
      }
      
      .stat-label {
        font-size: 14px;
        opacity: 0.8;
        margin-top: 4px;
      }
    }
  }
  
  .box-card {
    .card-header {
      font-weight: 600;
    }
  }
  
  .system-intro {
    h2 {
      margin-bottom: 16px;
      color: #303133;
      font-size: 18px;
    }
    
    p {
      color: #606266;
      line-height: 1.8;
      margin-bottom: 0;
    }
    
    h4 {
      color: #303133;
      margin-bottom: 12px;
      display: flex;
      align-items: center;
      gap: 8px;
    }
    
    .tech-list {
      list-style: none;
      padding: 0;
      margin: 0;
      
      li {
        padding: 8px 0;
        color: #606266;
        display: flex;
        align-items: center;
        gap: 8px;
        border-bottom: 1px dashed #ebeef5;
        
        &:last-child {
          border-bottom: none;
        }
      }
    }
  }
  
  .quick-nav {
    display: grid;
    grid-template-columns: repeat(2, 1fr);
    gap: 16px;
    
    .quick-nav-item {
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      padding: 20px 10px;
      background: #f5f7fa;
      border-radius: 8px;
      text-decoration: none;
      transition: all 0.3s;
      
      &:hover {
        background: #ecf5ff;
        transform: translateY(-2px);
      }
      
      span {
        margin-top: 8px;
        color: #606266;
        font-size: 14px;
      }
    }
  }
}
</style>
