<template>
	<BaseModal v-model="isOpen" :closeOnBackdrop="false">
		<div class="px-0 py-4">
			<h2 class="text-center text-2xl font-medium text-custom-teal mb-8 text-[#81D8D0]">SIGN IN TO E-WASTE</h2>

			<form @submit.prevent="handleSubmit" class="space-y-6 px-4">
				<!-- Email Input -->
				<div>
					<input
						type="email"
						v-model="email"
						placeholder="your@email.com"
						class="w-full px-4 py-3 rounded-lg border border-gray-200 focus:outline-none focus:ring-1 focus:ring-custom-teal"
						required
						:disabled="isLoading" />
				</div>

				<!-- Password Input -->
				<div class="relative">
					<input
						:type="showPassword ? 'text' : 'password'"
						v-model="password"
						placeholder="your password"
						class="w-full px-4 py-3 rounded-lg border border-gray-200 focus:outline-none focus:ring-1 focus:ring-custom-teal"
						required
						:disabled="isLoading" />
					<button type="button" @click="togglePassword" class="absolute right-3 top-1/2 -translate-y-1/2" :disabled="isLoading">
						<img :src="showPassword ? '/images/eye-off.png' : '/images/eye.png'" alt="toggle password" class="w-6 h-6 text-custom-teal" />
					</button>
				</div>
				<!-- <button @click="handleGoogleLogin">Google</button> -->
				<!-- Social Login Buttons -->
				<p class="text-center text-xs text-red-500" >Third-party login is only available for testing with local domain names.</p>


				<div class="flex gap-4">
					<a
						class="flex-1 py-3 px-4 border border-gray-300 rounded-lg hover:bg-gray-50 transition-colors flex items-center justify-center cursor-pointer text-center no-underline text-gray-700"
						:class="{ 'pointer-events-none opacity-70': isLoading }"
						:href="googleLoginUrl">
						<img src="/images/google-icon.svg" alt="Google" class="w-5 h-5 mr-2" />
						Google
					</a>
					<a
						:href="githubLoginUrl"
						class="flex-1 py-3 px-4 border border-gray-300 rounded-lg hover:bg-gray-50 transition-colors flex items-center justify-center cursor-pointer text-center no-underline text-gray-700"
						:class="{ 'pointer-events-none opacity-70': isLoading }">
						<img src="/images/github-icon.svg" alt="GitHub" class="w-5 h-5 mr-2" />
						GitHub
					</a>
				</div>

				<!--  -->

				<!-- Action Buttons -->
				<div class="flex mt-6 border-t border-gray-200">
					<button
						type="button"
						class="flex-1 py-4 text-custom-teal font-medium text-[#81D8D0] hover:bg-gray-50 transition-colors"
						@click="$emit('switch-to-register')"
						:disabled="isLoading">
						CREATE ACOUNT
					</button>
					<button
						type="submit"
						class="flex-1 py-4 bg-custom-teal text-white bg-[#81D8D0] font-medium hover:bg-custom-teal-dark transition-colors flex justify-center items-center"
						:disabled="isLoading">
						<span v-if="isLoading" class="inline-block w-4 h-4 border-2 border-t-transparent border-white rounded-full animate-spin mr-2"></span>
						{{ isLoading ? "LOGGING IN..." : "LOG IN" }}
					</button>
				</div>
			</form>
		</div>
	</BaseModal>
</template>

<script setup>
import { ref, computed, inject } from "vue";
import BaseModal from "./BaseModal.vue";
import { useRouter } from "vue-router";
import { loginAPI, testCookieAPI } from "@/api";
import { withLoading } from "@/utils/loading";
import { useToast } from "primevue/usetoast";

const router = useRouter();
const toast = useToast();
const userStore = inject("userStore");

const props = defineProps({
	modelValue: {
		type: Boolean,
		required: true,
	},
});

const emit = defineEmits(["update:modelValue", "switch-to-register"]);

const isOpen = computed({
	get: () => props.modelValue,
	set: (value) => emit("update:modelValue", value),
});

const email = ref("");
const password = ref("");
const showPassword = ref(false);
const isLoading = ref(false);

// 从环境变量获取API基础URL
const apiBaseUrl = import.meta.env.VITE_API_BASE_URL || "https://api.ewaste.cc";
// const redirectAfter = encodeURIComponent("https://237za18506vu.vicp.fun");
const redirectAfter = encodeURIComponent("http://ewaste.cc");
const googleLoginUrl = computed(() => {
	return window.location.href.includes("localhost") ? "/oauth2/authorization/google" : `${apiBaseUrl}/auth/login/google`;
});
const githubLoginUrl = computed(() => {
	return window.location.href.includes("localhost") ? "http://localhost:8081/auth/login/github" : `${apiBaseUrl}/auth/login/github`;
});

const handleGoogleLogin = () => {
	window.location.href = "/proxy/oauth2/authorization/google";
};

const togglePassword = () => {
	showPassword.value = !showPassword.value;
};

const handleSubmit = async () => {
	if (isLoading.value) return;

	isLoading.value = true;

	try {
		const response = await withLoading(async () => {
			const res = await loginAPI(email.value, password.value);
			return res;
		}, `Logging in...`);

		testCookieAPI();

		const userData = {
			username: response.username || email.value.split("@")[0],
			email: response.email || email.value,
			userId: response.userId || response.id,
			message: response.message,
		};

		localStorage.setItem("user", JSON.stringify(userData));

		if (userStore) {
			userStore.setUser(userData);
		}

		toast.add({
			severity: "success",
			summary: "Success",
			detail: response.message || "Login successful",
			life: 3000,
			position: "top-center",
		});

		// 关闭登录模态框
		emit("update:modelValue", false);
		emit("login-success");

		router.push("/user/info");
	} catch (error) {
		console.error("Login failed:", error);
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Login failed. Please check your credentials.",
			life: 3000,
			position: "top-center",
		});
	} finally {
		isLoading.value = false;
	}
};
</script>
