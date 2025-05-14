<template>
	<div class="bg-[url('/images/bg/background5.png')] bg-center bg-cover bg-no-repeat min-h-screen pt-6">
		<div class="bg-[rgba(241,236,251,0.2)]">
			<div class="container mx-auto py-12 px-4">
				<!-- 面包屑导航 -->
				<div class="py-3 mb-4">
					<div class="container mx-auto flex items-center text-sm">
						<router-link to="/" class="text-[#0B7373] hover:text-teal-700">Home</router-link>
						<span class="mx-2 text-gray-500">></span>
						<router-link to="/recycle-now" class="text-[#0B7373] hover:text-teal-700">Recycle Now</router-link>
						<span class="mx-2 text-gray-500">></span>
						<router-link to="/recycle/unknown" class="text-[#0B7373] hover:text-teal-700">Unknown</router-link>
						<span class="mx-2 text-gray-500">></span>
						<span class="text-gray-700">Confirm</span>
					</div>
				</div>

				<!-- 确认信息 -->
				<div class="bg-white/40 rounded-lg shadow-lg p-8 mb-8">
					<h2 class="text-2xl font-bold mb-6 text-[#0B7373]">Check all the information of your device again.</h2>

					<!-- 设备信息表格 -->
					<div class="border border-gray-200 rounded-lg overflow-hidden">
						<table class="min-w-full">
							<tbody>
								<tr class="border-b border-gray-200">
									<td class="px-6 py-4 whitespace-nowrap w-1/3 border-r border-gray-200">
										<div class="text-sm font-bold text-gray-700">Category</div>
									</td>
									<td class="px-6 py-4 whitespace-nowrap">
										<div class="text-sm text-gray-900">{{ deviceData.deviceClassification || 'Unknown' }}</div>
									</td>
								</tr>
								<tr class="border-b border-gray-200">
									<td class="px-6 py-4 w-1/3 border-r border-gray-200">
										<div class="text-sm font-bold text-gray-700">Short Brief</div>
									</td>
									<td class="px-6 py-4">
										<div class="text-sm text-gray-900">
											{{ deviceData.description || 'No description provided' }}
										</div>
									</td>
								</tr>
								<tr>
									<td class="px-6 py-4 whitespace-nowrap w-1/3 border-r border-gray-200">
										<div class="text-sm font-bold text-gray-700">Device pictures</div>
									</td>
									<td class="px-6 py-4">
										<div class="flex flex-wrap gap-2">
											<div v-for="(imageUrl, index) in fullImageUrls" :key="index" class="w-32 h-32">
												<img :src="imageUrl" alt="Device" class="w-full h-full object-cover border border-gray-200" />
											</div>
											<div v-if="!deviceData.imageUrls || deviceData.imageUrls.length === 0" class="text-sm text-gray-500">
												No images uploaded
											</div>
										</div>
									</td>
								</tr>
							</tbody>
						</table>
					</div>

					<!-- 同意条款 -->
					<div class="mt-8 space-y-4">
						<div class="flex items-start">
							<input id="terms" name="terms" type="checkbox" v-model="termsAccepted" class="h-4 w-4 text-[#0B7373] focus:ring-[#0B7373] border-gray-300 rounded mt-1" />
							<label for="terms" class="ml-2 block text-sm text-gray-700 font-bold"> I would like to xxxxx from www.xxx.com </label>
						</div>
						<div class="flex items-start">
							<input id="privacy" name="privacy" type="checkbox" v-model="privacyAccepted" class="h-4 w-4 text-[#0B7373] focus:ring-[#0B7373] border-gray-300 rounded mt-1" />
							<label for="privacy" class="ml-2 block text-sm text-gray-700 font-bold"> I agree to the privacy policy and terms & conditions. </label>
						</div>
					</div>
				</div>

				<!-- 按钮 -->
				<div class="flex pt-4 gap-8">
					<button
						type="button"
						class="bg-gray-500 hover:bg-gray-600 text-white px-28 py-2 shadow-lg shadow-[#aaaaaa] rounded-md transition-colors duration-300 flex items-center"
						@click="goBack">
						Back
					</button>
					<button
						type="button"
						class="bg-[#81D8D0] hover:bg-[#6ecbc3] shadow-lg shadow-[#6ecbc3] text-white px-28 py-2 rounded-md transition-colors duration-300 flex items-center"
						:disabled="!termsAccepted || !privacyAccepted"
						@click="submit">
						Submit
					</button>
				</div>
			</div>
		</div>
	</div>
</template>

<script setup>
import { ref, onMounted, reactive, computed } from "vue";
import { useRouter } from "vue-router";
import { useToast } from "primevue/usetoast";

const router = useRouter();
const toast = useToast();
const termsAccepted = ref(false);
const privacyAccepted = ref(false);

// 判断当前环境是否是生产环境
const apiUploadUrl = window.location.href.includes("localhost") ? "http://localhost:8081" : import.meta.env.VITE_API_UPLOAD_URL;

// 设备数据
const deviceData = reactive({
	description: "",
	deviceClassification: "unknown",
	userId: "",
	imageUrls: [],
});

// 图片完整URL（添加基础URL前缀）
const fullImageUrls = computed(() => {
	return deviceData.imageUrls.map((url) => {
		// 如果URL已经是完整URL（以http或https开头），则不添加前缀
		if (url.startsWith("http://") || url.startsWith("https://")) {
			return url;
		}
		// 否则添加基础URL前缀
		return `${apiUploadUrl}${url}`;
	});
});

// 在组件挂载时从localStorage读取数据
onMounted(() => {
	try {
		const storedData = localStorage.getItem("unknownDeviceData");
		if (!storedData) {
			toast.add({
				severity: "warn",
				summary: "Warning",
				detail: "No device information found. Please fill the form first.",
				life: 3000,
			});
			router.push("/recycle/unknown");
			return;
		}

		// 解析数据
		const parsedData = JSON.parse(storedData);
		Object.assign(deviceData, parsedData);

		console.log("Loaded device data:", deviceData);
		console.log("Full image URLs:", fullImageUrls.value);
	} catch (error) {
		console.error("Failed to load device data:", error);
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Failed to load device information",
			life: 3000,
		});
		router.push("/recycle/unknown");
	}
});

const goBack = () => {
	router.go(-1);
};

const submit = () => {
	if (!termsAccepted.value || !privacyAccepted.value) {
		toast.add({
			severity: "warn",
			summary: "Warning",
			detail: "Please accept the terms and conditions",
			life: 3000,
		});
		return;
	}
	
	router.push("/recycle/unknown-result");
};
</script>
