import request from '@/utils/request.js'

//for login
export const userLoginService=(loginData)=>{
    const params = new URLSearchParams();
    return request.post('/api/login',loginData,{
        headers: {
          'Content-Type': 'application/json'  // 发送 JSON 数据
        }
      })
}