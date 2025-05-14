<template>
	<BaseModal v-model="isOpen" :closeOnBackdrop="false">
		<div class="py-4">
			<h2 class="text-center text-xl font-medium text-custom-teal mb-8 text-[#81D8D0]">CREATE AN ACCOUNT FOR E-WASTE</h2>

			<form @submit.prevent="handleSubmit" class="space-y-6 px-6">
				<!-- Name Inputs -->
				<div class="grid grid-cols-2 gap-4">
					<div>
						<input
							type="text"
							v-model="firstName"
							placeholder="First Name"
							class="w-full px-4 py-3 rounded-lg border border-gray-200 focus:outline-none focus:ring-1 focus:ring-custom-teal"
							required />
					</div>
					<div>
						<input
							type="text"
							v-model="lastName"
							placeholder="Last Name"
							class="w-full px-4 py-3 rounded-lg border border-gray-200 focus:outline-none focus:ring-1 focus:ring-custom-teal"
							required />
					</div>
				</div>

				<!-- Email Input -->
				<div>
					<input
						type="email"
						v-model="email"
						placeholder="your@email.com"
						class="w-full px-4 py-3 rounded-lg border border-gray-200 focus:outline-none focus:ring-1 focus:ring-custom-teal"
						required />
				</div>

				<!-- Password Input -->
				<div class="relative">
					<input
						:type="showPassword ? 'text' : 'password'"
						v-model="password"
						placeholder="Create your password"
						class="w-full px-4 py-3 rounded-lg border border-gray-200 focus:outline-none focus:ring-1 focus:ring-custom-teal"
						required />
					<button type="button" @click="togglePassword" class="absolute right-3 top-1/2 -translate-y-1/2">
						<img :src="showPassword ? '/images/eye-off.png' : '/images/eye.png'" alt="toggle password" class="w-6 h-6 text-custom-teal" />
					</button>
				</div>

				<!-- Password Requirements -->
				<p class="text-sm text-custom-teal text-[#81D8D0]">
					Please enter a password longer than 8 characters containing at least one capital letter and at least one numerical character.
				</p>

				<!-- Consent Checkboxes -->
				<div class="space-y-4">
					<div class="flex items-start gap-2">
						<input type="checkbox" id="privacy" v-model="privacyConsent" class="mt-1" required />
						<label for="privacy" class="text-sm text-custom-teal text-[#81D8D0]">
							I consent to my data being processed as defined in the
							<a href="#" class="underline">privacy statement</a>
							in connection with my customer account.
						</label>
					</div>
					<div class="flex items-start gap-2">
						<input type="checkbox" id="updates" v-model="updatesConsent" class="mt-1" />
						<label for="updates" class="text-sm text-custom-teal text-[#81D8D0]"> I would like to receive news and updates from www.xxx.com </label>
					</div>
				</div>

				<!-- Action Buttons -->
				<div class="flex mt-6 border-t border-gray-200">
					<button
						type="button"
						class="flex-1 py-4 text-custom-teal font-medium text-[#81D8D0] hover:bg-gray-50 transition-colors"
						@click="$emit('switch-to-login')"
						:disabled="formSubmitting">
						BACK
					</button>
					<button
						type="submit"
						class="flex-1 py-4 bg-custom-teal text-white bg-[#81D8D0] font-medium hover:bg-custom-teal-dark transition-colors flex justify-center items-center"
						:disabled="formSubmitting">
						<span v-if="formSubmitting" class="inline-block w-4 h-4 border-2 border-t-transparent border-white rounded-full animate-spin mr-2"></span>
						{{ formSubmitting ? "REGISTERING..." : "CREATE ACCOUNT" }}
					</button>
				</div>
			</form>
		</div>
	</BaseModal>
</template>

<script setup>
import { ref, computed } from "vue";
import BaseModal from "./BaseModal.vue";
import { registerOwner } from "@/api";
import { withLoading } from "@/utils/loading";
import { useToast } from "primevue/usetoast";

const toast = useToast();

const props = defineProps({
	modelValue: {
		type: Boolean,
		required: true,
	},
});

const emit = defineEmits(["update:modelValue", "switch-to-login"]);

const isOpen = computed({
	get: () => props.modelValue,
	set: (value) => emit("update:modelValue", value),
});

const firstName = ref("");
const lastName = ref("");
const email = ref("");
const password = ref("");
const showPassword = ref(false);
const privacyConsent = ref(true);
const updatesConsent = ref(true);
const formSubmitting = ref(false);

const togglePassword = () => {
	showPassword.value = !showPassword.value;
};

const handleSubmit = async () => {
	if (formSubmitting.value) return;
	
	formSubmitting.value = true;
	
	try {
		// 使用全局加载服务包装异步请求
		await withLoading(async () => {
			const result = await registerOwner({
				firstName: firstName.value,
				lastName: lastName.value,
				email: email.value,
				password: password.value,
			});
			return result; // 确保有返回值
		}, `Registering ${email.value}...`);

		toast.add({
			severity: "success",
			summary: "Success",
			detail: `user ${firstName.value} ${lastName.value} Registration successful`,
			life: 3000,
			position: "top-center",
		});

		firstName.value = "";
		lastName.value = "";
		email.value = "";
		password.value = "";
		privacyConsent.value = false;
		updatesConsent.value = false;

		isOpen.value = false;
		emit("switch-to-login");
	} catch (error) {
		console.error("Registration failed:", error);
	} finally {
		formSubmitting.value = false;
	}
};
</script>

<style scoped>
:deep(.p-dialog-mask) {
  background-color: rgba(0, 0, 0, 0.4);
}

:deep(.p-dialog) {
  background: transparent;
  box-shadow: none;
  border: none;
}

:deep(.p-dialog-content) {
  background: transparent;
  padding: 0;
}

:deep(.p-progress-spinner-circle) {
  stroke: #81D8D0 !important;
}
</style>
