<script setup>
import {
    Edit,
    Delete
} from '@element-plus/icons-vue'
import { ref } from 'vue'
import { useTokenStore } from '@/stores/token.js'
const categorys = ref([])
import { ElMessage } from 'element-plus'
import { UserListService } from '@/api/user.js'
import { UserBanService } from '@/api/user.js'
import { UserUnbanService } from '@/api/user.js'
import { UserDeleteService } from '@/api/user.js'
import { UserBatchDeleteService } from '@/api/user.js'
import { UserBatchBanService } from '@/api/user.js'
import { UserBatchUnBanService } from '@/api/user.js'
import { UserSearchService } from '@/api/user.js'
import { computed } from 'vue'
const multipleSelection = ref([]);

const currentPage = ref(1)
const pageSize = ref(10)
const paginatedData = computed(() => {
  const start = (currentPage.value - 1) * pageSize.value
  const end = start + pageSize.value
  return categorys.value.slice(start, end)
})
const handleSelectionChange = (val) => {
  multipleSelection.value = val;
  console.log(multipleSelection)
};

const getAllCategory = async () => {
    try {
        const tokenStore = useTokenStore();
        let result = await UserListService();
        console.log('API Response:', result); 
        console.log('Token:', tokenStore.token);
        categorys.value = result;
        console.log(categorys.value)
    } catch (error) {
        console.error('Error fetching categories:', error); 
    }
}
getAllCategory();
const id = ref('');
const username = ref('')
const firstName = ref('')
const lastName = ref('')
const state = ref('')
const value = ref()
const options = [
  {
    value: 'id',
    label: 'ID',
  },
  {
    value: 'username',
    label: 'Username',
  },
  {
    value: 'firstName',
    label: 'Firstname',
  },
  {
    value: 'lastName',
    label: 'Lastname',
  },
]

const searchUser = async() =>{
  try {
      
      const tokenStore = useTokenStore();
      if(value.value == 'id'){ id.value = search.value }
      else if(value.value == 'username'){ username.value = search.value }
      else if(value.value == 'firstName'){ firstName.value = search.value }
      else if(value.value == 'lastName'){ lastName.value = search.value }
      let result = await UserSearchService(id.value,username.value,firstName.value,lastName.value,state.value);
      id.value = ''
      username.value = ''
      firstName.value = ''
      lastName.value = ''
      console.log("search result11111",result)
      categorys.value = result;
      console.log("search result",categorys.value)
  } catch (error) {
      console.error('Error fetching categories:', error); 
  }
}

const block = async (row) => {
    try {
        console.log(row.deviceOwnerId)
        const tokenStore = useTokenStore();
        let result = await UserBanService(row.deviceOwnerId);
        getAllCategory();
        console.log('API Response:', result); // 打印 API 返回的数据
        console.log('Token:', tokenStore.token);
        console.log(categorys.value)
    } catch (error) {
        console.error('Error fetching categories:', error); // 捕获错误并打印
    }
}
const unblock = async (row) => {
    try {
        console.log(row.deviceOwnerId)
        const tokenStore = useTokenStore();
        let result = await UserUnbanService(row.deviceOwnerId);
        getAllCategory();
        console.log('API Response:', result); // 打印 API 返回的数据
        console.log('Token:', tokenStore.token);
        console.log(categorys.value)
    } catch (error) {
        console.error('Error fetching categories:', error); // 捕获错误并打印
    }
}
const dialogVisible = ref(false)
const dialogVisible1 = ref(false)
const dialogVisibleBan = ref(false)
const dialogVisibleUnBan = ref(false)
const deletrow = ref(null)
const search = ref(null)

const openDeleteDialog = (row) => {
  deletrow.value = row; // 存储整行数据，而不是 id
  dialogVisible.value = true; // 显示弹窗
};

const deleteUser = async () => {
    try {
        const tokenStore = useTokenStore();
        let result = await UserDeleteService(deletrow.value.deviceOwnerId);
        console.log('API Response:', result); // 打印 API 返回的数据
        console.log('Token:', tokenStore.token);
        console.log(categorys.value)
        categorys.value = categorys.value.filter(item => item.deviceOwnerId !== deletrow.value.deviceOwnerId);
        dialogVisible.value = false;
        deletrow.value = null;
        getAllCategory();
    } catch (error) {
        console.error('Error fetching categories:', error); // 捕获错误并打印
    }
}
const formatState = (row) => {
  return row.state === false ? 'banned' : 'normal';
};

const OpenbatchDeleteDialog = (row) => {
  dialogVisible1.value = true; // 显示弹窗
};

const OpenbatchBlock = (row) => {
  dialogVisibleBan.value = true; // 显示弹窗
};

const OpenbatchUnBlock = (row) => {
  dialogVisibleUnBan.value = true; // 显示弹窗
};

const batchDelete = async() => {
    try {
        const tokenStore = useTokenStore();
        const payload = {
      ids: multipleSelection.value.map(user => user.deviceOwnerId)
    };
        let result = await UserBatchDeleteService(multipleSelection.value.map(user => user.deviceOwnerId));
        dialogVisible.value = false;
        deletrow.value = null;
        getAllCategory();
    } catch (error) {
        console.error('Error fetching categories:', error); // 捕获错误并打印
    }
    dialogVisible1.value = false;
    ElMessage.success('delete success!');
}

