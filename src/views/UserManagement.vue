<script setup>
import {
    Edit,
    Delete
} from '@element-plus/icons-vue'
import { ref } from 'vue'
const categorys = ref([
    /*{
        "id": 3,
        "categoryName": "美食",
        "categoryAlias": "my",
        "createTime": "2023-09-02 12:06:59",
        "updateTime": "2023-09-02 12:06:59"
    },
    {
        "id": 4,
        "categoryName": "娱乐",
        "categoryAlias": "yl",
        "createTime": "2023-09-02 12:08:16",
        "updateTime": "2023-09-02 12:08:16"
    },
    {
        "id": 5,
        "categoryName": "军事",
        "categoryAlias": "js",
        "createTime": "2023-09-02 12:08:33",
        "updateTime": "2023-09-02 12:08:33"
    } */
   {
        "id":1,
        userName:"Ella",
        email:"1234@567.com",
        state: "normal"
   },
   {
        "id":2,
        userName:"Bob",
        email:"1234@567.com",
        state: "banned"
   }
])

import { UserListService } from '@/api/user.js'
const getAllCategory = async () => {
    let result = await articleCategoryListService();
    categorys.value = result.data;
}
getAllCategory();
const dialogVisible = ref(false)


</script>
<template>
    <el-card class="page-container">
        <template #header>
            <div class="header">
                <span>User Management</span>
            </div>
        </template>
        <el-table :data="categorys" style="width: 100%">
            <el-table-column label="Id" width="100" type="index"> </el-table-column>
            <el-table-column label="UserName" prop="userName"></el-table-column>
            <el-table-column label="Email" prop="email"></el-table-column>
            <el-table-column label="State" prop="state"></el-table-column>
            <el-table-column label="option" width="100">
                <template #default="{ row }">
                    <el-link type="warning" v-if="row.state==='normal'">block</el-link>
                    <el-link type="success" v-else>unlock</el-link>
                    <el-link type="danger" @Click="dialogVisible = true">delete</el-link>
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
                    <el-button type="primary"> confirm </el-button>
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