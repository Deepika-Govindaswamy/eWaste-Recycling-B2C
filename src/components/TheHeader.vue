<template>
	<header class="w-full bg-teal-400 py-4 px-6 flex justify-between items-center">
		<div class="logo">
			<img src="/images/logo.png" alt="Logo" class="h-16" @click="toHome" />
		</div>

		<!-- Desktop navigation -->
		<nav class="hidden md:flex flex-1 justify-end mr-8">
			<ul class="flex gap-8">
				<li v-for="(item, index) in menuItems" :key="index">
					<a :href="item.link" class="text-white hover:text-teal-100 relative group">
						{{ item.label }}
						<span class="absolute -bottom-1 left-0 w-0 h-0.5 bg-white transition-all group-hover:w-full"></span>
					</a>
				</li>
			</ul>
		</nav>

		<div class="flex items-center gap-6">
			<!-- Language and Search buttons -->
			<div class="text-white cursor-pointer" @click="showLanguageModal = true">
				<img src="/images/language.png" alt="Language" class="w-6 h-6" />
			</div>
			<div class="text-white cursor-pointer" @click="showSearchModal = true">
				<img src="/images/search.png" alt="Search" class="w-6 h-6" />
			</div>

			<!-- 用户信息区域 -->
			<div v-if="isLoggedIn" class="flex items-center gap-2 cursor-pointer" @click="handleUserMenu">
				<img src="/images/user.png" alt="User" class="w-7 h-7" />
				<span class="text-white font-medium">{{ username }}</span>
				<div v-if="showUserMenu" class="absolute top-20 right-4 bg-white shadow-lg rounded-md py-2 w-40 z-50">
					<router-link to="/user/info" class="block px-4 py-2 hover:bg-gray-100 text-gray-700">My Account</router-link>
					<button @click="handleLogout" class="w-full text-left px-4 py-2 hover:bg-gray-100 text-gray-700">Logout</button>
				</div>
			</div>

			<!-- 未登录状态显示登录按钮 -->
			<div v-else class="text-white cursor-pointer" @click="showLoginModal = true">
				<img src="/images/user.png" alt="User" class="w-7 h-7" />
			</div>

			<!-- Mobile menu button -->
			<button class="md:hidden text-white" @click="isMenuOpen = !isMenuOpen">
				<Bars3Icon v-if="!isMenuOpen" class="w-6 h-6" />
				<XMarkIcon v-else class="w-6 h-6" />
			</button>
		</div>

		<!-- Mobile menu -->
		<div v-if="isMenuOpen" class="fixed inset-0 bg-teal-400 z-50 flex flex-col pt-20 px-6 md:hidden">
			<ul class="space-y-6">
				<li v-for="(item, index) in menuItems" :key="index">
					<a href="#" class="text-white text-xl font-medium block py-2 border-b border-teal-300" @click="isMenuOpen = false">
						{{ item.label }}
					</a>
				</li>
			</ul>

			<div class="mt-auto mb-8 space-y-4">
				<div v-if="isLoggedIn">
					<div class="flex items-center mb-4 text-white">
						<img src="/images/user.png" alt="User" class="w-7 h-7 mr-2" />
						<span>{{ username }}</span>
					</div>
					<button @click="handleLogout" class="w-full bg-white text-[#0B7373] py-3 rounded-lg font-medium">Logout</button>
					<router-link to="/user/info" class="w-full border-2 border-white text-white py-3 rounded-lg font-medium block text-center mt-3">My Account</router-link>
				</div>
				<template v-else>
					<button @click="handleMobileLogin" class="w-full bg-white text-[#0B7373] py-3 rounded-lg font-medium">Sign In</button>
					<button @click="handleMobileRegister" class="w-full border-2 border-white text-white py-3 rounded-lg font-medium">Create Account</button>
				</template>
			</div>
		</div>

		<!-- Auth Modals -->
		<LoginModal v-model="showLoginModal" @switch-to-register="switchToRegister" @login-success="handleLoginSuccess" />
		<RegisterModal v-model="showRegisterModal" @switch-to-login="switchToLogin" />

		<!-- Language Modal -->
		<LanguageModal v-model="showLanguageModal" />

		<!-- Search Modal -->
		<SearchModal v-model="showSearchModal" />
	</header>
</template>

<script setup>
import { ref, inject, computed, onMounted, provide } from "vue";
import { LanguageIcon, MagnifyingGlassIcon, UserCircleIcon, Bars3Icon, XMarkIcon } from "@heroicons/vue/24/outline";
import LoginModal from "./LoginModal.vue";
import RegisterModal from "./RegisterModal.vue";
import LanguageModal from "./LanguageModal.vue";
import SearchModal from "./SearchModal.vue";
import { useRouter } from "vue-router";

const router = useRouter();
const userStore = inject("userStore");

const isMenuOpen = ref(false);
const showLoginModal = ref(false);
const showRegisterModal = ref(false);
const showLanguageModal = ref(false);
const showSearchModal = ref(false);
const showUserMenu = ref(false);

// 用户相关计算属性
const isLoggedIn = computed(() => userStore.isLoggedIn() || JSON.parse(localStorage.getItem('user')) || null);
const username = computed(() => {
	return userStore.getUsername();
});

const toHome = () => {
	window.location.href = "/";
};

const menuItems = [
	{ label: "Service", link: "/#service-section" },
	{ label: "Articles", link: "/articles" },
	{ label: "About us", link: "/about" },
];

const switchToRegister = () => {
	showLoginModal.value = false;
	showRegisterModal.value = true;
};

const handleLoginSuccess = () => {
	window.location.href = "/";
};

const switchToLogin = () => {
	showRegisterModal.value = false;
	showLoginModal.value = true;
};

const handleMobileLogin = () => {
	isMenuOpen.value = false;
	showLoginModal.value = true;
};

const handleMobileRegister = () => {
	isMenuOpen.value = false;
	showRegisterModal.value = true;
};

const handleUserMenu = () => {
	showUserMenu.value = !showUserMenu.value;
};

const handleLogout = () => {
	userStore.logout();
	showUserMenu.value = false;
	isMenuOpen.value = false;
	// 强制刷新页面以更新所有组件状态
	window.location.href = "/";
};

// 点击页面其他地方时关闭用户菜单
onMounted(() => {
	document.addEventListener("click", (e) => {
		if (!e.target.closest(".cursor-pointer")) {
			showUserMenu.value = false;
		}
	});
});
</script>

<style scoped>
.bg-custom-teal {
	background-color: #81d8d0;
}

.bg-custom-teal-dark {
	background-color: #6ecbc3;
}

.text-custom-teal {
	color: #81d8d0;
}
</style>
