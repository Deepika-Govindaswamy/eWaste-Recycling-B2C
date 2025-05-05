<script setup>
import {
    Edit,
    Delete,
    Refresh
} from '@element-plus/icons-vue'
import { ref } from 'vue'
import { useTokenStore } from '@/stores/token.js'
import { RecycleOrderListService } from '@/api/order'
import { QRListService } from '@/api/order'
import { UnknownListService } from '@/api/order'
import { OrderReplyService } from '@/api/order'
import { DeviceCreateService } from '@/api/device.js'
import { QRSearchService } from '@/api/order'
import { UNSearchService } from '@/api/order'
import { ElMessage } from 'element-plus'
const categorys = ref([])
const useStore = useTokenStore();
const dialogVisibleEdit = ref(false);
const description = ref();
const orderNum = ref('');
const reply = ref('');
const dialogVisibleCreate = ref(false)
const userInfo = JSON.parse(useStore.token);
const tableRowClassName = ({ row }) => {
  if (row.states === "unknown") {
    return "warning-row"; 
  }
  return "";
};
const searchNum = ref()
const search = ref()
const DeviceData = ref({
    id:'',
    type: '',
    brand: '',
    name:'',
    storage:'',
    color:'',
    price:''
})
const resetDeviceData = () => {
  DeviceData.value = {
    id: '',
    type: '',
    brand: '',
    name: '',
    storage: '',
    color: '',
    price: ''
  }
}
const value = ref()
const options = [
  {
    value: 'QR',
    label: 'QR order',
  },
  {
    value: 'Unknown',
    label: 'Unknown',
  }
]

const searchOrder = async() =>{
  try {
      
      const tokenStore = useTokenStore();
      searchNum.value = search.value
      if(value.value == 'QR'){let result = await QRSearchService(searchNum.value); categorys.value = [result];}
      else if(value.value == 'Unknown'){ let result = await UNSearchService(searchNum.value); categorys.value = [result]; }
  } catch (error) {
      console.error('Error fetching categories:', error); 
  }
}

const activeName = ref('second')  
const handleClick = (tab) => {
  getAllOrderCategory()
}
const resetReplyData = () =>{
    reply.value = ''
}
const getAllOrderCategory = async() => {
    try {
        if(activeName.value==='first'){
            let result = await RecycleOrderListService();
            categorys.value = result;
            console.log(categorys.value,"aaaaaaaaaaaaaa")
        }
        else if(activeName.value==='second'){
            let result = await QRListService();
            categorys.value = result;
            console.log(categorys.value,"bbbbbbb")
        }
        else if(activeName.value==='third'){
            let result = await UnknownListService();
            categorys.value = result;
            console.log(categorys.value,"cccccc")
        }

    } catch (error) {
        console.error('Error fetching categories:', error); 
    }
}

const open = (row) => {
  description.value = row.description; 
  orderNum.value = row.orderNumber;
  dialogVisibleEdit.value = true; 
};
const close = (row) => {
  description.value = ''; 
  orderNum.value = '';
  dialogVisibleEdit.value = false; 
};


const openCreateDialog = () => {
  dialogVisibleCreate.value = true; 
};

const createDevice = async () => {
  try {
    let result = await DeviceCreateService(userInfo.id,DeviceData.value);
    dialogVisibleCreate.value = false;
    ElMessage.success('create success!');
    resetDeviceData()
  } catch (error) {
    console.error("Error:", error);
    //ElMessage.error(error.message || 'try again');
  }
}

const closeDialog = () =>{
  dialogVisibleCreate.value = false;
  resetDeviceData();
 }


const replyOrder = async () => {
  try {
    console.log(orderNum,reply.value,"输入的")
    let result = await OrderReplyService(orderNum.value,reply.value);
    console.log(result,"=======这里")

    dialogVisibleEdit.value = false;
    description.value = ''; 
  orderNum.value = '';
    ElMessage.success('edit success!');
    getAllOrderCategory();
  } catch (error) {
    console.error("Error:", error);
    //ElMessage.error(error.message || 'try again');
  }
}

