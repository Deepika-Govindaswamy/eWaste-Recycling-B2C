<script setup>
import {
    Edit,
    Delete,
    Lock,
    Unlock,
    CaretBottom
} from '@element-plus/icons-vue'
import { ref } from 'vue'
import { ElMessageBox } from 'element-plus'
import { StaffListService } from '@/api/staff.js'
import { StaffSearchService } from '@/api/staff.js'
import { StaffBlockService } from '@/api/staff.js'
import { StaffUnlockService } from '@/api/staff.js'
import { StaffDeleteService } from '@/api/staff.js'
import { StaffStateService } from '@/api/staff.js'
import { useTokenStore } from '@/stores/token.js'
import { ElMessage } from 'element-plus'
const dialogVisible = ref(false)
const dialogVisibleEdit = ref(false)
const dialogVisibleDelete = ref(false)
const deleterow = ref('')
const categorys = ref([])
const staffname = ref('')
const user_mamagement = ref(false)
const page_mamagement = ref(false)
const order_mamagement = ref(false)
const device_mamagement = ref(false)
const selectedAuthorities = ref([]);
const handleClose = () => {
  ElMessageBox.confirm('Are you sure to close this dialog?')
    .then(() => {
      done()
    })
    .catch(() => {
      // catch error
    })
}
const useStore = useTokenStore();
const userInfo = JSON.parse(useStore.token);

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
  selectedAuthorities.value = [ row.userManagement,
                                row.pageManagement,
                                row.deviceManagement,
                                row.orderManagement]
                                console.log("zhelu",selectedAuthorities)
  dialogVisibleEdit.value = true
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

</script>
<template>
    <el-card class="page-container">
        <template #header>
            <div class="header">
                <span>Staff Management</span>
                <div>
                <el-input v-model="staffname" style="width: 240px" placeholder="search staff by name" />
                <el-button type="primary" @Click="searchStaff">search</el-button>
            </div>
                <div class="extra">
                    <el-button type="primary" @click="dialogVisible = true">Add new staff</el-button>
                </div>
            </div>
        </template>
        <el-table :data="categorys" style="width: 100%">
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
    <el-dialog v-model="dialogVisible" title="Add new staff" width="500" :before-close="handleClose">
    <span>Create a new account</span>
 
      <el-input v-model="inputName" />
      <el-checkbox-group v-model="type">
        <el-checkbox value="Online activities" name="type">
          Online activities
        </el-checkbox>
        <el-checkbox value="Promotion activities" name="type">
          Promotion activities
        </el-checkbox>
        <el-checkbox value="Offline activities" name="type">
          Offline activities
        </el-checkbox>
        <el-checkbox value="Simple brand exposure" name="type">
          Simple brand exposure
        </el-checkbox>
      </el-checkbox-group>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogVisible = false">Cancel</el-button>
        <el-button type="primary" @click="dialogVisible = false">
          Confirm
        </el-button>
      </div>
    </template>
  </el-dialog>
  <el-dialog v-model="dialogVisibleEdit" title="Edit Authority" width="500" >
    <span>choose authority</span>
      <el-checkbox-group v-model="selectedAuthorities">
        <el-checkbox v-model="user_mamagement" :value="true">User-management</el-checkbox>
        <el-checkbox v-model="page_mamagement" >Page-management</el-checkbox>
        <el-checkbox v-model="order_mamagement" >Order-management</el-checkbox>
        <el-checkbox v-model="device_mamagement">Device-management</el-checkbox>
      </el-checkbox-group>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogVisibleEdit = false">Cancel</el-button>
        <el-button type="primary" @click="dialogVisibleEdit = false">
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
</style>