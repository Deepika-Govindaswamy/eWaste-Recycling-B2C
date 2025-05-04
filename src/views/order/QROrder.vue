<script setup>
import {
    Edit,
    Delete
} from '@element-plus/icons-vue'
import { ref } from 'vue'
import { useTokenStore } from '@/stores/token.js'
import { QROrderListService } from '@/api/order'
const categorys = ref([])
const useStore = useTokenStore();
const userInfo = JSON.parse(useStore.token);
const tableRowClassName = ({ row }) => {
  if (row.states === "unknown") {
    return "warning-row"; 
  }
  return "";
};
const activeName = ref('first')  
const handleClick = (tab) => {
  console.log('Tab clicked:', tab.paneName)
}
const getQRDeviceCategory = async() => {
    try {
        let result = await QROrderListService(userInfo.id);
        categorys.value = result;
        console.log(categorys.value,"aaaaaaaaaaaaaa")
    } catch (error) {
        console.error('Error fetching categories:', error); 
    }
}
getQRDeviceCategory(userInfo.id);
</script>
<template>
    <el-card class="page-container">
        <template #header>
            <div class="header">
                <span>Recycle Order</span>
            </div>
        </template>
        <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
    <el-tab-pane label="QR order" name="first"></el-tab-pane>
    <el-tab-pane label="Unkown order" name="second"></el-tab-pane>
  </el-tabs>
        <el-table :data="categorys" style="width: 100%" :row-class-name="tableRowClassName">
            <el-table-column label="order Id" width="100" type="index" prop="id"> </el-table-column>
            <el-table-column label="ownerId" prop="userId"></el-table-column>
            <el-table-column label="service type" prop="serviceType"></el-table-column>
            <el-table-column label="device type" prop="deviceType"></el-table-column>
            <el-table-column label="states" prop="orderState"></el-table-column>
            <el-table-column label="option" width="100">
                <template #default="{ row }">
                    <el-button :icon="Edit" circle plain type="primary" ></el-button>
                </template>
            </el-table-column>
            <template #empty>
                <el-empty description="no data" />
            </template>
        </el-table>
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
.warning-row {
  background-color: #ffcccc !important; /* 轻微的红色背景 */
}
</style>