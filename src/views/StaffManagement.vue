<script setup>
import {
    Edit,
    Delete,
    Lock,
    Unlock,
    CaretBottom,
    Refresh
} from '@element-plus/icons-vue'
import { ref } from 'vue'
import { ElMessageBox } from 'element-plus'
import { computed } from 'vue'
import { UploadFilled } from '@element-plus/icons-vue'
import { StaffListService } from '@/api/staff.js'
import { StaffSearchService } from '@/api/staff.js'
import { StaffBlockService } from '@/api/staff.js'
import { StaffUnlockService } from '@/api/staff.js'
import { StaffDeleteService } from '@/api/staff.js'
import { StaffStateService } from '@/api/staff.js'
import { StaffCreateService } from '@/api/staff.js'
import { UserServiceM } from '@/api/staff.js'
import { PageServiceM } from '@/api/staff.js'
import { OrderServiceM } from '@/api/staff.js'
import { DeviceServiceM } from '@/api/staff.js'
import { BatchCreateService } from '@/api/staff.js'
import { useTokenStore } from '@/stores/token.js'
import { ElMessage } from 'element-plus'
const dialogVisible = ref(false)
const dialogVisibleEdit = ref(false)
const dialogVisibleDelete = ref(false)
const deleterow = ref('')
const editrow = ref('')
const categorys = ref([])
const staffname = ref('')
const user_mamagement = ref()
const page_mamagement = ref()
const order_mamagement = ref()
const device_mamagement = ref()
const uploadRef = ref(null)
const uploadedFile = ref(null)
const currentPage = ref(1)
const pageSize = ref(10)
const paginatedData = computed(() => {
  const start = (currentPage.value - 1) * pageSize.value
  const end = start + pageSize.value
  return categorys.value.slice(start, end)
})

const StaffData = ref({
    id:'',
    name: '',
    password: '',
    userManagement: false,
    deviceManagement:false,
    orderManagement:false,
    pageManagement:false,
    state:true
})

const useStore = useTokenStore();
const userInfo = JSON.parse(useStore.token);
const resetStaffData = () => {
  StaffData.value = {
    id:'',
    name: '',
    password: '',
    userManagement: false,
    deviceManagement:false,
    orderManagement:false,
    pageManagement:false,
    state:true
  }
}
const getStaffCategory = async() => {
    try {
      
        const tokenStore = useTokenStore();
        
        let result = await StaffListService(userInfo.id);
        categorys.value = result;
        console.log(categorys.value)
    } catch (error) {
        console.error('Error fetching categories:', error); 
    }
}
getStaffCategory(userInfo.id);

const refreshList = async (row) => {
    getStaffCategory(userInfo.id)
}

const searchStaff = async() =>{
  try {
      
      const tokenStore = useTokenStore();
      let result = await StaffSearchService(userInfo.id,staffname);
      categorys.value = result;
      console.log("search result",categorys.value)
  } catch (error) {
      console.error('Error fetching categories:', error); 
  }
}

const staffblock = async(row) =>{
  try {
      const tokenStore = useTokenStore();
      let result = await StaffBlockService(userInfo.id,row.id);
      getStaffCategory(userInfo.id);
      ElMessage.success('Block success!');
      console.log("search result",categorys.value)
  } catch (error) {
      console.error('Error fetching categories:', error); 
  }
}

const staffunlock = async(row) =>{
  try {
      
      const tokenStore = useTokenStore();
      let result = await StaffUnlockService(userInfo.id,row.id);
      getStaffCategory(userInfo.id);
      ElMessage.success('Unlock success!');
      console.log("search result",categorys.value)
  } catch (error) {
      console.error('Error fetching categories:', error); 
  }
}

const formatState = (row) => {
  return row.state === false ? 'banned' : 'normal';
};

const searchStateT = async() =>{
  try {
      
      const tokenStore = useTokenStore();
      let result = await StaffStateService(userInfo.id,true);
      categorys.value = result;
      console.log("search result",categorys.value)
  } catch (error) {
      console.error('Error fetching categories:', error); 
  }
}
const searchStateF = async() =>{
  try {
      
      const tokenStore = useTokenStore();
      let result = await StaffStateService(userInfo.id,false);
      categorys.value = result;
      console.log("search result",categorys.value)
  } catch (error) {
      console.error('Error fetching categories:', error); 
  }
}

