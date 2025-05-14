<template>
	<div class="bg-[url('/images/bg/background3.png')] bg-center bg-cover bg-no-repeat min-h-screen">
		<div class="bg-[rgba(241,236,251,0.2)]">
			<div class="container mx-auto py-12 px-4">
				<div class="py-3 mb-4">
					<div class="container mx-auto flex items-center text-sm">
						<router-link to="/" class="text-[#0B7373] hover:text-teal-700">Home</router-link>
						<span class="mx-2 text-gray-500">></span>
						<router-link to="/recycle-now" class="text-[#0B7373] hover:text-teal-700">Recycle Now</router-link>
						<span class="mx-2 text-gray-500">></span>
						<router-link to="/recycle/recycle" class="text-[#0B7373] hover:text-teal-700">Recycle</router-link>
						<span class="mx-2 text-gray-500">></span>
						<span class="text-gray-700">Result</span>
					</div>
				</div>

				<div class="text-2xl font-bold text-left text-[#0B7373]">Your device information has been saved in the QR code below.</div>
				<div class="text-2xl font-bold text-left text-[#0B7373] mb-8">Please follow the instructions below to complete your recycling process.</div>

				<hr class="my-6" />

				<!-- 设备信息摘要 -->
				<div v-if="resultData" class="bg-white/50 rounded-lg p-6 mb-6 shadow-sm">
					<h3 class="text-xl font-bold text-[#0B7373] mb-4">Device Information</h3>
					<div class="grid grid-cols-1 md:grid-cols-2 gap-4">
						<div>
							<p class="text-gray-700"><span class="font-semibold">Device Type:</span> {{ resultData.deviceType }}</p>
							<p class="text-gray-700"><span class="font-semibold">Brand:</span> {{ resultData.deviceBrand }}</p>
							<p class="text-gray-700"><span class="font-semibold">Model:</span> {{ resultData.deviceName }}</p>
						</div>
						<div>
							<p class="text-gray-700"><span class="font-semibold">Price:</span> £{{ resultData.price }}</p>
							<p class="text-gray-700"><span class="font-semibold">Device ID:</span> {{ resultData.deviceId }}</p>
						</div>
					</div>
				</div>

				<div class="p-6 rounded-lg mt-8">
					<ol class="text-left list-decimal list-inside space-y-2 text-gray-700">
						<li>Keep your QR code safe.</li>
						<li>Enter your postal code to find the nearest recycling center.</li>
						<li>Show the QR code to the staff for scanning.</li>
						<li>Once scanned, your device details will be displayed, and your 10% discount coupon will be activated.</li>
					</ol>
				</div>
				<hr class="mt-6" />

				<!-- 结果信息 -->
				<div class="rounded-lg p-8 mb-8">
					<div class="grid grid-cols-1 md:grid-cols-2 gap-8 mt-8">
						<div class="flex flex-col items-center justify-between h-full">
							<div class="border border-gray-300 p-2 w-64 mb-auto bg-white">
								<div class="p-2">
									<!-- 使用API返回的二维码图片 -->
									<img v-if="qrCodeImage" :src="qrCodeImage" alt="QR Code" class="w-full" />
									<!-- 加载中或无图片时显示占位符 -->
									<div v-else class="w-full aspect-square flex items-center justify-center bg-gray-100">
										<span v-if="isLoading" class="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-[#81D8D0]"></span>
										<span v-else class="text-gray-500">QR Code not available</span>
									</div>
								</div>
							</div>

							<div class="mt-auto pt-4">
								<button class="bg-[#81D8D0] hover:bg-[#6ecbc3] text-white px-6 py-3 rounded-md flex items-center" @click="downloadQRCode" :disabled="!qrCodeImage">
									<svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5 mr-2" viewBox="0 0 20 20" fill="currentColor">
										<path
											fill-rule="evenodd"
											d="M3 17a1 1 0 011-1h12a1 1 0 110 2H4a1 1 0 01-1-1zm3.293-7.707a1 1 0 011.414 0L9 10.586V3a1 1 0 112 0v7.586l1.293-1.293a1 1 0 111.414 1.414l-3 3a1 1 0 01-1.414 0l-3-3a1 1 0 010-1.414z"
											clip-rule="evenodd" />
									</svg>
									Download
								</button>
							</div>
						</div>

						<div class="flex flex-col justify-between h-full">
							<div class="border border-gray-300 rounded-lg overflow-hidden h-70 bg-gray-100 flex items-center justify-center mb-auto">
								<GoogleMap api-key="AIzaSyDMmkXSEkBNcKeQOOAjgfOCPUty_RUb3Og" class="w-full h-[300px]" :zoom="2" :disable-default-ui="true">
									<Marker :options="{ lat: 40.689247, lng: -74.044502 }" />
								</GoogleMap>
								<!-- <img src="/images/google-map.png" alt="Map" class="w-full h-full" /> -->
							</div>

							<div class="mt-auto pt-4">
								<div class="w-full flex space-x-2">
									<input
										type="text"
										placeholder="Enter your Postcode to search the nearest center"
										class="flex-1 p-3 border border-gray-200 rounded-md focus:outline-none focus:ring-1 focus:ring-[#81D8D0] shadow-sm" />
									<button class="bg-[#81D8D0] text-white px-6 py-3 rounded-md hover:bg-[#6ecbc3] transition-colors flex items-center justify-center">
										<svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5 mr-1" fill="none" viewBox="0 0 24 24" stroke="currentColor">
											<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
										</svg>
										<span>Search</span>
									</button>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</template>

