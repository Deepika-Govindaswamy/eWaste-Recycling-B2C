<script setup>
import { User, Lock } from '@element-plus/icons-vue'
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import { useRouter } from 'vue-router'
import { useTokenStore } from '@/stores/token.js'
import { userLoginService } from '@/api/staff.js'
const router = useRouter();
const loginData = ref({
    name: '',
    password: '',
    role: ''
})
const value = ref('')
const options = [
  {
    value: 'admin',
    label: 'admin',
  },
  {
    value: 'staff',
    label: 'staff',
  }]

const tokenStore = useTokenStore();

const login = async () => {
  try {
    let result = await userLoginService(loginData.value);
    console.log("login return:", result);
    console.log(result.data)
      //const user = result.data;
      // 进一步处理用户信息或存储token
      //ElMessage.success("登录成功");
      //router.push('/');  // 跳转到主页

    const user = result.data;
    const tokenStore = useTokenStore();
    tokenStore.setToken(result);

    console.log("new token:", tokenStore.token);
    ElMessage.success('login success!');

    router.push('/home');
  } catch (error) {
    console.error("Error:", error);
    ElMessage.error(error.message || 'try again');
  }
};

</script>

<template>
    <el-row class="login-page">
        <el-col :span="12" class="bg"></el-col>
        <el-col :span="6" :offset="3" class="form">
        
            <!-- Login List -->
            <el-form ref="form" size="large" autocomplete="off" :model="loginData">
                <el-form-item>
                    <h1>Login</h1>
                </el-form-item>
                <el-form-item>
                    <el-input :prefix-icon="User" placeholder="Input User Name" v-model="loginData.name"></el-input>
                </el-form-item>
                <el-form-item>
                    <el-input name="password" :prefix-icon="Lock" type="password" placeholder="Input Password" v-model="loginData.password"></el-input>
                </el-form-item>
                <el-form-item>
                    <el-select v-model="loginData.role" placeholder="Select" size="large">
                        <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" /></el-select>
                </el-form-item>
                <el-form-item class="flex">
                    <div class="flex">
                        <el-checkbox>forget password?</el-checkbox>
                    </div>
                </el-form-item>
                <!-- Login Button -->
                <el-form-item>
                    <el-button class="button" type="primary" auto-insert-space @Click="login">Login</el-button>
                </el-form-item>
            </el-form>
        </el-col>
    </el-row>
</template>

<style lang="scss" scoped>
/* 样式 */
.login-page {
    height: 100vh;
    background-color: #fff;

    .bg {
        background: url('@/assets/eWaste_Logo.png') no-repeat 60% center / 500px auto,
            url('@/assets/login_bg.jpg') no-repeat center / cover;
        border-radius: 0 20px 20px 0;
    }

    .form {
        display: flex;
        flex-direction: column;
        justify-content: center;
        user-select: none;

        .title {
            margin: 0 auto;
        }

        .button {
            width: 100%;
        }

        .flex {
            width: 100%;
            display: flex;
            justify-content: space-between;
        }
    }
}
</style>