<template>
	<div class="bg-[#F5F5F5] bg-[url('/images/bg/background6.png')] bg-center bg-cover bg-no-repeat">
		<div class="mx-auto px-4 bg-[rgba(241,236,251,0.5)] min-h-screen relative">
			<!-- Breadcrumb navigation -->
			<div class="container mx-auto flex items-center text-sm py-6">
				<router-link to="/" class="text-[#0B7373] hover:text-teal-700 font-medium">Home</router-link>
				<span class="mx-2 text-[#0B7373]">></span>
				<router-link to="/data-service" class="text-[#0B7373] hover:text-teal-700 font-medium">Data Service</router-link>
				<span class="mx-2 text-[#0B7373]">></span>
				<router-link to="/data-service/retrieval" class="text-[#0B7373] hover:text-teal-700 font-medium">Survey</router-link>
				<span class="mx-2 text-[#0B7373]">></span>
				<span class="text-[#0B7373] font-medium">Confirm</span>
			</div>

			<!-- Main content -->
			<div class="container mx-auto">
				<h1 class="text-2xl font-bold mb-6 text-[#0B7373]">Check all the information of your order again.</h1>

				<div class="max-w-3xl">
					<!-- Order information table -->
					<div class="mb-8 border-t border-gray-300">
						<div class="flex border-b border-gray-300">
							<div class="w-1/3 py-3 px-4 font-bold text-gray-700 border-r border-solid border-gray-300">Category</div>
							<div class="w-2/3 py-3 px-4">Computers and Mobile Devices</div>
						</div>

						<div class="flex border-b border-gray-300">
							<div class="w-1/3 py-3 px-4 font-bold text-gray-700 border-r border-solid border-gray-300">Device name</div>
							<div class="w-2/3 py-3 px-4">{{ formData.deviceName || "Not specified" }}</div>
						</div>

						<div class="flex border-b border-gray-300">
							<div class="w-1/3 py-3 px-4 font-bold text-gray-700 border-r border-solid border-gray-300">Data Type</div>
							<div class="w-2/3 py-3 px-4">{{ formData.dataType }}</div>
						</div>

						<div class="flex border-b border-gray-300">
							<div class="w-1/3 py-3 px-4 font-bold text-gray-700 border-r border-solid border-gray-300">Data Size</div>
							<div class="w-2/3 py-3 px-4">{{ getSizeDisplay(formData.dataSize) }}</div>
						</div>

						<div class="flex border-b border-gray-300">
							<div class="w-1/3 py-3 px-4 font-bold text-gray-700 border-r border-solid border-gray-300">Storage Duration</div>
							<div class="w-2/3 py-3 px-4">{{ getDurationDisplay(formData.storageDuration) }}</div>
						</div>

						<div class="flex border-b border-gray-300">
							<div class="w-1/3 py-3 px-4 font-bold text-gray-700 border-r border-solid border-gray-300">Total Price</div>
							<div class="w-2/3 py-3 px-4">£{{ formData.totalPrice }}</div>
						</div>

						<!-- <div class="flex border-b border-gray-300">
							<div class="w-1/3 py-3 px-4 font-bold text-gray-700 border-r border-solid border-gray-300">Order Number</div>
							<div class="w-2/3 py-3 px-4">{{ orderNumber }}</div>
						</div> -->
						<div class="flex border-b border-gray-300">
							<div class="w-1/3 py-3 px-4 font-bold text-gray-700 border-r border-solid border-gray-300">Card Information</div>
							<div ref="cardElementRef" class="card-box w-2/3 py-3 px-4"></div>
						</div>
					</div>

					<!-- Checkboxes -->
					<div class="mb-8 space-y-4">
						<div class="flex items-start">
							<input type="checkbox" id="receive-emails" class="h-5 w-5 text-[#797979] focus:ring-[#797979] border-gray-300 rounded mt-1 mr-2" v-model="receiveEmails" />
							<label for="receive-emails" class="text-gray-700">I would like to xxxxx from www.xxx.com</label>
						</div>

						<div class="flex items-start">
							<input type="checkbox" id="agree-terms" class="h-5 w-5 text-[#797979] focus:ring-[#797979] border-gray-300 rounded mt-1 mr-2" v-model="agreeTerms" />
							<label for="agree-terms" class="text-gray-700">
								I agree to the
								<a href="#" class="text-[#0B7373] underline">privacy policy</a>
								and
								<a href="#" class="text-[#0B7373] underline">terms & conditions.</a>
							</label>
						</div>
					</div>

					<!-- Action buttons -->
					<div class="flex gap-4">
						<button type="button" class="bg-gray-500 hover:bg-gray-600 text-white px-16 py-2 rounded-md transition-colors duration-300" @click="goBack">Back</button>

						<button
							type="button"
							class="bg-[#81D8D0] hover:bg-[#6ecbc3] text-white px-16 py-2 rounded-md transition-colors duration-300 flex items-center justify-center"
							@click="submitAndPay">
							Submit & Payment
						</button>
					</div>
				</div>
			</div>
		</div>
	</div>

	<!-- Email Modal -->
	<div v-if="showEmailModal" class="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
		<div class="bg-white rounded-lg p-6 max-w-md w-full">
			<h2 class="text-xl font-bold mb-4 text-[#0B7373]">Enter Your Email</h2>
			<p class="mb-4 text-gray-700">Please provide your email to receive a secure link for your order.</p>
			<p class="mb-4 text-gray-700">Order Number: {{ orderNumber }}</p>
			<div class="mb-4">
				<label for="email" class="block text-gray-700 mb-1">Email Address</label>
				<input
					type="email"
					id="email"
					v-model="userEmail"
					class="w-full px-4 py-2 rounded-lg border border-gray-300 focus:outline-none focus:ring-1 focus:ring-[#81D8D0]"
					placeholder="your@email.com"
					:disabled="isSendingEmail" />
				<p v-if="emailError" class="text-red-500 text-sm mt-1">{{ emailError }}</p>
			</div>

			<div class="flex justify-end space-x-3">
				<button
					type="button"
					class="bg-gray-200 text-gray-700 px-4 py-2 rounded-md hover:bg-gray-300 transition-colors duration-200"
					@click="cancelEmailModal"
					:disabled="isSendingEmail">
					Cancel
				</button>
				<button
					type="button"
					class="bg-[#81D8D0] text-white px-4 py-2 rounded-md hover:bg-[#6ecbc3] transition-colors duration-200 flex items-center"
					@click="sendSecureLink"
					:disabled="isSendingEmail || !isValidEmail">
					<span v-if="isSendingEmail" class="inline-block w-4 h-4 border-2 border-t-transparent border-white rounded-full animate-spin mr-2"></span>
					{{ isSendingEmail ? "Sending..." : "Send" }}
				</button>
			</div>
		</div>
	</div>