<script setup>
import { GoogleMap, Marker } from "vue3-google-map";
import { ref, onMounted, onUnmounted } from "vue";
import { useToast } from "primevue/usetoast";

const toast = useToast();
const resultData = ref(null);
const qrCodeImage = ref(null);
const isLoading = ref(true);

// 从localStorage中获取结果数据
const loadResultData = () => {
	isLoading.value = true;
	try {
		// 获取设备信息
		const storedData = localStorage.getItem("recycleResultData");
		// 单独获取二维码图片数据
		const storedQrCodeBase64 = localStorage.getItem("recycleQrCodeImage");

		if (storedData) {
			resultData.value = JSON.parse(storedData);
			console.log("Parsed result data:", resultData.value ? `Found with deviceId: ${resultData.value.deviceId}` : "No valid data");

			if (storedQrCodeBase64) {
				qrCodeImage.value = storedQrCodeBase64;
			}
		}
	} catch (error) {
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Failed to load result data",
			life: 3000,
		});
	} finally {
		isLoading.value = false;
	}
};

// 组件挂载时
onMounted(async () => {
	loadResultData();
});

// 下载二维码图片
const downloadQRCode = () => {
	if (!qrCodeImage.value) {
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "No QR code available to download",
			life: 3000,
		});
		return;
	}

	try {
		// 将base64转换为Blob对象
		const base64Data = qrCodeImage.value.split(",")[1] || qrCodeImage.value;
		const byteCharacters = atob(base64Data);
		const byteArrays = [];

		for (let offset = 0; offset < byteCharacters.length; offset += 512) {
			const slice = byteCharacters.slice(offset, offset + 512);
			const byteNumbers = new Array(slice.length);

			for (let i = 0; i < slice.length; i++) {
				byteNumbers[i] = slice.charCodeAt(i);
			}

			const byteArray = new Uint8Array(byteNumbers);
			byteArrays.push(byteArray);
		}

		const blob = new Blob(byteArrays, { type: "image/png" });

		// 创建下载链接
		const link = document.createElement("a");
		link.href = URL.createObjectURL(blob);
		link.download = `recycle_qrcode_${resultData.value?.deviceId || "device"}.png`;
		document.body.appendChild(link);
		link.click();
		document.body.removeChild(link);

		// 清理URL对象
		URL.revokeObjectURL(link.href);

		toast.add({
			severity: "success",
			summary: "Success",
			detail: "QR Code downloaded successfully",
			life: 3000,
		});
	} catch (error) {
		console.error("Failed to download QR code:", error);
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Failed to download QR code",
			life: 3000,
		});
	}
};

// 组件卸载时清理资源
onUnmounted(() => {
	// 清除QR码相关的localStorage项，但保留结果数据以便用户可以再次查看基本信息
	// localStorage.removeItem('recycleResultData');
	localStorage.removeItem("recycleQrCodeImage");
	localStorage.removeItem("recycleQrCodeError");

	// 如果有使用URL.createObjectURL创建的blob URL，需要释放
	if (qrCodeImage.value && qrCodeImage.value.startsWith("blob:")) {
		URL.revokeObjectURL(qrCodeImage.value);
	}
});
</script>
