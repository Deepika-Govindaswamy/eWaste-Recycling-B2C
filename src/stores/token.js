import { defineStore } from "pinia";
import {ref} from 'vue';
export const useTokenStore = defineStore('token',()=>{
    
    const token = ref('')

    const setToken = (user) => {
        if (!user) {
          console.error("Invalid user data, cannot generate token.");
          return;
        }
       
        const tokenStore = useTokenStore();
        tokenStore.token = JSON.stringify(user);
        console.log("token:", token.value);
      };

    
    const removeToken = ()=>{
        token.value=''
    }
    return {
        token,setToken,removeToken
    };
},{
    persist: true 
  })