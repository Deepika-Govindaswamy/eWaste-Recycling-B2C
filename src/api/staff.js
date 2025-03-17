import request from '@/utils/request.js'

//for login
export const userLoginService=()=>{
    const params = new URLSearchParams();
    for(let key in loginData){
        params.append(key,loginData[key])
    }
    //return request.post('/user/login',params)
}