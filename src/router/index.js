import { createRouter, createWebHistory } from 'vue-router'

import LoginVue from '@/views/Login.vue'
import LayoutVue from '@/views/Layout.vue'
import PageManagement from '@/views/PageManagement.vue';
import StaffManagement from '@/views/StaffManagement.vue';
import UserManagement from '@/views/UserManagement.vue';
import QROrder from '@/views/order/RecycleOrder.vue';
import DataOrder from '@/views/order/DataOrder.vue';
import ItemManagement from '@/views/ItemManagement.vue';
import StatisticManagement from '@/views/StatisticManagement.vue';
import Setting from '@/views/Setting.vue';

const routes = [
    { path: '/login', component: LoginVue },
    { path: '/', redirect: '/login' },
    { path: '/home', component: LayoutVue,
        //redirect: '/Welcome',component: Welcome,
        children:[
            {path:'/UserManagement', component:UserManagement},
            {path:'/StaffManagement',component:StaffManagement},
            {path:'/order/QROrder',component:QROrder},
            {path:'/order/DataOrder',component:DataOrder},
            {path:'/ItemManagement',component:ItemManagement},
            {path:'/PageManagement',component:PageManagement},
            {path:'/StatisticManagement',component:StatisticManagement},
            {path: 'setting', component: Setting },
        ]
     }
]


const router = createRouter({
    history: createWebHistory(),
    routes: routes
});

export default router