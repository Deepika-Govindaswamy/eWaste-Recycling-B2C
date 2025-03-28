import { defineStore } from "pinia";
import {ref} from 'vue';
export const useTokenStore = defineStore('token',()=>{
    //1.定义描述token
    const token = ref('')

    const setToken = (user) => {
        if (!user) {
          console.error("Invalid user data, cannot generate token.");
          return;
        }
        //token.value = btoa(`${user.id}:${user.role}`); // Base64 编码用户数据
        const tokenStore = useTokenStore();
        tokenStore.token = JSON.stringify(user);
        console.log("token:", token.value);
      };

    //3.定义移除token的方法
    const removeToken = ()=>{
        token.value=''
    }
    return {
        token,setToken,removeToken
    };
},{
    persist: true // 启用持久化功能
  })