const refreshList = ()=>{
    getAllOrderCategory()
}
getAllOrderCategory();
</script>
<template>
    <el-card class="page-container">
        <template #header>
            <div class="header">
                <span>Recycle Order</span>
                <div class="search-bar">
                <el-select v-model="value" placeholder="Search in" style="width: 140px">
      <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
    </el-select>
                <el-input v-model="search" style="width: 240px" placeholder="input order number" />
                <el-button type="primary" @Click="searchOrder()">search</el-button>
                <el-icon class="refresh-icon" @Click="refreshList()"><Refresh /></el-icon>
                </div>
            </div>
        </template>
        <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
    <el-tab-pane label="QR order" name="second"></el-tab-pane>
    <el-tab-pane label="Unkown order" name="third"></el-tab-pane>
  </el-tabs>
        <el-table :data="categorys" style="width: 100%" :row-class-name="tableRowClassName">
            <el-table-column label="Orde Id" width="100"  prop="id"> </el-table-column>
            <el-table-column label="Owner number" prop="orderNumber"></el-table-column>
            <el-table-column label="Service type" prop="serviceType"></el-table-column>
            <el-table-column label="deviceClassification" prop="deviceClassification"></el-table-column>
            <el-table-column label="Status" prop="status"></el-table-column>
            <el-table-column label="Price" prop="price"></el-table-column>
            <el-table-column label="Discraption" prop="description"></el-table-column>
            <el-table-column label="create time" prop="createdAt"></el-table-column>
            <el-table-column label="option" width="100" v-if="activeName ==='third'">
                <template #default="{ row }">
                    <el-button :icon="Edit" circle plain type="primary" @Click="open(row)"></el-button>
                </template>
            </el-table-column>
            <template #empty>
                <el-empty description="no data" />
            </template>
        </el-table>
    </el-card>
    <el-dialog v-model="dialogVisibleEdit" title="Reply Order" width="30%" @close="resetReplyData">
            <el-form :model="categoryModel" :rules="rules" label-width="100px" style="padding-right: 30px">
                <el-form-item label="description:" >
                <el-input v-model="description " />
                </el-form-item>
                <el-form-item label="reply:" >
                <el-input v-model="reply" />
                </el-form-item>
            </el-form>
            <template #footer>
                <span class="dialog-footer">
                    <el-button @Click="close()">cancel</el-button>
                    <el-button type="success" @Click="openCreateDialog()"> add new device </el-button>
                    <el-button type="primary" @Click="replyOrder()"> confirm </el-button>
                </span>
            </template>
        </el-dialog>
        <el-dialog v-model="dialogVisibleCreate" title="Create Device" width="30%"  @close="resetDeviceData">
            <el-form :model="categoryModel" :rules="rules" label-position="left" label-width="100px" style="padding-right: 30px">
                <el-form-item label="type:" class="tight-item"/>
                <el-input v-model="DeviceData.type" />
                <el-form-item label="brand:" class="tight-item"/>
                <el-input v-model="DeviceData.brand" />
                <el-form-item label="name:" class="tight-item"/>
                <el-input v-model="DeviceData.name" />
                <el-form-item label="storange:" class="tight-item"/>
                <el-input v-model="DeviceData.storage" />
                <el-form-item label="color:" class="tight-item"/>
                <el-input v-model="DeviceData.color" />
                <el-form-item label="price:" class="tight-item"/>
                <el-input v-model="DeviceData.price" />
            </el-form>
            <template #footer>
                <span class="dialog-footer">
                    <el-button @Click="closeDialog()">cancel</el-button>
                    <el-button type="primary" @Click="createDevice()"> confirm </el-button>
                </span>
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
  background-color: #ffcccc !important; /* 轻微的红色背景 */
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
.tight-item {
  margin-bottom: 1px; 
}

.tight-item .el-form-item__label {
  margin-bottom: 1px; /* 默认是 8px，减小它让 label 更贴近 input */
}
</style>