<script setup>
import {
    Edit,
    Delete,
    Refresh
} from '@element-plus/icons-vue'
import { ref ,computed } from 'vue'
import { ElMessageBox } from 'element-plus'
import { UploadFilled } from '@element-plus/icons-vue'
import { useTokenStore } from '@/stores/token.js'
import { DeviceListService } from '@/api/device.js'
import { DeviceDeleteService } from '@/api/device.js'
import { DeviceCreateService } from '@/api/device.js'
import { UpdateType } from '@/api/device'
import { UpdateStorage } from '@/api/device'
import { UpdatePrice } from '@/api/device'
import { UpdateName } from '@/api/device'
import { UpdateColor } from '@/api/device'
import { UpdateBrand } from '@/api/device'
import { BatchDeviceCreateService } from '@/api/device.js'
import { DeviceSearchService } from '@/api/device.js'
import { ElMessage } from 'element-plus'
const categorys = ref([])
const useStore = useTokenStore();
const userInfo = JSON.parse(useStore.token);
const dialogVisibleDelete = ref(false)
const dialogVisibleCreate = ref(false)
const dialogVisibleEdit = ref(false)
const deviceId = ref()
const type = ref()
const storage = ref()
const price = ref()
const name = ref()
const color = ref()
const brand = ref()
const devicename = ref()
const DeviceData = ref({
    id:'',
    type: '',
    brand: '',
    name:'',
    storage:'',
    color:'',
    price:''
})
const deleterow = ref('')

const currentPage = ref(1)
const pageSize = ref(10)
const paginatedData = computed(() => {
  const start = (currentPage.value - 1) * pageSize.value
  const end = start + pageSize.value
  return categorys.value.slice(start, end)
})
const uploadedFile = ref(null)
const uploadRef = ref(null)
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

const refreshList = async (row) => {
    getDeviceCategory(userInfo.id)
}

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
const openDeleteDialog = (row) => {
  deleterow.value = row.id; 
  dialogVisibleDelete.value = true; 
};

const openCreateDialog = () => {
  dialogVisibleCreate.value = true; 
};

const openEditDialog = (row) => {
  deviceId.value = row.id; 
  type.value = row.type;
  storage.value = row.storage
  price.value = row.price
  name.value = row.name
  color.value = row.color
  brand.value = row.brand
  dialogVisibleEdit.value = true; 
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
const createDevice = async () => {
  try {
    let result = await DeviceCreateService(userInfo.id,DeviceData.value);
    dialogVisibleCreate.value = false;
    ElMessage.success('create success!');
    resetDeviceData()
    getDeviceCategory(userInfo.id);
  } catch (error) {
    console.error("Error:", error);
    //ElMessage.error(error.message || 'try again');
  }
}

const editDevice = async () => {
  try {
    let result = await UpdateType(userInfo.id,deviceId.value,type.value);
    let result1 = await UpdateStorage(userInfo.id,deviceId.value,storage.value);
    let result2 = await UpdatePrice(userInfo.id,deviceId.value,price.value);
    let result3 = await UpdateName(userInfo.id,deviceId.value,name.value);
    let result4 = await UpdateColor(userInfo.id,deviceId.value,color.value);
    let result5 = await UpdateBrand(userInfo.id,deviceId.value,brand.value);

    dialogVisibleEdit.value = false;
    ElMessage.success('edit success!');
    getDeviceCategory(userInfo.id);
  } catch (error) {
    console.error("Error:", error);
    //ElMessage.error(error.message || 'try again');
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
    let result = await BatchDeviceCreateService(userInfo.id,uploadedFile.value);
    uploadedFile.value = null
    uploadRef.value.clearFiles()
    getDeviceCategory()
  } catch (err) {
    //ElMessage.error('Upload failed: ' + (err.response?.data || err.message))
  }
}

const searchDevice = async() =>{
  try {
      
      const tokenStore = useTokenStore();
      let result = await DeviceSearchService(userInfo.id,devicename);
      categorys.value = result;
      console.log("search result",categorys.value)
  } catch (error) {
      console.error('Error fetching categories:', error); 
  }
}
 const closeDialog = () =>{
  dialogVisibleCreate.value = false;
  resetDeviceData();
 }


</script>
<template>
    <el-card class="page-container">
        <template #header>
            <div class="header">
                <span>Device Management</span>
                <div class="search-bar">
                <el-input v-model="devicename" style="width: 240px" placeholder="search device by name" />
                <el-button type="primary" @Click="searchDevice()">search</el-button>
                <el-icon class="refresh-icon" @Click="refreshList()"><Refresh /></el-icon>
            </div>
                <div class="extra">
                    <el-button type="primary" @Click="openCreateDialog()">add a new kind of device</el-button>
                </div>
            </div>
        </template>
        <el-table :data="paginatedData" style="width: 100%">
            <el-table-column label="device ID" prop="id"> </el-table-column>
            <el-table-column label="type" prop="type"></el-table-column>
            <el-table-column label="brand" prop="brand"></el-table-column>
            <el-table-column label="name" prop="name"></el-table-column>
            <el-table-column label="storage" prop="storage"></el-table-column>
            <el-table-column label="color" prop="color"></el-table-column>
            <el-table-column label="price" prop="price"></el-table-column>
            <el-table-column label="option" width="100">
                <template #default="{ row }">
                    <el-button :icon="Edit" circle plain type="primary" @Click="openEditDialog(row)"></el-button>
                    <el-button :icon="Delete" circle plain type="danger" @Click="openDeleteDialog(row)"></el-button>
                </template>
            </el-table-column>
            <template #empty>
                <el-empty description="no data" />
            </template>
        </el-table>
        <el-pagination background layout="prev, pager, next" :total="categorys.length" :page-size="pageSize" v-model:current-page="currentPage" style="margin-top: 20px; text-align: right;"/>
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
      <el-button type="primary" @click="handleUploadClick()">Create devices in batches</el-button>
        
    </template>
  </el-upload>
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
        <el-dialog v-model="dialogVisibleEdit" title="Edit Device" width="30%">
            <el-form :model="categoryModel" :rules="rules" label-position="left" label-width="100px" style="padding-right: 30px">
                <el-form-item label="type:" class="tight-item"/>
                <el-input v-model="type" />
                <el-form-item label="brand:" class="tight-item"/>
                <el-input v-model="brand" />
                <el-form-item label="name:" class="tight-item"/>
                <el-input v-model="name" />
                <el-form-item label="storange:" class="tight-item"/>
                <el-input v-model="storage" />
                <el-form-item label="color:" class="tight-item"/>
                <el-input v-model="color" />
                <el-form-item label="price:" class="tight-item"/>
                <el-input v-model="price" />
            </el-form>
            <template #footer>
                <span class="dialog-footer">
                    <el-button @Click="dialogVisibleEdit = false">cancel</el-button>
                    <el-button type="primary" @Click="editDevice()"> confirm </el-button>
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
.tight-item {
  margin-bottom: 1px; /* 默认是 24px，可以按需减小 */
}

.tight-item .el-form-item__label {
  margin-bottom: 1px; /* 默认是 8px，减小它让 label 更贴近 input */
}
</style>