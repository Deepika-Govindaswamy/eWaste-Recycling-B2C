import request from '@/utils/request.js'
import { useTokenStore } from '../stores/token'

//for login
export const userLoginService=(loginData)=>{
    const params = new URLSearchParams();
    return request.post('/api/login',loginData,{
        headers: {
          'Content-Type': 'application/json'  // send Json
        }
      })
}

export const StaffListService = (id)=>{
    const tokenStore = useTokenStore()
    console.log("Id:",id)
    return request.get('/staff-management/all', {
      params: { adminId: id },  
      headers: { 'Authorization': tokenStore.token }
  })
}

export const StaffSearchService = (id,name)=>{
  const tokenStore = useTokenStore()
  console.log("Id:",id)
  console.log("Name",name.value)
  return request.get('/staff-management/search/name', {
    params: { adminId: id ,staffName: name.value},  
    headers: { 'Authorization': tokenStore.token }
})
}

export const StaffBlockService = (id,name)=>{
  const tokenStore = useTokenStore()
  console.log("Id:",id)
  console.log("Name",name)
  return request.patch('/staff-management/block',{},  // PATCH==null
    {
        params: { adminId: id, staffId: name },  
        headers: { 'Authorization': tokenStore.token }
    })
}

export const StaffUnlockService = (id,name)=>{
  const tokenStore = useTokenStore()
  console.log("Id:",id)
  console.log("Name",name)
  return request.patch('/staff-management/unblock',{},  // PATCH==null
    {
        params: { adminId: id, staffId: name },  
        headers: { 'Authorization': tokenStore.token }
    })
}

export const StaffDeleteService = (id,name)=>{
  const tokenStore = useTokenStore()
  console.log("Id:",id)
  console.log("Name",name)
  return request.delete('/staff-management/delete',{
    params: { adminId: id, staffId: name }, 
    headers: { 'Authorization': tokenStore.token }
})
}

export const StaffStateService = (id,state)=>{
  const tokenStore = useTokenStore()
  console.log("Id:",id)
  return request.get('/staff-management/search/state', {
    params: { adminId: id ,staffState: state},  
    headers: { 'Authorization': tokenStore.token }
})
}
