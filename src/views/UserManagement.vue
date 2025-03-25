<script setup>
import {
    Edit,
    Delete
} from '@element-plus/icons-vue'
import { ref } from 'vue'
import { useTokenStore } from '@/stores/token.js'
const categorys = ref([])

import { UserListService } from '@/api/user.js'
import { UserBanService } from '@/api/user.js'
import { UserUnbanService } from '@/api/user.js'
import { UserDeleteService } from '@/api/user.js'
const getAllCategory = async () => {
    try {
        const tokenStore = useTokenStore();
        let result = await UserListService();
        console.log('API Response:', result); // 打印 API 返回的数据
        console.log('Token:', tokenStore.token);
        categorys.value = result;
        console.log(categorys.value)
    } catch (error) {
        console.error('Error fetching categories:', error); // 捕获错误并打印
    }
}
getAllCategory();
const block = async (row) => {
    try {
        console.log(row.deviceOwnerId)
        const tokenStore = useTokenStore();
        let result = await UserBanService(row.deviceOwnerId);
        categorys.value = categorys.value.filter(item => item.deviceOwnerId !== deletrow.value.deviceOwnerId);
        console.log('API Response:', result); // 打印 API 返回的数据
        console.log('Token:', tokenStore.token);
        console.log(categorys.value)
    } catch (error) {
        console.error('Error fetching categories:', error); // 捕获错误并打印
    }
}
const unblock = async (row) => {
    try {
        console.log(row.deviceOwnerId)
        const tokenStore = useTokenStore();
        let result = await UserUnbanService(row.deviceOwnerId);
        categorys.value = categorys.value.filter(item => item.deviceOwnerId !== deletrow.value.deviceOwnerId);
        console.log('API Response:', result); // 打印 API 返回的数据
        console.log('Token:', tokenStore.token);
        console.log(categorys.value)
    } catch (error) {
        console.error('Error fetching categories:', error); // 捕获错误并打印
    }
}
const dialogVisible = ref(false)
const deletrow = ref(null)

const openDeleteDialog = (row) => {
  deletrow.value = row; // 存储整行数据，而不是 id
  dialogVisible.value = true; // 显示弹窗
};

const deleteUser = async () => {
    try {
        const tokenStore = useTokenStore();
        let result = await UserDeleteService(deletrow.value.deviceOwnerId);
        console.log('API Response:', result); // 打印 API 返回的数据
        console.log('Token:', tokenStore.token);
        console.log(categorys.value)
        categorys.value = categorys.value.filter(item => item.deviceOwnerId !== deletrow.value.deviceOwnerId);
        dialogVisible.value = false;
        deletrow.value = null;
    } catch (error) {
        console.error('Error fetching categories:', error); // 捕获错误并打印
    }
}


</script>
<template>
    <el-card class="page-container">
        <template #header>
            <div class="header">
                <span>User Management</span>
            </div>
        </template>
        <el-table :data="categorys" style="width: 100%">
            <el-table-column label="deviceOwnerId" prop="deviceOwnerId" width="100"> </el-table-column>
            <el-table-column label="UserName" prop="username"></el-table-column>
            <el-table-column label="Email" prop="email"></el-table-column>
            <el-table-column label="State" prop="state"></el-table-column>
            <el-table-column label="option" width="100">
                <template #default="{ row }">
                    <el-link type="warning" v-if="row.state===true" @Click="block(row)">block</el-link>
                    <el-link type="success" v-else @Click="unblock(row)">unlock</el-link>
                    <el-link type="danger" @Click="openDeleteDialog(row)">delete</el-link>
                </template>
            </el-table-column>
            <template #empty>
                <el-empty description="no data" />
            </template>
        </el-table>
<!--Delete dialog-->
        <el-dialog v-model="dialogVisible" title="Delete User" width="30%">
            <el-form :model="categoryModel" :rules="rules" label-width="100px" style="padding-right: 30px">
            <div>are you sure to delete this?</div>
            </el-form>
            <template #footer>
                <span class="dialog-footer">
                    <el-button @click="dialogVisible = false">cancel</el-button>
                    <el-button type="primary" @Click="deleteUser()"> confirm </el-button>
                </span>
            </template>
        </el-dialog>
    </el-card>
</template>

<style lang="scss" scoped>
.page-container {
    min-height: 100%;
    box-sizing: border-box;

    .header {
        display: flex;
        align-items: center;
        justify-content: space-between;
    }
}
</style>