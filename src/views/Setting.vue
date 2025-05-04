<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { View, Hide } from '@element-plus/icons-vue'
import { useTokenStore } from '@/stores/token.js'
import { ChangePassword } from '@/api/staff'
import { ElMessageBox,ElMessage } from 'element-plus'
const router = useRouter()
const passwordVisible = ref(false)
const useStore = useTokenStore()
const tokenData = JSON.parse(useStore.token)
const dialogVisibleChange = ref(false)
const passwordForm = ref({
    id: tokenData.id,
    role:tokenData.role,
    oldPassword:'',
    newPassword:''
})
const resetData = () => {
  passwordForm.value = {
    id: tokenData.id,
    role:tokenData.role,
    oldPassword:'',
    newPassword:''
  }
}
const user = ref({
  staffId: tokenData.id ,
  name: tokenData.name ,
  password: tokenData.password 
})

const togglePassword = () => {
  passwordVisible.value = !passwordVisible.value
}

const goBack = () => {
  router.back() 
}

const changePassword = () => {
  //alert('Change password clicked')
  dialogVisibleChange.value = true
}

const closeDialog = () =>{
    dialogVisibleChange.value = false,
    resetData()
}

const changePassword1 = async() => {
  try{console.log("resetData: ",passwordForm.value)
  let result = await ChangePassword(passwordForm.value);
  dialogVisibleChange.value = false,
  ElMessage.success(result)
  resetData()}
  catch (error) {
    dialogVisibleChange.value = false,
    ElMessage.error("change unsuccessful")
  }
}

</script>

<template>
    <el-card class="setting-card">
    <h2>User Settings</h2>
    
    <el-form label-width="120px" class="setting-form">
      <!-- Staff ID -->
      <el-form-item label="Staff ID">
        <span class="info-text">{{ user.staffId }}</span>
      </el-form-item>

      <!-- Name -->
      <el-form-item label="Name">
        <span class="info-text">{{ user.name }}</span>
      </el-form-item>

      <!-- Password -->
      <el-form-item label="Password">
        <span class="info-text">
          {{ passwordVisible ? user.password : '••••••••' }}
          <el-icon @click="togglePassword" style="cursor: pointer; margin-left: 8px;">
            <component :is="passwordVisible ? View : Hide" />
          </el-icon>
        </span>
      </el-form-item>

      <!-- Buttons -->
      <el-form-item>
        <div class="button-group">
          <el-button type="primary" @click="goBack()">Back</el-button>
          <el-button type="warning" @click="changePassword()">Change Password</el-button>
        </div>
      </el-form-item>
    </el-form>
  </el-card>
  <el-dialog v-model="dialogVisibleChange" title="Change Password"  width="30%" @close="resetData">
  <el-form :model="passwordForm" :rules="rules" label-width="120px"  class="password-form" >
    <el-form-item label="Old Password" prop="oldPassword">
      <el-input v-model="passwordForm.oldPassword" type="password" show-password />
    </el-form-item>
    <el-form-item label="New Password" prop="newPassword">
      <el-input v-model="passwordForm.newPassword" type="password" show-password />
    </el-form-item>
  </el-form>

  <template #footer>
    <span class="dialog-footer">
      <el-button @click="closeDialog">Cancel</el-button>
      <el-button type="primary" @click="changePassword1()">Confirm</el-button>
    </span>
  </template>
</el-dialog>
</template>

<style lang="scss" scoped>
.setting-card {
    min-height: 100%;
    box-sizing: border-box;
    align-items: center;
}

.setting-form {
  margin-top: 20px;

}
</style>