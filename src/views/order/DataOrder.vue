<script setup>
import {
    Edit,
    Delete
} from '@element-plus/icons-vue'
import { ref } from 'vue'
const categorys = ref([
    {
        "id": "000001",
        "device_type": "mobile phone",
        "ownerId": "01",
        "fee": " ",
        "states": "unknown"
    },
    {
        "id": "000004",
        "device_type": "laptop",
        "ownerId": "01",
        "fee": "10",
        "states": "finished"
    },
    {
        "id": "000005",
        "device_type": "tablet",
        "ownerId": "03",
        "fee": "9",
        "states": "unfinished"
    }
])

const tableRowClassName = ({ row }) => {
  if (row.states === "unknown") {
    return "warning-row"; // 给 unknown 状态的行添加 class
  }
  return "";
};
</script>
<template>
    <el-card class="page-container">
        <template #header>
            <div class="header">
                <span>Data Order</span>
            </div>
        </template>
        <el-table :data="categorys" style="width: 100%" :row-class-name="tableRowClassName">
            <el-table-column label="order Id" width="100" type="index" prop="id"> </el-table-column>
            <el-table-column label="device type" prop="device_type"></el-table-column>
            <el-table-column label="ownerId" prop="ownerId"></el-table-column>
            <el-table-column label="fee" prop="fee"></el-table-column>
            <el-table-column label="states" prop="states"></el-table-column>
            <el-table-column label="option" width="100">
                <template #default="{ row }">
                    <el-button :icon="Edit" circle plain type="primary" ></el-button>
                    <el-button :icon="Delete" circle plain type="danger"></el-button>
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