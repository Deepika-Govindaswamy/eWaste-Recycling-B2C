import request from '@/utils/request.js'
import { useTokenStore } from '../stores/token'

export const UserListService = ()=>{
    const tokenStore = useTokenStore()
    
    return request.get('/api/management/device-owners', { headers: { 'Authorization': tokenStore.token } })
}
export const UserBanService=(id)=>{
    console.log(id)
    const params = new URLSearchParams();
    return request.patch(`/api/management/device-owners/${id}/ban`,id,{
        headers: {
          'Content-Type': 'application/json'  
        }
      })
}
export const UserUnbanService=(id)=>{
    console.log(id)
    const params = new URLSearchParams();
    return request.patch(`/api/management/device-owners/${id}/unban`,id,{
        headers: {
          'Content-Type': 'application/json'  
        }
      })
}
export const UserDeleteService=(id)=>{
    console.log(id)
    const params = new URLSearchParams();
    return request.delete(`/api/management/device-owners/${id}`,id,{
        headers: {
          'Content-Type': 'application/json'  
        }
      })
}
export const UserBatchDeleteService=(ids)=>{
  console.log(ids)
  const params = new URLSearchParams();
  return request.post(`/api/management/device-owners/batch/delete`,ids,{
      headers: {
        'Content-Type': 'application/json'  
      }
    })
}
export const UserBatchBanService=(ids)=>{
  console.log(ids)
  const params = new URLSearchParams();
  return request.post(`/api/management/device-owners/batch/ban`,ids,{
      headers: {
        'Content-Type': 'application/json'  
      }
    })
}
export const UserBatchUnBanService=(ids)=>{
  console.log(ids)
  const params = new URLSearchParams();
  return request.post(`/api/management/device-owners/batch/unban`,ids,{
      headers: {
        'Content-Type': 'application/json'  
      }
    })
}

export const UserSearchService = (id,username,firstname,lastname,state)=>{
  const tokenStore = useTokenStore()
  console.log("Firstname",firstname)
  return request.get(`/api/management/device-owners/search`, {
    params: { id: id ,username:username, firstName:firstname,lastName:lastname, state:state},  
    headers: { 'Authorization': tokenStore.token }
})
}