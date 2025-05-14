<template>
	<div class="bg-[url('/images/bg/background3.png')] bg-center bg-cover bg-no-repeat min-h-screen">
		<div class="container mx-auto py-12 px-4 mt-6">
			<!-- 面包屑导航 -->
			<div class="py-3 mb-4">
				<div class="container mx-auto flex items-center text-sm">
					<router-link to="/" class="text-[#0B7373] hover:text-teal-700">Home</router-link>
					<span class="mx-2 text-gray-500">></span>
					<router-link to="/recycle-now" class="text-[#0B7373] hover:text-teal-700">Recycle Now</router-link>
					<span class="mx-2 text-gray-500">></span>
					<router-link to="/recycle/recycle" class="text-[#0B7373] hover:text-teal-700">Recycle</router-link>
					<span class="mx-2 text-gray-500">></span>
					<span class="text-gray-700">Confirm</span>
				</div>
			</div>

			<!-- 确认信息 -->
			<div class="bg-white/40 rounded-lg shadow-lg p-8 mb-8">
				<h2 class="text-2xl font-bold mb-6 text-[#0B7373]">Check all the information of your device again.</h2>

				<!-- 设备信息表格 -->
				<div class="border border-gray-200 rounded-lg overflow-hidden">
					<table class="min-w-full divide-y divide-gray-200">
						<tbody class="divide-y divide-gray-200">
							<tr>
								<td class="px-6 py-4 whitespace-nowrap w-1/3 border-r border-gray-200">
									<div class="text-sm font-bold text-gray-700">Category</div>
								</td>
								<td class="px-6 py-4 whitespace-nowrap">
									<div class="text-sm text-gray-900">{{ deviceData.classification || "Recycle" }}</div>
								</td>
							</tr>
							<tr>
								<td class="px-6 py-4 whitespace-nowrap w-1/3 border-r border-gray-200">
									<div class="text-sm font-bold text-gray-700">Device Type</div>
								</td>
								<td class="px-6 py-4 whitespace-nowrap">
									<div class="text-sm text-gray-900">{{ deviceData.type }}</div>
								</td>
							</tr>
							<tr>
								<td class="px-6 py-4 whitespace-nowrap w-1/3 border-r border-gray-200">
									<div class="text-sm font-bold text-gray-700">Device Brand</div>
								</td>
								<td class="px-6 py-4 whitespace-nowrap">
									<div class="text-sm text-gray-900">{{ deviceData.brand }}</div>
								</td>
							</tr>
							<tr>
								<td class="px-6 py-4 whitespace-nowrap w-1/3 border-r border-gray-200">
									<div class="text-sm font-bold text-gray-700">Device Name</div>
								</td>
								<td class="px-6 py-4 whitespace-nowrap">
									<div class="text-sm text-gray-900">{{ deviceData.name ? deviceData.name.replace(/_/g, " ") : "" }}</div>
								</td>
							</tr>
							<tr>
								<td class="px-6 py-4 whitespace-nowrap w-1/3 border-r border-gray-200">
									<div class="text-sm font-bold text-gray-700">Device Color</div>
								</td>
								<td class="px-6 py-4 whitespace-nowrap">
									<div class="text-sm text-gray-900">{{ deviceData.color }}</div>
								</td>
							</tr>
							<tr>
								<td class="px-6 py-4 whitespace-nowrap w-1/3 border-r border-gray-200">
									<div class="text-sm font-bold text-gray-700">Device Storage</div>
								</td>
								<td class="px-6 py-4 whitespace-nowrap">
									<div class="text-sm text-gray-900">{{ deviceData.storage }}{{ deviceData.storage && !isNaN(deviceData.storage) ? "GB" : "" }}</div>
								</td>
							</tr>
							<tr>
								<td class="px-6 py-4 whitespace-nowrap w-1/3 border-r border-gray-200">
									<div class="text-sm font-bold text-gray-700">Device Grade</div>
								</td>
								<td class="px-6 py-4 whitespace-nowrap">
									<div class="text-sm text-gray-900">
										{{ getGradeDescription(deviceData.grade) }}
									</div>
								</td>
							</tr>
							<tr v-if="deviceData.suggestedPrice">
								<td class="px-6 py-4 whitespace-nowrap w-1/3 border-r border-gray-200">
									<div class="text-sm font-bold text-gray-700">Suggested Price</div>
								</td>
								<td class="px-6 py-4 whitespace-nowrap">
									<div class="text-sm text-gray-900">£{{ deviceData.suggestedPrice }}</div>
								</td>
							</tr>
						</tbody>
					</table>
				</div>

				<!-- 同意条款 -->
				<div class="mt-8 space-y-4">
					<div class="flex items-start">
						<input id="terms" v-model="terms" name="terms" type="checkbox" class="h-4 w-4 text-[#0B7373] focus:ring-[#0B7373] border-gray-300 rounded mt-1" />
						<label for="terms" class="ml-2 block text-sm text-gray-700 font-bold"> I would like to receive news and updates from www.xxx.com </label>
					</div>
					<div class="flex items-start">
						<input id="privacy" v-model="privacy" name="privacy" type="checkbox" class="h-4 w-4 text-[#0B7373] focus:ring-[#0B7373] border-gray-300 rounded mt-1" required />
						<label for="privacy" class="ml-2 block text-sm text-gray-700 font-bold"> I agree to the privacy policy and terms & conditions. </label>
					</div>
				</div>
			</div>

			<!-- 按钮 -->
			<div class="flex pt-4 gap-8">
				<button
					type="button"
					class="bg-gray-500 hover:bg-gray-600 text-white px-28 py-2 shadow-lg shadow-[#aaaaaa] rounded-md transition-colors duration-300 flex items-center"
					@click="goBack"
					:disabled="isSubmitting">
					Back
				</button>
				<button
					type="button"
					class="bg-[#81D8D0] hover:bg-[#6ecbc3] shadow-lg shadow-[#6ecbc3] text-white px-28 py-2 rounded-md transition-colors duration-300 flex items-center justify-center"
					@click="submit"
					:disabled="!privacy || isSubmitting">
					<span v-if="isSubmitting" class="w-4 h-4 border-2 border-t-transparent border-white rounded-full animate-spin mr-2"></span>
					{{ isSubmitting ? "Submitting..." : "Submit" }}
				</button>
			</div>
		</div>
	</div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { useRouter } from "vue-router";
