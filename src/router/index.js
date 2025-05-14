import { createRouter, createWebHistory } from "vue-router";
import HomePage from "../views/HomePage.vue";
import UserCenter from "../views/UserCenter.vue";
import RecycleNowPage from "../views/RecycleNowPage.vue";
import RecycleFormPage from "../views/recycle/RecycleFormPage.vue";
import UnknownFormPage from "../views/recycle/UnknownFormPage.vue";
import RareFormPage from "../views/recycle/RareFormPage.vue";
import { resetLoading } from "@/utils/loading";
import OrderDetailModal from "../components/current/OrderDetailModal.vue";
import MobileOrderDetailModal from "../components/MobileOrderDetailModal.vue";

const routes = [
	{
		path: "/",
		name: "Home",
		component: HomePage,
	},
	// 提交扫码结果
	{
		path: "/device-info",
		name: "device-info",
		component: OrderDetailModal,
		meta: { hideHeader: true, hideFooter: true },
	},
	{
		path: "/mobile-order-detail",
		name: "mobile-order-detail",
		component: MobileOrderDetailModal,
	},
	{
		path: "/user",
		name: "UserCenter",
		component: UserCenter,
		meta: { requiresAuth: true },
		children: [
			{
				path: "info",
				name: "MyInformation",
				component: () => import("../views/user/MyInformation.vue"),
			},
			{
				path: "orders",
				name: "MyOrders",
				component: () => import("../views/user/MyOrders.vue"),
			},
			{
				path: "contact",
				name: "ContactUs",
				component: () => import("../views/user/ContactUs.vue"),
			},
			{
				path: "privacy",
				name: "Privacy",
				component: () => import("../views/user/Privacy.vue"),
			},
		],
	},
	{
		path: "/articles",
		name: "Articles",
		component: () => import("../views/ArticlesPage.vue"),
	},
	{
		path: "/articleDetail",
		name: "ArticleDetail",
		component: () => import("../views/ArticleDetailPage.vue"),
	},
	{
		path: "/about",
		name: "About",
		component: () => import("../views/AboutPage.vue"),
	},
	{
		path: "/recycling-guide",
		name: "RecyclingGuide",
		component: () => import("../views/RecyclingGuidePage.vue"),
	},
	{
		path: "/locations",
		name: "Locations",
		component: () => import("../views/LocationsPage.vue"),
	},
	{
		path: "/recycle",
		component: () => import("../views/recycle/RecycleLayout.vue"),
		children: [
			{
				path: "recycle",
				name: "RecycleForm",
				component: RecycleFormPage,
			},
			{
				path: "result",
				name: "RecycleResult",
				component: () => import("@/components/recycle/ResultComponent.vue"),
			},
			{
				path: "unknown",
				name: "UnknownForm",
				component: UnknownFormPage,
			},
			{
				path: "rare",
				name: "RareForm",
				component: RareFormPage,
			},
			{
				path: "confirm",
				name: "RecycleConfirm",
				component: () => import("@/components/recycle/ConfirmComponent.vue"),
			},
			{
				path: "unknown-confirm",
				name: "UnknownConfirm",
				component: () => import("@/components/unknown/UnknownConfirmComponent.vue"),
			},
			{
				path: "unknown-result",
				name: "UnknownResult",
				component: () => import("@/components/unknown/UnknownResultComponent.vue"),
			},
			{
				path: "current",
				name: "CurrentForm",
				component: () => import("../views/recycle/CurrentFormPage.vue"),
			},
			{
				path: "current-confirm",
				name: "CurrentConfirm",
				component: () => import("../components/current/CurrentConfirmComponent.vue"),
			},
			{
				path: "current-result",
				name: "CurrentResult",
				component: () => import("../components/current/CurrentResultComponent.vue"),
			},
			{
				path: "rare-confirm",
				name: "RareConfirm",
				component: () => import("../components/rare/RareConfirmComponent.vue"),
			},
			{
				path: "rare-result",
				name: "RareResult",
				component: () => import("../components/rare/RareResultComponent.vue"),
			},
		],
	},
	{
		path: "/recycle-now",
		name: "RecycleNow",
		component: RecycleNowPage,
	},
	{
		path: "/data-service",
		name: "DataService",
		component: () => import("../views/data/DataServicePage.vue"),
	},
	// 支付成功后跳转的页面 pay-success
	{
		path: "/pay-success",
		name: "ErasePaySuccess",
		component: () => import("../views/data/DataErasePaySuccess.vue"),
	},  
	// data arase 跳转页面
	{
		path: "/data-service/erase",
		name: "DataEraseService",
		component: () => import("../views/data/DataEraseServicePage.vue"),
	},
	{
		path: "/data-service/retrieval",
		name: "DataRetrievalService",
		component: () => import("../views/data/DataRetrievalServicePage.vue"),
	},
	{
		path: "/data-service/confirmation",
		name: "DataConfirmation",
		component: () => import("../views/data/DataConfirmationPage.vue"),
	},
];

const router = createRouter({
	history: createWebHistory(),
	routes,
});

// 路由守卫
router.beforeEach((to, from, next) => {
	// 在路由变化时重置加载状态
	resetLoading();
	next();
});

export default router;
