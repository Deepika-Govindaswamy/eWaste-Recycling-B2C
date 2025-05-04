import request from '@/utils/request.js'
import { useTokenStore } from '../stores/token'
import UserManagement from '@/views/UserManagement.vue';

//for login
export const userLoginService=(loginData)=>{
    const params = new URLSearchParams();
    return request.post('/api/login',loginData,{
        headers: {
          'Content-Type': 'application/json',  // send Json
  'Accept': 'application/json'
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


export const StaffCreateService = (id,staffData)=>{
  const params = new URLSearchParams();
  console.log("Staffdata是：",staffData)
  console.log("Id:",id)
    return request.post('/staff-management/create/single-create',staffData,{
      params:{adminId:id},
      headers: {
          'Content-Type': 'application/json'  // send Json
        }
      })
}

export const UserServiceM = (id,name,authority)=>{
  const tokenStore = useTokenStore()
  console.log("Id:",id)
  console.log("Name",name)
  return request.patch('/staff-management/permissions/user-management',{},  // PATCH==null
    {
        params: { adminId: id, staffId: name, userManagement:authority},  
        headers: { 'Authorization': tokenStore.token }
    })
}

export const PageServiceM = (id,name,authority)=>{
  const tokenStore = useTokenStore()
  console.log("Id:",id)
  console.log("Name",name)
  return request.patch('/staff-management/permissions/page-management',{},  // PATCH==null
    {
        params: { adminId: id, staffId: name, pageManagement:authority},  
        headers: { 'Authorization': tokenStore.token }
    })
}
export const OrderServiceM = (id,name,authority)=>{
  const tokenStore = useTokenStore()
  console.log("Id:",id)
  console.log("Name",name)
  return request.patch('/staff-management/permissions/order-management',{},  // PATCH==null
    {
        params: { adminId: id, staffId: name, orderManagement:authority},  
        headers: { 'Authorization': tokenStore.token }
    })
}

export const DeviceServiceM = (id,name,authority)=>{
  const tokenStore = useTokenStore()
  console.log("Id:",id)
  console.log("Name",name)
  return request.patch('/staff-management/permissions/device-management',{},  // PATCH==null
    {
        params: { adminId: id, staffId: name, deviceManagement:authority},  
        headers: { 'Authorization': tokenStore.token }
    })
}

export const BatchCreateService = (id,file)=>{
  const tokenStore = useTokenStore()
  console.log('上传文件', file);
  console.log('adminId', id);
  const formData = new FormData(); 
  formData.append('adminId', id); 
  formData.append('file', file); 

  return request.post('/staff-management/create/batch-create', formData, {
    headers: {
      'Authorization': tokenStore.token,
      
    }
  });
};

export const ChangePassword=(passwordData)=>{
  const params = new URLSearchParams();
  return request.post('/api/change-password',passwordData,{
      headers: {
        'Content-Type': 'application/json',  // send Json
'Accept': 'application/json'
      }
    })
}