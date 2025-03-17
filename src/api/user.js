import request from '@/utils/request.js'
import { useTokenStore } from '../stores/token'

export const UserListService = ()=>{
    const tokenStore = useTokenStore()
    //通过请求头Authorization携带token
    return request.get('/category', { headers: { 'Authorization': tokenStore.token } })//看api
}