<script setup>
import { useTokenStore } from '@/stores/token.js'
import {
    UserFilled,
    User,
    Notification,
    ShoppingCartFull,
    CreditCard,
    Files,
    DocumentAdd,
    TrendCharts,
    SwitchButton,
    CaretBottom
} from '@element-plus/icons-vue'
import avatar from '@/assets/default.png'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import StatisticManagement from './StatisticManagement.vue';
const router = useRouter()

const handleCommand = (command) => {
  if (command === 'setting') {
    router.push('/settings') 
  } else if (command === 'logout') {
    ElMessage.success('Logout successful')
    router.push('/login') 
  }
}
const useStore = useTokenStore();
const userInfo = JSON.parse(useStore.token);
console.log("User Information： ",userInfo)
</script>

<template>
    <el-container class="layout-container">
        <!-- left menu -->
        <el-aside width="220px">
            <div class="el-aside__logo"></div>
            <el-menu active-text-color="#ffd04b" background-color="#232323"  text-color="#fff"
                router>
                <el-menu-item index="/UserManagement" v-if="userInfo.userManagement">
                    <el-icon>
                        <UserFilled />
                    </el-icon>
                    <span>User Management</span>
                </el-menu-item>
                <el-menu-item index="/StaffManagement" v-if="userInfo.staffManagement">
                    <el-icon>
                        <User />
                    </el-icon>
                    <span>Staff Management</span>
                </el-menu-item>
                <el-sub-menu v-if="userInfo.orderManagement">
                    <template #title>
                        <el-icon><Notification /></el-icon>
                        <span>Order Management</span>
                    </template>
                    <el-menu-item index="/order/QROrder">
                        <el-icon><ShoppingCartFull /></el-icon>
                        <span>QR Order</span>
                    </el-menu-item>
                    <el-menu-item index="/order/DataOrder">
                        <el-icon><CreditCard /></el-icon>
                        <span>Data Order</span>
                    </el-menu-item>
                </el-sub-menu>
                <el-menu-item index="/ItemManagement" v-if="userInfo.deviceManagement">
                    <el-icon><Files /></el-icon>
                    <span>Device Management</span>
                </el-menu-item>
                <el-menu-item index="/PageManagement" v-if="userInfo.pageManagement">
                    <el-icon><DocumentAdd /></el-icon>
                    <span>Page Management</span>
                </el-menu-item>
                <el-menu-item index="/StatisticManagement" v-if="userInfo.statisticManagement">
                    <el-icon><TrendCharts /></el-icon>
                    <span>Statistic Management</span>
                </el-menu-item>
            </el-menu>
        </el-aside>
        <!-- 右侧主区域 -->
        <el-container>
            <!-- 头部区域 -->
            <el-header>
                <div>welcome to eWaste-staff system</div>
                <el-dropdown placement="bottom-end" @command="handleCommand">
                    <span class="el-dropdown__box">
                        <el-avatar :src="avatar" />
                        <el-icon>
                            <CaretBottom />
                        </el-icon>
                    </span>
                    <template #dropdown>
                        <el-dropdown-menu>
                            <el-dropdown-item command="setting" :icon="User" >setting</el-dropdown-item>
                            <el-dropdown-item command="logout" :icon="SwitchButton">logout</el-dropdown-item>
                        </el-dropdown-menu>
                    </template>
                </el-dropdown>
            </el-header>
            <!-- 中间区域 -->
            <el-main>
                <div style="width: 1290px; height: 570px;border: 1px solid red;">
                    
        <router-view></router-view>
    </div>
            </el-main>
            <!-- 底部区域 -->
            <el-footer>eWaste ©2025 Created by Team06</el-footer>
        </el-container>
    </el-container>
</template>

<style lang="scss" scoped>
.layout-container {
    height: 100vh;

    .el-aside {
        background-color: #232323;

        &__logo {
            height: 120px;
            background: url('@/assets/eWaste_slogan.png') no-repeat center / 150px auto;
        }

        .el-menu {
            border-right: none;
        }
    }

    .el-header {
        background-color: #fff;
        display: flex;
        align-items: center;
        justify-content: space-between;

        .el-dropdown__box {
            display: flex;
            align-items: center;

            .el-icon {
                color: #999;
                margin-left: 10px;
            }

            &:active,
            &:focus {
                outline: none;
            }
        }
    }

    .el-footer {
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 14px;
        color: #666;
    }
}
</style>