import { createApp } from "vue";
import App from "./App.vue";
import router from "./router";
import "./style.css";
import "./assets/css/main.css";

// 引入PrimeVue
import PrimeVue from "primevue/config";
import "primevue/resources/themes/lara-light-blue/theme.css"; // 主题
import "primevue/resources/primevue.min.css"; // 核心样式
import "primeicons/primeicons.css"; // 图标
import ToastService from "primevue/toastservice";

// 导入并立即重置加载状态
import { resetLoading, LoadingService } from "./utils/loading";
resetLoading(); // 在应用初始化时立即重置
LoadingService.forceHide(); // 强制隐藏

// 创建用户状态存储
const userStore = {
	user: JSON.parse(localStorage.getItem("user")) || null,

	setUser(userData) {
		this.user = userData;
	},

	getUser() {
		return this.user;
	},

	isLoggedIn() {
		return !!this.user;
	},

	logout() {
		localStorage.removeItem("user");
		this.user = null;
	},

	// 获取用户名展示
	getUsername() {
		if (!this.user) return "";
		// 优先使用username字段，如果没有则使用email前缀
		return this.user.username || (this.user.email ? this.user.email.split("@")[0] : "用户");
	},
};

const app = createApp(App);

// 提供用户状态给整个应用
app.provide("userStore", userStore);

app.use(router);
app.use(PrimeVue, {
	ripple: true,
	zIndex: {
		modal: 1100,
		overlay: 1000,
		menu: 1000,
		tooltip: 1100,
		toast: 1200,
	},
});
app.use(ToastService);

// 导入并初始化请求模块的Toast实例
import { setToastInstance } from "./utils/request";

// 先挂载应用，以便使用useToast
app.mount("#app");

// 获取Toast实例并设置给请求模块
setToastInstance(app.config.globalProperties.$toast);