const batchBan = async() => {
    try {
        const tokenStore = useTokenStore();
        const payload = {
      ids: multipleSelection.value.map(user => user.deviceOwnerId)
    };
        let result = await UserBatchBanService(multipleSelection.value.map(user => user.deviceOwnerId));
        //console.log('ids:', ids); // 打印 API 返回的数据
        //categorys.value = categorys.value.filter(item => item.deviceOwnerId !== deletrow.value.deviceOwnerId);
        dialogVisible.value = false;
        deletrow.value = null;
        getAllCategory();
    } catch (error) {
        console.error('Error fetching categories:', error); // 捕获错误并打印
    }
    dialogVisibleBan.value = false;
    ElMessage.success('success!');
}

const batchUnBan = async() => {
    try {
        const tokenStore = useTokenStore();
        const payload = {
      ids: multipleSelection.value.map(user => user.deviceOwnerId)
    };
        let result = await UserBatchUnBanService(multipleSelection.value.map(user => user.deviceOwnerId));
        //console.log('ids:', ids); // 打印 API 返回的数据
        //categorys.value = categorys.value.filter(item => item.deviceOwnerId !== deletrow.value.deviceOwnerId);
        dialogVisible.value = false;
        deletrow.value = null;
        getAllCategory();
    } catch (error) {
        console.error('Error fetching categories:', error); // 捕获错误并打印
    }
    dialogVisibleUnBan.value = false;
    ElMessage.success('success!');
}

</script>
<template>
    <el-card class="page-container">
        <template #header>
            <div class="header">
                <span>User Management</span>
                <div class="search-bar">
                <el-select v-model="value" placeholder="Select by" style="width: 140px">
      <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
    </el-select>
                <el-input v-model="search" style="width: 240px" placeholder="input details" />
                <el-button type="primary" @Click="searchUser()">search</el-button>
                </div>
                <div class="action-buttons">
                <el-button type="danger" @click="OpenbatchDeleteDialog" :disabled="multipleSelection.length === 0">Delete</el-button>
                <el-button type="warning" @click="OpenbatchBlock" :disabled="multipleSelection.length === 0">Block</el-button>
                <el-button type="success" @click="OpenbatchUnBlock" :disabled="multipleSelection.length === 0">Unblock</el-button>
            </div>
            </div>
        </template>
        <el-table :data="paginatedData" style="width: 100%" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" />
            <el-table-column label="ID" prop="deviceOwnerId" width="100"> </el-table-column>
            <el-table-column label="UserName" prop="username"></el-table-column>
            <el-table-column label="FirstName" prop="firstName"></el-table-column>
            <el-table-column label="LastName" prop="lastName"></el-table-column>
            <el-table-column label="Email" prop="email"></el-table-column>
            <el-table-column label="State" prop="state" :formatter="formatState"></el-table-column>
            <el-table-column label="option" width="100">
                <template #default="{ row }">
                    <el-link type="warning" v-if="row.state===true" @Click="block(row)">block</el-link>
                    <el-link type="success" v-else @Click="unblock(row)">unlock</el-link>
                    <el-link type="danger" @Click="openDeleteDialog(row)">delete</el-link>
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
<!--Delete dialog-->
        <el-dialog v-model="dialogVisible" title="Delete User" width="30%">
            <el-form :model="categoryModel" :rules="rules" label-width="100px" style="padding-right: 30px">
            <div>are you sure to delete this?</div>
            </el-form>
            <template #footer>
                <span class="dialog-footer">
                    <el-button @Click="dialogVisible = false">cancel</el-button>
                    <el-button type="primary" @Click="deleteUser()"> confirm </el-button>
                </span>
            </template>
        </el-dialog>
        <el-dialog v-model="dialogVisible1" title="Delete Batch User" width="30%">
            <el-form :model="categoryModel" :rules="rules" label-width="100px" style="padding-right: 30px">
            <div>are you sure to delete these device Owners?</div>
            </el-form>
            <template #footer>
                <span class="dialog-footer">
                    <el-button @Click="dialogVisible1 = false">cancel</el-button>
                    <el-button type="primary" @Click="batchDelete()"> confirm </el-button>
                </span>
            </template>
        </el-dialog>
        <el-dialog v-model="dialogVisibleBan" title="Block Batch User" width="30%">
            <el-form :model="categoryModel" :rules="rules" label-width="100px" style="padding-right: 30px">
            <div>are you sure to block these device Owners?</div>
            </el-form>
            <template #footer>
                <span class="dialog-footer">
                    <el-button @Click="dialogVisibleBan = false">cancel</el-button>
                    <el-button type="primary" @Click="batchBan()"> confirm </el-button>
                </span>
            </template>
        </el-dialog>
        <el-dialog v-model="dialogVisibleUnBan" title="Unlock Batch User" width="30%">
            <el-form :model="categoryModel" :rules="rules" label-width="100px" style="padding-right: 30px">
            <div>are you sure to unlock these device Owners?</div>
            </el-form>
            <template #footer>
                <span class="dialog-footer">
                    <el-button @Click="dialogVisibleUnBan = false">cancel</el-button>
                    <el-button type="primary" @Click="batchUnBan()"> confirm </el-button>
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