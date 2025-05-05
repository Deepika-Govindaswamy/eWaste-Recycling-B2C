import request from '@/utils/request.js'
import { useTokenStore } from '../stores/token'
export const RecycleOrderListService = ()=>{
    const tokenStore = useTokenStore()
    return request.get('/api/recycle-orders', {
      params: {  },  
      headers: { 'Authorization': tokenStore.token }
  })
}

export const QRListService = ()=>{
  const tokenStore = useTokenStore()
  return request.get('/api/recycle-orders/qr', {
    params: {  },  
    headers: { 'Authorization': tokenStore.token }
})
}

export const UnknownListService = ()=>{
  const tokenStore = useTokenStore()
  return request.get('/api/recycle-orders/unknown', {
    params: {  },  
    headers: { 'Authorization': tokenStore.token }
})
}

export const DataOrderListService = ()=>{
  const tokenStore = useTokenStore()
  return request.get('/api/data-orders', {
    params: {  },  
    headers: { 'Authorization': tokenStore.token }
})
}

export const OrderReplyService = (orderNumber, replyText) => {
  return request.post(
    `/api/recycle-orders/unknown/${orderNumber}/reply`, 
    { replyText: replyText }, // 以对象形式发送 JSON
    {
      headers: {
        'Content-Type': 'application/json'
      }
    }
  );
};
export const DataSearchService = (orderNumber) => {
  const tokenStore = useTokenStore()
  return request.get(`/api/data-orders/by-order-number/${orderNumber}`, {
    headers: { 'Authorization': tokenStore.token }
  })
}

export const QRSearchService = (orderNumber) => {
  const tokenStore = useTokenStore()
  return request.get(`/api/recycle-orders/qr/${orderNumber}`, {
    headers: { 'Authorization': tokenStore.token }
  })
}

export const UNSearchService = (orderNumber) => {
  const tokenStore = useTokenStore()
  return request.get(`/api/recycle-orders/unknown/${orderNumber}`, {
    headers: { 'Authorization': tokenStore.token }
  })
}