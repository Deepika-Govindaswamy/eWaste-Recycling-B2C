<script setup>
import {
    Edit,
    Delete,
    Refresh
} from '@element-plus/icons-vue'
import { ref,computed } from 'vue'
import { useTokenStore } from '@/stores/token.js'
import { DataOrderListService } from '@/api/order'
import { DataSearchService } from '@/api/order'
const categorys = ref([])
const useStore = useTokenStore();
const OrderNumber = ref('')
const userInfo = JSON.parse(useStore.token);

const dialogVisible = ref(false)
const selectedOrder = ref(null)

const currentPage = ref(1)
const pageSize = ref(10)
const paginatedData = computed(() => {
  const start = (currentPage.value - 1) * pageSize.value
  const end = start + pageSize.value
  return categorys.value.slice(start, end)
})

const handleRowClick = (row) => {
  selectedOrder.value = row
  dialogVisible.value = true
}

const getOrderCategory = async() => {
    try {
        let result = await DataOrderListService();
        categorys.value = result;
        console.log(categorys.value,"aaaaaaaaaaaaaa")
    } catch (error) {
        console.error('Error fetching categories:', error); 
    }
}

const searchOrder = async() =>{
  try {
      
      let result = await DataSearchService(OrderNumber.value);
      console.log("API full response", result);
      categorys.value = [result];
      console.log("data:::",result.data)
      console.log("search result",categorys.value)
  } catch (error) {
      console.error('Error fetching categories:', error); 
  }
}

const refreshList = ()=>{
    getOrderCategory()
}

getOrderCategory();
</script>
<template>
    <el-card class="page-container">
        <template #header>
            <div class="header">
                <span>Data Order----Data Retrieval Order</span>
                <div class="search-bar">
                <el-input v-model="OrderNumber" style="width: 240px" placeholder="search order by order number" />
                <el-button type="primary" @Click="searchOrder()">search</el-button>
                <el-icon class="refresh-icon" @Click="refreshList()"><Refresh /></el-icon>
            </div>
            </div>
        </template>
    
        <el-table :data="categorys" style="width: 100%" :row-class-name="tableRowClassName" @row-click="handleRowClick">
            <el-table-column label="Id" width="100" type="index" prop="id"> </el-table-column>
            <el-table-column label="Order Number" prop="orderNumber"></el-table-column>
            <el-table-column label="Service Type" prop="serviceType"></el-table-column>
            <el-table-column label="Order Type" prop="orderType"></el-table-column>
            <el-table-column label="Status" prop="status"></el-table-column>
            <el-table-column label="Price" prop="price"></el-table-column>
            <el-table-column label="Create Time" prop="createdTime"></el-table-column>
            <template #empty>
                <el-empty description="no data" />
            </template>
        </el-table>
        <el-pagination background layout="prev, pager, next" :total="categorys.length" :page-size="pageSize" v-model:current-page="currentPage" style="margin-top: 20px; text-align: right;"/>
    </el-card>

    <el-dialog
    v-model="dialogVisible"
    title="Order Details"
    width="40%"
    @close="selectedOrder = null"
  >
    <div v-if="selectedOrder ">
      <p><strong>Id:</strong> {{ selectedOrder.id }}</p>
      <p><strong>DeviceId:</strong> {{ selectedOrder.id }}</p>
      <p><strong>Order Number:</strong> {{ selectedOrder.orderNumber }}</p>
      <p><strong>DeviceOwner Id:</strong> {{ selectedOrder.deviceOwnerId }}</p>
      <p><strong>Service Type:</strong> {{ selectedOrder.serviceType }}</p>
      <p><strong>Order Type:</strong> {{ selectedOrder.orderType }}</p>
      <p><strong>Status:</strong> {{ selectedOrder.status }}</p>
      <p><strong>Price:</strong> {{ selectedOrder.price }}</p>
      <p><strong>Created Time:</strong> {{ selectedOrder.createdTime }}</p>
      <p><strong>Device Name:</strong> {{ selectedOrder.deviceName }}</p>
      <p><strong>Data Type:</strong> {{ selectedOrder.dataType }}</p>
      <p><strong>Data Size:</strong> {{ selectedOrder.dataSize }}</p>
      <p><strong>Storage Duration:</strong> {{ selectedOrder.storageDuration }}</p>
    </div>
    <template #footer>
      <el-button @click="dialogVisible = false">Close</el-button>
    </template>
  </el-dialog>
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
  background-color: #ffcccc !important;
}
.search-bar {
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto;
  .refresh-icon {
    font-size: 24px; 
    margin-left: 16px; 
    cursor: pointer;
    color: #409EFF;
    transition: transform 0.2s;

    &:hover {
      transform: rotate(90deg); 
    }
  }
}
</style>