const authority = async(row) =>{
  editrow.value = row.id,
  user_mamagement.value = row.userManagement,
  page_mamagement.value = row.pageManagement,
  device_mamagement.value = row.deviceManagement,
  order_mamagement.value = row.orderManagement,
  console.log("行号：",row.id)
  console.log("sjk",row.userManagement)
  console.log("zhelu",user_mamagement.value)
  dialogVisibleEdit.value = true
}

const Changeauthority = async() =>{
  try {
      const tokenStore = useTokenStore();
      let result = await UserServiceM(userInfo.id,editrow.value,user_mamagement.value);
      let result1 = await PageServiceM(userInfo.id,editrow.value,page_mamagement.value);
      let result2 = await OrderServiceM(userInfo.id,editrow.value,order_mamagement.value);
      let result3 = await DeviceServiceM(userInfo.id,editrow.value,device_mamagement.value);
      getStaffCategory(userInfo.id);
      ElMessage.success('Change success!');
      dialogVisibleDelete.value = false;
      console.log("search result",categorys.value)
    } catch (error) {
        console.error('Error fetching categories:', error); // 捕获错误并打印
    }
  dialogVisibleEdit.value = false
}

const openDeleteDialog = (row) => {
  deleterow.value = row.id; 
  dialogVisibleDelete.value = true; 
};
const deleteStaff = async () => {
    try {
      const tokenStore = useTokenStore();
      let result = await StaffDeleteService(userInfo.id,deleterow.value);
      getStaffCategory(userInfo.id);
      ElMessage.success('Delete success!');
      dialogVisibleDelete.value = false;
      console.log("search result",categorys.value)
    } catch (error) {
        console.error('Error fetching categories:', error); // 捕获错误并打印
    }
}

const CreatStaff = async () => {
  try {
    let result = await StaffCreateService(userInfo.id,StaffData.value);
    console.log(" return:", result);
    console.log(result.data)

    dialogVisible.value = false;
    ElMessage.success('create success!');
    resetStaffData()
    getStaffCategory(userInfo.id);
  } catch (error) {
    console.error("Error:", error);
    ElMessage.error(error.message || 'try again');
  }
}

const beforeUpload = (file) => {
  const isTxt = file.type === 'text/plain';
  if (!isTxt) {
    ElMessage.error('Only .txt files are allowed');
  }
  return isTxt;
};
const handleFileChange = (file) => {
  uploadedFile.value = file.raw 
}
const handleExceed = () => {
  ElMessage.warning('Only one file is allowed!')
}
const handleUploadClick = async () => {
  if (!uploadedFile.value) {
    ElMessage.warning('Please select a file first.')
    return
  }
  try {
    let result = await BatchCreateService(userInfo.id, uploadedFile.value);
    console.log("result------"+result)
    ElMessage.success(result)
    uploadedFile.value = null
    uploadRef.value.clearFiles()
    getStaffCategory()
  } catch (err) {
    const errorMessage = err?.response?.data || err.message || 'Upload failed.'
    console.error('failed：', errorMessage)
    ElMessage.error(errorMessage)
  }
}

const closeCreate = () =>{
  dialogVisible.value = false
  resetStaffData()
}

