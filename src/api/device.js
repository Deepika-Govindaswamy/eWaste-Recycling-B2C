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