</template>

<script setup>
import { ref, onMounted, inject, nextTick, computed } from "vue";
import { useRouter } from "vue-router";
import { useToast } from "primevue/usetoast";
import { requestDataRetrievalService, paySuccessSendEmailAPI } from "@/api";
import { withLoading } from "@/utils/loading";
import { loadStripe } from "@stripe/stripe-js";

const stripePromise = loadStripe(import.meta.env.VITE_API_STRIPE_KEY, {
	locale: "en",
});

const router = useRouter();
const toast = useToast();
const userStore = inject("userStore");

const cardElementRef = ref(null);
let stripe = null;
let elements = null;
let card = null;

const formData = ref({
	deviceName: "",
	dataType: "Files",
	dataSize: "Large",
	storageDuration: "Express",
	totalPrice: 55,
});
const orderNumber = ref();

// 协议同意状态
const receiveEmails = ref(false);
const agreeTerms = ref(false);

// Email modal related
const showEmailModal = ref(false);
const userEmail = ref("");
const emailError = ref("");
const isSendingEmail = ref(false);

// Validate email format
const isValidEmail = computed(() => {
	const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
	return emailPattern.test(userEmail.value);
});

// 获取数据大小显示文本
const getSizeDisplay = (size) => {
	const sizeMap = {
		Small: "< 5GB",
		Medium: "5GB - 50GB",
		Large: "50GB - 200GB",
		Huge: "> 200GB",
	};
	return sizeMap[size] || size;
};

