<template>
	<div class="bg-white w-full rounded-lg p-4 md:p-6 max-w-3xl mx-auto">
		<!-- 加载状态 -->
		<div v-if="loading" class="flex flex-col items-center justify-center py-12">
			<div class="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-[#81D8D0] mb-4"></div>
			<p class="text-gray-600">Loading order details ...</p>
		</div>

		<!-- 错误状态 -->
		<div v-else-if="error" class="text-center py-12">
			<div class="mb-4 text-red-500 text-5xl">
				<i class="fas fa-exclamation-circle"></i>
			</div>
			<h3 class="text-lg font-medium text-gray-900 mb-2">Failed to load order details</h3>
			<p class="text-gray-500 mb-4">{{ error }}</p>
			<button @click="fetchOrderDetails" class="bg-[#0B7373] text-white rounded-md px-6 py-2 text-base font-medium">Retry</button>
		</div>

		<!-- 订单详情内容 -->
		<div v-else>
			<!-- 标题和Logo部分 -->
			<div class="flex items-center mb-6">
				<div class="w-24">
					<img src="/images/logo.png" alt="Logo" class="w-20 h-20" />
				</div>
				<h1 class="text-2xl font-bold text-gray-800 flex-1 text-center pr-24">Order Detail</h1>
			</div>

			<!-- 订单信息表格 -->
			<div class="border rounded-lg overflow-hidden">
				<table class="w-full">
					<tbody>
						<tr class="border-b">
							<td class="py-3 px-4 bg-gray-50 font-medium text-gray-700 w-2/5">Order Number</td>
							<td class="py-3 px-4">{{ order.orderNumber || order.id || "DO01012020xxxx" }}</td>
						</tr>
						<tr class="border-b">
							<td class="py-3 px-4 bg-gray-50 font-medium text-gray-700">Device Name</td>
							<td class="py-3 px-4">{{ order.deviceName || "" }}</td>
						</tr>
						<tr class="border-b">
							<td class="py-3 px-4 bg-gray-50 font-medium text-gray-700">Data Type</td>
							<td class="py-3 px-4">{{ order.dataType || "" }}</td>
						</tr>
						<tr class="border-b">
							<td class="py-3 px-4 bg-gray-50 font-medium text-gray-700">Data Size</td>
							<td class="py-3 px-4">{{ order.dataSize || "" }}</td>
						</tr>
						<tr class="border-b">
							<td class="py-3 px-4 bg-gray-50 font-medium text-gray-700">Storage Duration</td>
							<td class="py-3 px-4">{{ order.storageDuration || "" }}</td>
						</tr>
						<tr class="border-b">
							<td class="py-3 px-4 bg-gray-50 font-medium text-gray-700">Price</td>
							<td class="py-3 px-4">£{{ order.price || "0" }}</td>
						</tr>
						<tr class="border-b">
							<td class="py-3 px-4 bg-gray-50 font-medium text-gray-700">Created Time</td>
							<td class="py-3 px-4">{{ formatDateTime(order.createdTime || order.createdAt) || "" }}</td>
						</tr>
						<tr>
							<td class="py-3 px-4 bg-gray-50 font-medium text-gray-700">State</td>
							<td class="py-3 px-4 flex items-center justify-between">
								<span>{{ order.status || "Processing" }}</span>
								<button v-if="order.status === 'Completed'" class="bg-[#9FD8D7] text-white rounded-full px-6 py-2 text-sm font-medium" @click="handleRetrieve">Retrieve</button>
							</td>
						</tr>
					</tbody>
				</table>
			</div>

			<!-- 提示信息 -->
			<div class="mt-4 text-red-500 text-sm">
				<p>After the storage period expires, the data will be automatically deleted. You can extend the data retention period for up to 6 months in the order details.</p>
			</div>

			<!-- Retrieve My Data button -->
			<div class="mt-6 flex justify-center" v-if="order">
				<button
					@click="handleDataRetrieval"
					:disabled="dataRetrievalSuccess"
					:class="[
						'py-3 px-6 rounded-md font-medium transition-colors duration-300',
						dataRetrievalSuccess ? 'bg-gray-400 text-white cursor-not-allowed' : 'bg-[#0B7373] text-white hover:bg-[#095e5e]',
					]">
					{{ dataRetrievalSuccess ? "Data Retrieved Successfully" : "Retrieve My Data" }}
				</button>
			</div>

			<!-- Success message -->
			<div v-if="successMessage" class="mt-4 text-center text-green-600 font-medium">
				{{ successMessage }}
			</div>
		</div>
	</div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { getDataOrderDetail } from "@/api/index";
import { withLoading } from "@/utils/loading";
import { useToast } from "primevue/usetoast";

const toast = useToast();

const order = ref();
const loading = ref(true);
const error = ref(null);
const orderId = ref("");
const dataRetrievalSuccess = ref(false);
const successMessage = ref("");

// 格式化日期时间
const formatDateTime = (dateTime) => {
	if (!dateTime) return "";

	try {
		const date = new Date(dateTime);
		return date.toLocaleString("en-GB", {
			day: "2-digit",
			month: "2-digit",
			year: "numeric",
			hour: "2-digit",
			minute: "2-digit",
			second: "2-digit",
		});
	} catch (e) {
		console.error("Date formatting error:", e);
		return dateTime;
	}
};

// 从URL获取订单ID
const getOrderIdFromUrl = () => {
	const urlParams = new URLSearchParams(window.location.search);
	const id = urlParams.get("orderId");
	if (!id) {
		error.value = "Order ID not found, please check the URL";
		loading.value = false;
		return false;
	}
	orderId.value = id;
	return true;
};

// 获取订单详情
const fetchOrderDetails = async () => {
	if (!orderId.value && !getOrderIdFromUrl()) {
		return;
	}

	loading.value = true;
	error.value = null;

	try {
		// 调用API获取订单详情
		const response = await getDataOrderDetail(orderId.value);
		if (response) {
			order.value = response;
			console.log("订单详情:", order.value);
		} else {
			error.value = "Order data not found";
		}
	} catch (err) {
		console.error("获取订单详情失败:", err);
		error.value = err.message || "Failed to get order details, please try again later";
	} finally {
		loading.value = false;
	}
};

// 处理取回数据
const handleRetrieve = async () => {
	try {
		// 这里可以添加调用取回数据的API
		console.log("取回数据，订单ID:", orderId.value);

		// 模拟成功提示
		alert("Data has been successfully retrieved!");
	} catch (err) {
		console.error("取回数据失败:", err);
		alert("取回数据失败: " + (err.message || "Unknown error"));
	}
};

// 数据回收
const handleDataRetrieval = async () => {
	try {
		withLoading(async () => {
			await new Promise((resolve) => setTimeout(resolve, 800));
		}, "Retrieving data...");
		dataRetrievalSuccess.value = true;
		toast.add({
			severity: "success",
			summary: "Success",
			detail: "Your data has been successfully retrieved!",
			life: 3000,
			position: "top-center",
		});
	} catch (err) {
		console.error("Data retrieval failed:", err);
		successMessage.value = "Failed to retrieve data: " + (err.message || "Unknown error");
	}
};

// 组件挂载时获取订单详情
onMounted(() => {
	fetchOrderDetails();
});
</script>
