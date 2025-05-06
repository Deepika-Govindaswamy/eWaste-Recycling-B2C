<script setup>
import {
    Edit,
    Delete,
    Refresh
} from '@element-plus/icons-vue'
import { ref,computed} from 'vue'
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
const dialogVisible = ref(false)
const selectedOrder = ref(null)
const userInfo = JSON.parse(useStore.token);
const deleterow = ref('')

const currentPage = ref(1)
const pageSize = ref(10)
const paginatedData = computed(() => {
  const start = (currentPage.value - 1) * pageSize.value
  const end = start + pageSize.value
  return categorys.value.slice(start, end)
})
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

const handleRowClick = (row) => {
  selectedOrder.value = row
  dialogVisible.value = true
}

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
  reply.value = row.replyText;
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
        <el-table :data="categorys" style="width: 100%" :row-class-name="tableRowClassName" @row-click="handleRowClick">
            <el-table-column label="Id" width="100"  prop="id"> </el-table-column>
            <el-table-column label="Owner number" prop="orderNumber"></el-table-column>
            <el-table-column label="Service type" prop="serviceType" v-if="activeName ==='second'"></el-table-column>
            <el-table-column label="Classification" prop="deviceClassification"></el-table-column>
            <el-table-column label="Status" prop="status"></el-table-column>
            <el-table-column label="Price" prop="price" v-if="activeName==='second'"></el-table-column>
            <el-table-column label="Discraption" prop="description" v-if="activeName ==='third'"></el-table-column>
            <el-table-column label="Reply" prop="replyText" v-if="activeName ==='third'"></el-table-column>
            <el-table-column label="create time" prop="createdAt"></el-table-column>
            <el-table-column label="option" width="100" v-if="activeName ==='third'">
                <template #default="{ row }">
                    <el-button :icon="Edit" circle plain type="primary" @Click="open(row)" @click.stop="open(row)"></el-button>
                </template>
            </el-table-column>
            <template #empty>
                <el-empty description="no data" />
            </template>
        </el-table>
        <el-pagination background layout="prev, pager, next" :total="categorys.length" :page-size="pageSize" v-model:current-page="currentPage" style="margin-top: 20px; text-align: right;"/>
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
        <el-dialog
    v-model="dialogVisible"
    title="Order Details"
    width="40%"
    @close="selectedOrder = null"
  >
    <div v-if="selectedOrder">
      <template v-if="activeName === 'third'">
      <p><strong>ID:</strong> {{ selectedOrder.id }}</p>
      <p><strong>Owner Number:</strong> {{ selectedOrder.orderNumber }}</p>
      <p><strong>Classification:</strong> {{ selectedOrder.deviceClassification }}</p>
      <p><strong>Status:</strong> {{ selectedOrder.status }}</p>
      <p><strong>Description:</strong> {{ selectedOrder.description }}</p>
      <p><strong>Reply:</strong> {{ selectedOrder.replyText }}</p>
      <p><strong>Created At:</strong> {{ selectedOrder.createdAt }}</p>
      </template>
      <template v-if="activeName === 'second'">
      <p><strong>Id:</strong> {{ selectedOrder.id }}</p>
      <p><strong>DeviceId:</strong> {{ selectedOrder.id }}</p>
      <p><strong>Order Number:</strong> {{ selectedOrder.orderNumber }}</p>
      <p><strong>DeviceOwner Id:</strong> {{ selectedOrder.deviceOwnerId }}</p>
      <p><strong>Service Type:</strong> {{ selectedOrder.serviceType }}</p>
      <p><strong>Device Classification:</strong> {{ selectedOrder.deviceClassification }}</p>
      <p><strong>Status:</strong> {{ selectedOrder.status }}</p>
      <p><strong>Price:</strong> {{ selectedOrder.price }}</p>
      <p><strong>Created Time:</strong> {{ selectedOrder.createdAt }}</p>
      <p><strong>Device Name:</strong> {{ selectedOrder.deviceName }}</p>
      <p><strong>Device Type:</strong> {{ selectedOrder.deviceType }}</p>
      <p><strong>Device Brand:</strong> {{ selectedOrder.deviceBrand }}</p>
      <p><strong>Device Storage</strong> {{ selectedOrder.deviceStorageCapacity }}</p>
      <p><strong>Device Color</strong> {{ selectedOrder.deviceColor }}</p>
      <p><strong>Device Grade</strong> {{ selectedOrder.deviceGrade }}</p>
      <p><strong>Device Feature</strong> {{ selectedOrder.deviceFeature }}</p>
      </template>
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
.tight-item {
  margin-bottom: 1px; 
}

.tight-item .el-form-item__label {
  margin-bottom: 1px; 
}
</style>