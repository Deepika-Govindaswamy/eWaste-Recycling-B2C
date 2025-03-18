import { createRouter, createWebHistory } from "vue-router";
import PCPage from "../views/PCPage.vue";
import MobilePage from "../views/MobilePage.vue";
import AdminPage from "../views/AdminPage.vue";
import MobileAccountPage from "../views/mobile/AccountPage.vue";

const router = createRouter({
    history: createWebHistory(),
    routes: [
        {
            path: "/",
            redirect: window.innerWidth >= 1024 ? "/pc" : "/mobile",
        },
        {
            path: "/pc",
            children: [
                {
                    path: "",
                    component: PCPage,
                },
                {
                    path: "admin",
                    component: AdminPage,
                    meta: { requiresAuth: true },
                    children: [
                        {
                            path: "",
                            name: "admin-home",
                            component: () => import("../views/admin/HomeView.vue"),
                        },
                        {
                            path: "device",
                            name: "admin-device",
                            component: () => import("../views/admin/DeviceView.vue"),
                        },
                        {
                            path: "data",
                            name: "admin-data",
                            component: () => import("../views/admin/DataView.vue"),
                        },
                        {
                            path: "orders",
                            name: "admin-orders",
                            component: () => import("../views/admin/OrdersView.vue"),
                        },
                    ],
                },
            ],
        },
        {
            path: "/mobile",
            children: [
                {
                    path: "",
                    component: MobilePage,
                },
                {
                    path: "orders",
                    component: () => import("../views/mobile/OrdersPage.vue"),
                },
                {
                    path: "account",
                    component: MobileAccountPage,
                    meta: { requiresAuth: true },
                    children: [
                        {
                            path: "info",
                            component: () => import("../views/mobile/account/InfoView.vue"),
                        },
                        {
                            path: "device",
                            component: () => import("../views/mobile/account/DeviceView.vue"),
                        },
                        {
                            path: "data",
                            component: () => import("../views/mobile/account/DataView.vue"),
                        },
                        {
                            path: "privacy",
                            component: () => import("../views/mobile/account/PrivacyView.vue"),
                        },
                    ],
                },
            ],
        },
    ],
});

export default router;
