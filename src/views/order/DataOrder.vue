<script setup>
import {
    Edit,
    Delete,
    Refresh
} from '@element-plus/icons-vue'
import { ref } from 'vue'
import { useTokenStore } from '@/stores/token.js'
import { DataOrderListService } from '@/api/order'
import { DataSearchService } from '@/api/order'
const categorys = ref([])
const useStore = useTokenStore();
const OrderNumber = ref('')
const userInfo = JSON.parse(useStore.token);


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
    
        <el-table :data="categorys" style="width: 100%" :row-class-name="tableRowClassName">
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