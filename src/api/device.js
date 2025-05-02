import request from '@/utils/request.js'
import { useTokenStore } from '../stores/token'
export const DeviceListService = (id)=>{
    const tokenStore = useTokenStore()
    console.log("Id:",id)
    return request.get('/device-management/all', {
      params: { staffId: id },  
      headers: { 'Authorization': tokenStore.token }
  })
}

export const DeviceDeleteService = (id,name)=>{
  const tokenStore = useTokenStore()
  console.log("Id:",id)
  console.log("Name",name)
  return request.delete('/device-management/delete',{
    params: { staffId: id, deviceId: name }, 
    headers: { 'Authorization': tokenStore.token }
})
}

export const DeviceCreateService = (id,deviceData)=>{
  const params = new URLSearchParams();
  console.log("Staffdata是：",deviceData)
  console.log("Id:",id)
    return request.post('/device-management/create/single-create',deviceData,{
      params:{staffId:id},
      headers: {
          'Content-Type': 'application/json'  // send Json
        }
      })
}
export const UpdateType = (id,name,authority)=>{
  const tokenStore = useTokenStore()
  console.log("Id:",id)
  console.log("Name",name)
  return request.patch('/device-management/update/type',{},  // PATCH==null
    {
        params: { staffId: id, deviceId: name, type:authority},  
        headers: { 'Authorization': tokenStore.token }
    })
}

export const UpdateStorage = (id,name,authority)=>{
  const tokenStore = useTokenStore()
  console.log("Id:",id)
  console.log("Name",name)
  return request.patch('/device-management/update/storage',{},  // PATCH==null
    {
        params: { staffId: id, deviceId: name, storage:authority},  
        headers: { 'Authorization': tokenStore.token }
    })
}

export const UpdatePrice = (id,name,authority)=>{
  const tokenStore = useTokenStore()
  console.log("Id:",id)
  console.log("Name",name)
  return request.patch('/device-management/update/price',{},  // PATCH==null
    {
        params: { staffId: id, deviceId: name, price:authority},  
        headers: { 'Authorization': tokenStore.token }
    })
}

export const UpdateName = (id,name1,authority)=>{
  const tokenStore = useTokenStore()
  console.log("Id:",id)
  console.log("Name",name1)
  return request.patch('/device-management/update/name',{},  // PATCH==null
    {
        params: { staffId: id, deviceId: name1, name:authority},  
        headers: { 'Authorization': tokenStore.token }
    })
}

export const UpdateColor = (id,name,authority)=>{
  const tokenStore = useTokenStore()
  console.log("Id:",id)
  console.log("Name",name)
  return request.patch('/device-management/update/color',{},  // PATCH==null
    {
        params: { staffId: id, deviceId: name, color:authority},  
        headers: { 'Authorization': tokenStore.token }
    })
}

export const UpdateBrand = (id,name,authority)=>{
  const tokenStore = useTokenStore()
  console.log("Id:",id)
  console.log("Name",name)
  return request.patch('/device-management/update/brand',{},  // PATCH==null
    {
        params: { staffId: id, deviceId: name, brand:authority},  
        headers: { 'Authorization': tokenStore.token }
    })
}

export const BatchDeviceCreateService = (id,file)=>{
  const tokenStore = useTokenStore()
  console.log('上传文件', file);
    console.log('adminId', id);
  const formData = new FormData(); 
  formData.append('staffId', id); 
  formData.append('file', file); 

  return request.post('/device-management/create/batch-create', formData, {
    headers: {
      'Authorization': tokenStore.token,
    }
  });
}

export const DeviceSearchService = (id,name)=>{
  const tokenStore = useTokenStore()
  console.log("Id:",id)
  console.log("Name",name.value)
  return request.get('/device-management/search/name', {
    params: { staffId: id ,deviceName: name.value},  
    headers: { 'Authorization': tokenStore.token }
})
}