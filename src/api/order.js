import request from '@/utils/request.js'
import { useTokenStore } from '../stores/token'
export const OrderListService = (id)=>{
    const tokenStore = useTokenStore()
    console.log("Id:",id)
    return request.get('/api/staff/{staffId}/orders', {
      params: { staffId: id },  
      headers: { 'Authorization': tokenStore.token }
  })
}

export const QROrderListService = (id)=>{
    const tokenStore = useTokenStore()
    console.log("Id:",id)
    return request.get('/api/staff/{staffId}/orders', {
      params: { staffId: id , serviceType:"QR_CODE"},  
      headers: { 'Authorization': tokenStore.token }
  })
}