import { useToast } from "primevue/usetoast";
import { saveRecycleDevice, confirmRecycleOrder, generateDeviceQrCode } from "@/api";
import { withLoading } from "@/utils/loading";

const router = useRouter();
const toast = useToast();

const deviceData = ref({});
const terms = ref(false);
const privacy = ref(false);
const isSubmitting = ref(false);

// 获取等级描述
const getGradeDescription = (grade) => {
	switch (grade) {
		case "A":
			return "A (Brand New - Mint condition, no signs of use)";
		case "B":
			return "B (Like New - Excellent condition, minimal wear)";
		case "C":
			return "C (Good - Good condition, some signs of use)";
		case "D":
			return "D (Fair - Fair condition, visible wear)";
		default:
			return grade || "";
	}
};

onMounted(() => {
	const storedData = localStorage.getItem("recycleDeviceData");
	if (storedData) {
		try {
			deviceData.value = JSON.parse(storedData);
		} catch (e) {
			console.error("Failed to parse device data:", e);
			toast.add({
				severity: "error",
				summary: "Error",
				detail: "Failed to load device information",
				life: 3000,
			});
			router.push("/recycle-now");
		}
	} else {
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "No device information found",
			life: 3000,
		});
		router.push("/recycle-now");
	}
});

const goBack = () => {
	router.go(-1);
};

const submit = async () => {
	if (!privacy.value) {
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "You must agree to the privacy policy and terms",
			life: 3000,
		});
		return;
	}

	if (isSubmitting.value) return;
	isSubmitting.value = true;

	try {
		// 1. 首先保存设备信息
		const saveResponse = await withLoading(async () => {
			return await saveRecycleDevice(deviceData.value);
		}, "Saving device information...");

		// 获取设备ID
		const deviceId = saveResponse.deviceId;
		if (!deviceId) {
			throw new Error("Failed to get device ID");
		}

		// 2. 确认回收订单
		await withLoading(async () => {
			return await confirmRecycleOrder(deviceId);
		}, "Confirming QR...");

		// 3. 生成设备二维码
		const qrCodeResponse = await withLoading(async () => {
			return await generateDeviceQrCode(deviceData.value.userid, deviceId);
		}, "Generating QR code...");
		const resultData = {
			deviceId: deviceId,
			deviceType: deviceData.value.type,
			deviceBrand: deviceData.value.brand,
			deviceName: deviceData.value.name,
			price: deviceData.value.suggestedPrice,
		};

		localStorage.setItem("recycleResultData", JSON.stringify(resultData));

		try {
			let base64Image = qrCodeResponse;
			localStorage.setItem("recycleQrCodeImage", base64Image);

			// 显示成功消息
			toast.add({
				severity: "success",
				summary: "Success",
				detail: "Device information submitted successfully",
				life: 3000,
			});

			localStorage.removeItem("recycleDeviceData");

			router.push("/recycle/result");
		} catch (error) {
			console.error("Failed to process QR code:", error);
			localStorage.setItem("recycleQrCodeError", "true");

			toast.add({
				severity: "success",
				summary: "Success",
				detail: "Device information submitted successfully",
				life: 3000,
			});

			localStorage.removeItem("recycleDeviceData");

			// 导航到结果页面
			router.push("/recycle/result");
		}
	} catch (error) {
		console.error("Failed to submit device information:", error);
		toast.add({
			severity: "error",
			summary: "Error",
			detail: error.message || "Failed to submit device information",
			life: 3000,
		});
		isSubmitting.value = false;
	}
};
</script>