</script>
<template>
    <el-card class="page-container">
        <template #header>
            <div class="header">
                <span>Staff Management</span>
                <div class="search-bar">
                <el-input v-model="staffname" style="width: 240px" placeholder="search staff by name" />
                <el-button type="primary" @Click="searchStaff()">search</el-button>
                <el-icon class="refresh-icon" @Click="refreshList()"><Refresh /></el-icon>
            </div>
                <div class="extra">
                    <el-button type="primary" @click="dialogVisible = true">Add a new staff</el-button>
                </div>
            </div>
        </template>
        <el-table :data="paginatedData" style="width: 100%">
            <el-table-column label="Id" prop="id" width="100"> </el-table-column>
            <el-table-column label="StaffName" prop="name"></el-table-column>
            <el-table-column prop="state" label="State" :formatter="formatState">
      <template #header>
        <el-dropdown>
        <span>State
          <el-icon>
            <CaretBottom />
          </el-icon>
        </span>
        <template #dropdown>
          <el-dropdown-menu>
              <el-dropdown-item @Click="searchStateT">normal</el-dropdown-item>
              <el-dropdown-item @Click="searchStateF">banned</el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>
      </template>
    </el-table-column>
    <el-table-column label="edit authority" width="100">
                <template #default="{ row }">
                    <el-button :icon="Edit" circle plain type="primary" @Click="authority(row)"></el-button>
                </template>
            </el-table-column>
            <el-table-column label="option" width="100">
                <template #default="{ row }">
                    <el-button :icon="Lock" circle plain type="primary" color="e7b662" v-if="row.state==true" @Click="staffblock(row)" #reference></el-button>
                    <el-button :icon="Unlock" circle plain type="primary" color="64937b" v-if="row.state==false" @Click="staffunlock(row)"></el-button>
                    <el-button :icon="Delete" circle plain type="danger" @Click="openDeleteDialog(row)"></el-button>
                </template>
            </el-table-column>
            <template #empty>
                <el-empty description="no data" />
            </template>
        </el-table>
        <el-pagination
  background
  layout="prev, pager, next"
  :total="categorys.length"
  :page-size="pageSize"
  v-model:current-page="currentPage"
  style="margin-top: 20px; text-align: right;"
/>
        <el-dialog v-model="dialogVisibleDelete" title="Delete Staff" width="30%">
            <el-form :model="categoryModel" :rules="rules" label-width="100px" style="padding-right: 30px">
            <div>are you sure to delete this?</div>
            </el-form>
            <template #footer>
                <span class="dialog-footer">
                    <el-button @click="dialogVisibleDelete = false">cancel</el-button>
                    <el-button type="primary" @Click="deleteStaff()"> confirm </el-button>
                </span>
            </template>
        </el-dialog>
    </el-card>
    <el-upload
    drag
    ref="uploadRef"
    :limit="1"
    :before-upload="beforeUpload"
    :on-change="handleFileChange"
    :on-exceed="handleExceed"
    :auto-upload = false
    accept=".txt"
  >
    <el-icon class="el-icon--upload"><upload-filled /></el-icon>
    <div class="el-upload__text">
      Drop file here or <em>click to upload</em>
    </div>
    <template #tip>
      <div class="el-upload__tip">
        you can only upload .txt file!
      </div>
      <el-button type="primary" @click="handleUploadClick()">Create staffs in batches</el-button>
        
    </template>
  </el-upload>

    <el-dialog v-model="dialogVisible" title="Add new staff" width="500"  @close="resetStaffData">
    <span>Create a new account</span>
      <el-input v-model="StaffData.id" placeholder="Please input StaffID"/>
      <el-input v-model="StaffData.name" placeholder="Please input StaffName"/>
      <el-input v-model="StaffData.password" type="password" placeholder="Please input password" show-password
      />
      select authority:
        <el-checkbox v-model="StaffData.userManagement">
          User Management
        </el-checkbox>
        <el-checkbox v-model="StaffData.orderManagement">
          Order Management
        </el-checkbox>
        <el-checkbox v-model="StaffData.deviceManagement">
          Device Management
        </el-checkbox>
        <el-checkbox v-model="StaffData.pageManagement">
          Page Management
        </el-checkbox>
    <template #footer>
      <div class="dialog-footer">
        <el-button @Click="closeCreate()">Cancel</el-button>
        <el-button type="primary" @click="CreatStaff()">
          Confirm
        </el-button>
      </div>
    </template>
  </el-dialog>
  <el-dialog v-model="dialogVisibleEdit" title="Edit Authority" width="500" >
    <span>choose authority</span>
        <el-checkbox v-model="user_mamagement" >User-management</el-checkbox>
        <el-checkbox v-model="page_mamagement" >Page-management</el-checkbox>
        <el-checkbox v-model="order_mamagement" >Order-management</el-checkbox>
        <el-checkbox v-model="device_mamagement">Device-management</el-checkbox>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogVisibleEdit = false">Cancel</el-button>
        <el-button type="primary" @click="Changeauthority()">
          Confirm
        </el-button>
      </div>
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
.el-dropdown {
  border: none !important;
  box-shadow: none !important;
}
.search-bar {
  display: flex;
  align-items: center;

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