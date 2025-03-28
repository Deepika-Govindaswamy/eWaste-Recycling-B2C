<script setup>
import {
    Edit,
    Delete
} from '@element-plus/icons-vue'
import { ref } from 'vue'
import { ElMessageBox } from 'element-plus'
import { useTokenStore } from '@/stores/token.js'
import { DeviceListService } from '@/api/device.js'
import { DeviceDeleteService } from '@/api/device.js'
import { ElMessage } from 'element-plus'
const categorys = ref([])
const useStore = useTokenStore();
const userInfo = JSON.parse(useStore.token);
const dialogVisibleDelete = ref(false)
const deleterow = ref('')

const getDeviceCategory = async() => {
    try {
        let result = await DeviceListService(userInfo.id);
        categorys.value = result;
        console.log(categorys.value)
    } catch (error) {
        console.error('Error fetching categories:', error); 
    }
}
getDeviceCategory(userInfo.id);

const openDeleteDialog = (row) => {
  deleterow.value = row.id; 
  dialogVisibleDelete.value = true; 
};

const deleteDevice = async () => {
    try {
      const tokenStore = useTokenStore();
      let result = await DeviceDeleteService(userInfo.id,deleterow.value);
      getDeviceCategory(userInfo.id);
      ElMessage.success('Delete success!');
      dialogVisibleDelete.value = false;
      console.log("search result",categorys.value)
    } catch (error) {
        console.error('Error fetching categories:', error); // 捕获错误并打印
    }
}




</script>
<template>
    <el-card class="page-container">
        <template #header>
            <div class="header">
                <span>Item Management</span>
                <div class="extra">
                    <el-button type="primary">add a new kind of device</el-button>
                </div>
            </div>
        </template>
        <el-table :data="categorys" style="width: 100%">
            <el-table-column label="device ID" width="100" type="index"> </el-table-column>
            <el-table-column label="type" prop="id"></el-table-column>
            <el-table-column label="brand" prop="brand"></el-table-column>
            <el-table-column label="storage" prop="storage"></el-table-column>
            <el-table-column label="color" prop="color"></el-table-column>
            <el-table-column label="price" prop="price"></el-table-column>
            <el-table-column label="option" width="100">
                <template #default="{ row }">
                    <el-button :icon="Edit" circle plain type="primary" ></el-button>
                    <el-button :icon="Delete" circle plain type="danger" @Click="openDeleteDialog(row)"></el-button>
                </template>
            </el-table-column>
            <template #empty>
                <el-empty description="no data" />
            </template>
        </el-table>
        <el-dialog v-model="dialogVisibleDelete" title="Delete Device" width="30%">
            <el-form :model="categoryModel" :rules="rules" label-width="100px" style="padding-right: 30px">
            <div>are you sure to delete this?</div>
            </el-form>
            <template #footer>
                <span class="dialog-footer">
                    <el-button @click="dialogVisibleDelete = false">cancel</el-button>
                    <el-button type="primary" @Click="deleteDevice()"> confirm </el-button>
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