// 获取存储时长显示文本
const getDurationDisplay = (duration) => {
	const durationMap = {
		Standard: "3-5 working days",
		Express: "< 48hrs",
		Longer: "< 3 month",
		Longest: "6 month",
	};
	return duration + (durationMap[duration] ? ` (${durationMap[duration]})` : "");
};

onMounted(() => {
	nextTick(async () => {
		stripe = await stripePromise;
		elements = stripe.elements();
		card = elements.create("card");
		card.mount(cardElementRef.value);
	});

	const storedData = localStorage.getItem("dataRetrievalFormData");
	if (storedData) {
		try {
			const parsedData = JSON.parse(storedData);
			formData.value = parsedData;
		} catch (error) {
			console.error("解析存储的表单数据出错:", error);
		}
	} else {
		router.push("/data-service/retrieval");
	}

	// Initialize email with user's email if logged in
	const user = userStore.getUser();
	if (user && user.email) {
		userEmail.value = user.email;
	}
});

const goBack = () => {
	router.push("/data-service/retrieval");
};

// Cancel email modal
const cancelEmailModal = () => {
	showEmailModal.value = false;
	emailError.value = "";
};

// Open email modal after payment success
const openEmailModal = () => {
	showEmailModal.value = true;
};

// Send secure link via API
const sendSecureLink = async () => {
	if (!isValidEmail.value) {
		emailError.value = "Please enter a valid email address";
		return;
	}

	if (!orderNumber.value) {
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "not found order number, please submit your order first",
			life: 3000,
		});
		return;
	}

	isSendingEmail.value = true;
	emailError.value = "";

	try {
		await withLoading(async () => {
			return await paySuccessSendEmailAPI(userEmail.value, orderNumber.value);
		}, "send email to " + userEmail.value + "...");

		toast.add({
			severity: "success",
			summary: "Success",
			detail: "Secure link has been sent to your email",
			life: 3000,
		});

		showEmailModal.value = false;

		router.push("/pay-success");
	} catch (error) {
		console.error("Error sending secure link:", error);
		emailError.value = error.message || "Failed to send secure link. Please try again.";

		toast.add({
			severity: "error",
			summary: "Error",
			detail: error.message || "Failed to send secure link. Please try again.",
			life: 3000,
		});
	} finally {
		isSendingEmail.value = false;
	}
};

const submitAndPay = async () => {
	if (!agreeTerms.value) {
		toast.add({
			severity: "warn",
			summary: "Warning",
			detail: "Please agree to the terms and conditions before proceeding",
			life: 3000,
		});
		return;
	}

	const user = userStore.getUser();
	if (!user || !user.userId) {
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Please login first",
			life: 3000,
		});
		return;
	}

	const { token, error } = await stripe.createToken(card);
	if (error) {
		toast.add({
			severity: "error",
			summary: "Error",
			detail: error.message,
			life: 3000,
		});
		return;
	}
	const { id: stripeToken } = token;

	const requestData = {
		token: stripeToken,
		amount: formData.value.totalPrice,
		customerEmail: user.email,
		dataType: formData.value.dataType,
		dataSize: formData.value.dataSize,
		storageDuration: formData.value.storageDuration,
		dataDuration: formData.value.storageDuration,
		secureLink: import.meta.env.VITE_API_BASE_URL,
		deviceOwnerId: user.userId,
		price: formData.value.totalPrice,
		deviceName: formData.value.deviceName || "Unknown device",
	};

	try {
		const response = await withLoading(async () => {
			return await requestDataRetrievalService(requestData);
		}, "Processing your request...");

		toast.add({
			severity: "success",
			summary: "Success",
			detail: "Your data retrieval request has been submitted successfully",
			life: 3000,
		});
		orderNumber.value = response.orderNumber;

		// Open email modal instead of directly navigating
		openEmailModal();
	} catch (error) {
		console.error("数据检索服务请求失败:", error);

		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Failed to submit data retrieval request. Please try again.",
			life: 3000,
		});
	} finally {
		// 确保在任何情况下都清除loading状态
		console.log("请求完成，清除loading状态");
	}
};
</script>

<style>
/* Override the default checkbox color */
input[type="checkbox"]:checked {
	background-color: #797979;
	border-color: #797979;
	color: #797979;
}
</style>
