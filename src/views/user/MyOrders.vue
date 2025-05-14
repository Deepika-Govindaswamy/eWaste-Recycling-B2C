<template>
	<div class="space-y-6">
		<!-- 选项卡 -->
		<div class="flex border-b border-gray-200 mb-4">
			<button
				@click="
					activeTab = 'recycle';
					fetchOrders();
				"
				class="py-2 px-4 mr-2 text-base transition-colors"
				:class="activeTab === 'recycle' ? 'text-[#0B7373] border-b-2 border-[#0B7373] font-medium' : 'text-gray-500 hover:text-gray-700'">
				QR
			</button>
			<button
				@click="
					activeTab = 'unknown';
					fetchOrders();
				"
				class="py-2 px-4 mr-2 text-base transition-colors"
				:class="activeTab === 'unknown' ? 'text-[#0B7373] border-b-2 border-[#0B7373] font-medium' : 'text-gray-500 hover:text-gray-700'">
				Unknown Order
			</button>
			<button
				@click="
					activeTab = 'data';
					fetchOrders();
				"
				class="py-2 px-4 text-base transition-colors"
				:class="activeTab === 'data' ? 'text-[#0B7373] border-b-2 border-[#0B7373] font-medium' : 'text-gray-500 hover:text-gray-700'">
				Data Order
			</button>
		</div>

		<!-- 搜索栏 -->
		<div class="flex gap-4">
			<input
				type="text"
				v-model="searchQuery"
				placeholder="Search Order by Order Number"
				class="flex-1 px-4 py-2 border border-gray-300 rounded-md focus:ring-2 focus:ring-custom-teal focus:border-custom-teal" />
			<!-- <button @click="handleSearch" class="px-8 py-2 bg-[#9FD8D7] text-white rounded-md hover:bg-[#8BC8C7] transition-colors">Search</button> -->
		</div>

		<!-- 加载状态 -->
		<div v-if="loading" class="flex justify-center py-12">
			<div class="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-[#81D8D0]"></div>
		</div>

		<!-- 订单表格 -->
		<div v-else-if="filteredOrders.length > 0" class="bg-white rounded-lg shadow-sm overflow-x-auto">
			<table class="w-full">
				<thead>
					<tr class="bg-gray-50">
						<th class="px-6 py-3 text-left text-sm font-medium text-gray-600">OrderId</th>
						<th class="px-6 py-3 text-left text-sm font-medium text-gray-600">OrderType</th>
						<th class="px-6 py-3 text-left text-sm font-medium text-gray-600">Status</th>
						<th class="px-6 py-3 text-left text-sm font-medium text-gray-600">Price</th>
						<th class="px-6 py-3 text-left text-sm font-medium text-gray-600">createTime</th>
						<th class="px-6 py-3 text-left text-sm font-medium text-gray-600">More</th>
					</tr>
				</thead>
				<tbody class="divide-y divide-gray-200">
					<template v-for="(order, index) in filteredOrders" :key="order.id || order.deviceId">
						<!-- 订单数据行 -->
						<tr :class="index % 2 === 0 ? 'bg-[#F6FFF6]' : 'bg-white'">
							<td class="px-6 py-4 text-sm text-gray-900">{{ order.orderNumber || order.id }}</td>
							<td class="px-6 py-4 text-sm text-gray-900">
								{{ activeTab === "recycle" ? order.deviceType || "Standard" : activeTab === "unknown" ? "Unknown" : order.serviceType || "Data Service" }}
							</td>
							<td class="px-6 py-4 text-sm">
								<span :class="getStatusClass(order.status)">
									{{ order.status }}
								</span>
							</td>
							<td class="px-6 py-4 text-sm text-gray-900">£{{ order.price || "0" }}</td>
							<td class="px-6 py-4 text-sm text-gray-900">{{ formatDateTime(order) }}</td>
							<td class="px-6 py-4 text-sm">
								<button @click="viewOrderDetail(order)" class="text-[#0B7373] hover:underline">View</button>
							</td>
						</tr>
					</template>
				</tbody>
			</table>
		</div>

		<!-- 错误状态 -->
		<div v-else-if="error" class="text-center py-12">
			<div class="mb-4 text-red-500">
				<svg xmlns="http://www.w3.org/2000/svg" class="mx-auto h-12 w-12" fill="none" viewBox="0 0 24 24" stroke="currentColor">
					<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4m0 4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
				</svg>
			</div>
			<h3 class="text-lg font-medium text-gray-900 mb-2">Error loading orders</h3>
			<p class="text-gray-500">{{ error }}</p>
			<button @click="fetchOrders" class="mt-4 px-6 py-2 bg-custom-teal text-white rounded-lg hover:bg-custom-teal-dark transition-colors">Retry</button>
		</div>

		<!-- 空状态 -->
		<div v-else class="text-center py-12">
			<div class="mb-4">
				<svg xmlns="http://www.w3.org/2000/svg" class="mx-auto h-12 w-12 text-gray-400" fill="none" viewBox="0 0 24 24" stroke="currentColor">
					<path
						stroke-linecap="round"
						stroke-linejoin="round"
						stroke-width="2"
						d="M19 11H5m14 0a2 2 0 012 2v6a2 2 0 01-2 2H5a2 2 0 01-2-2v-6a2 2 0 012-2m14 0V9a2 2 0 00-2-2M5 11V9a2 2 0 012-2m0 0V5a2 2 0 012-2h6a2 2 0 012 2v2M7 7h10" />
				</svg>
			</div>
			<h3 class="text-lg font-medium text-gray-900 mb-2">No orders found</h3>
			<p class="text-gray-500">
				{{
					searchPerformed
						? "No orders match your search criteria."
						: `You have no ${activeTab === "recycle" ? "recycling" : activeTab === "unknown" ? "unknown device" : "data service"} orders yet.`
				}}
			</p>
			<button @click="clearSearch" v-if="searchPerformed" class="mt-4 mr-4 px-6 py-2 bg-gray-200 text-gray-700 rounded-lg hover:bg-gray-300 transition-colors">Clear Search</button>
			<button @click="startRecycling" class="mt-4 px-6 py-2 bg-custom-teal text-white rounded-lg hover:bg-custom-teal-dark transition-colors">Start Recycling</button>
		</div>

		<!-- 订单详情模态框 -->
		<BaseModal v-if="showDetailModal" custom-class="w-[40%]" v-model="showDetailModal">
			<div class="py-6 px-8 w-full">
				<h2 class="text-2xl font-medium text-gray-900 mb-8">{{ activeTab === "recycle" ? "Recycle" : activeTab === "unknown" ? "Unknown" : "Data Service" }} Order Details</h2>

				<table class="w-full">
					<tbody class="divide-y divide-gray-200">
						<tr>
							<td class="py-4 w-1/3">
								<span class="text-gray-600 font-medium">Order Number</span>
							</td>
							<td class="py-4 w-2/3">
								<span class="text-gray-900">{{ selectedOrder?.orderNumber || selectedOrder?.id || "N/A" }}</span>
							</td>
						</tr>
						<tr v-if="activeTab === 'recycle'">
							<td class="py-4">
								<span class="text-gray-600 font-medium">Service Type</span>
							</td>
							<td class="py-4">
								<span class="text-gray-900">{{ selectedOrder?.serviceType || selectedOrder?.deviceClassification || "N/A" }}</span>
							</td>
						</tr>
						<tr>
							<td class="py-4">
								<span class="text-gray-600 font-medium">Created Time</span>
							</td>
							<td class="py-4">
								<span class="text-gray-900">{{ formatDateTime(selectedOrder) }}</span>
							</td>
						</tr>
						<tr v-if="activeTab === 'recycle'">
							<td class="py-4">
								<span class="text-gray-600 font-medium">Device Type</span>
							</td>
							<td class="py-4">
								<span class="text-gray-900">{{ selectedOrder?.deviceType || "N/A" }}</span>
							</td>
						</tr>
						<tr v-if="activeTab === 'recycle'">
							<td class="py-4">
								<span class="text-gray-600 font-medium">Brand</span>
							</td>
							<td class="py-4">
								<span class="text-gray-900">{{ selectedOrder?.deviceBrand || "N/A" }}</span>
							</td>
						</tr>
						<tr v-if="activeTab === 'recycle'">
							<td class="py-4">
								<span class="text-gray-600 font-medium">Device Name</span>
							</td>
							<td class="py-4">
								<span class="text-gray-900">{{ selectedOrder?.deviceName || "N/A" }}</span>
							</td>
						</tr>
						<tr v-if="activeTab === 'recycle'">
							<td class="py-4">
								<span class="text-gray-600 font-medium">Storage</span>
							</td>
							<td class="py-4">
								<span class="text-gray-900">{{ selectedOrder?.deviceStorageCapacity || "N/A" }}</span>
							</td>
						</tr>
						<tr v-if="activeTab === 'recycle'">
							<td class="py-4">
								<span class="text-gray-600 font-medium">Color</span>
							</td>
							<td class="py-4">
								<span class="text-gray-900">{{ selectedOrder?.deviceColor || "N/A" }}</span>
							</td>
						</tr>
						<tr v-if="activeTab === 'recycle'">
							<td class="py-4">
								<span class="text-gray-600 font-medium">Grade</span>
							</td>
							<td class="py-4">
								<span class="text-gray-900">{{ selectedOrder?.deviceGrade || "N/A" }}</span>
							</td>
						</tr>
						<!-- Unknown设备特有字段 -->
						<tr v-if="activeTab === 'unknown'">
							<td class="py-4">
								<span class="text-gray-600 font-medium">Description</span>
							</td>
							<td class="py-4">
								<span class="text-gray-900">{{ selectedOrder?.description || "N/A" }}</span>
							</td>
						</tr>
						<tr v-if="activeTab === 'unknown' && selectedOrder?.replyText">
							<td class="py-4">
								<span class="text-gray-600 font-medium">Reply</span>
							</td>
							<td class="py-4">
								<span class="text-gray-900">{{ selectedOrder?.replyText }}</span>
							</td>
						</tr>
						<tr v-if="activeTab === 'unknown' && selectedOrder?.images && selectedOrder.images.length > 0">
							<td class="py-4">
								<span class="text-gray-600 font-medium">Device Images</span>
							</td>
							<td class="py-4">
								<div class="flex flex-wrap gap-2">
									<img v-for="(image, index) in selectedOrder.images" :key="index" :src="image" alt="Device" class="w-24 h-24 object-cover border border-gray-200 rounded" />
								</div>
							</td>
						</tr>
						<tr>
							<td class="py-4">
								<span class="text-gray-600 font-medium">Price</span>
							</td>
							<td class="py-4">
								<span class="text-gray-900">£{{ selectedOrder?.price || "N/A" }}</span>
							</td>
						</tr>
						<tr v-if="selectedOrder?.qrCode">
							<td class="py-4">
								<span class="text-gray-600 font-medium">QR Code</span>
							</td>
							<td class="py-4">
								<img :src="selectedOrder?.qrCode" alt="QR Code" class="w-32 h-32" />
							</td>
						</tr>
						<tr>
							<td class="py-4">
								<span class="text-gray-600 font-medium">Status</span>
							</td>
							<td class="py-4">
								<span :class="getStatusClass(selectedOrder?.status)">
									{{ selectedOrder?.status || "N/A" }}
								</span>
							</td>
						</tr>
						<!-- Data Service设备特有字段 -->
						<tr v-if="activeTab === 'data'">
							<td class="py-4">
								<span class="text-gray-600 font-medium">Service Type</span>
							</td>
							<td class="py-4">
								<span class="text-gray-900">{{ selectedOrder?.serviceType || "N/A" }}</span>
							</td>
						</tr>
						<tr v-if="activeTab === 'data'">
							<td class="py-4">
								<span class="text-gray-600 font-medium">Order Type</span>
							</td>
							<td class="py-4">
								<span class="text-gray-900">{{ selectedOrder?.orderType || "N/A" }}</span>
							</td>
						</tr>
						<tr v-if="activeTab === 'data'">
							<td class="py-4">
								<span class="text-gray-600 font-medium">Device Name</span>
							</td>
							<td class="py-4">
								<span class="text-gray-900">{{ selectedOrder?.deviceName || "N/A" }}</span>
							</td>
						</tr>
						<tr v-if="activeTab === 'data'">
							<td class="py-4">
								<span class="text-gray-600 font-medium">Data Type</span>
							</td>
							<td class="py-4">
								<span class="text-gray-900">{{ selectedOrder?.dataType || "N/A" }}</span>
							</td>
						</tr>
						<tr v-if="activeTab === 'data'">
							<td class="py-4">
								<span class="text-gray-600 font-medium">Data Size</span>
							</td>
							<td class="py-4">
								<span class="text-gray-900">{{ selectedOrder?.dataSize || "N/A" }}</span>
							</td>
						</tr>
						<tr v-if="activeTab === 'data'">
							<td class="py-4">
								<span class="text-gray-600 font-medium">Storage Duration</span>
							</td>
							<td class="py-4">
								<span class="text-gray-900">{{ selectedOrder?.storageDuration || "N/A" }}</span>
							</td>
						</tr>
						<tr v-if="activeTab === 'data' && selectedOrder?.retrievalStatus">
							<td class="py-4">
								<span class="text-gray-600 font-medium">Retrieval Status</span>
							</td>
							<td class="py-4">
								<span :class="getStatusClass(selectedOrder?.retrievalStatus)">
									{{ selectedOrder?.retrievalStatus }}
								</span>
							</td>
						</tr>
						<!-- 仅 Data Order 显示的扩展时长选项 -->
						<tr v-if="activeTab === 'data' && !isExtended">
							<td class="py-4">
								<span class="text-gray-600 font-medium">Extend Duration</span>
							</td>
							<td class="py-4">
								<div class="flex items-center justify-between">
									<div class="space-y-2">
										<label class="block">
											<input type="radio" v-model="extendDuration" value="3" class="form-radio text-[#0B7373]" />
											<span class="ml-2">Extend to 3 months</span>
										</label>
										<label class="block">
											<input type="radio" v-model="extendDuration" value="6" class="form-radio text-[#0B7373]" />
											<span class="ml-2">Extend to 6 months</span>
										</label>
									</div>
									<button class="px-6 py-2 bg-[#0B7373] text-white rounded-md transition-colors" @click="handleExtend">Extend</button>
								</div>
							</td>
						</tr>
					</tbody>
				</table>

				<!-- Return 按钮 -->
				<div class="mt-8 flex justify-center">
					<button @click="showDetailModal = false" class="bg-[#0B7373] text-white px-8 py-2 rounded-md text-lg font-medium hover:bg-[#096363] transition-colors">Return</button>
				</div>
			</div>
		</BaseModal>
	</div>
</template>

<script setup>
import { ref, onMounted, computed, inject } from "vue";
import { useRouter } from "vue-router";
import { useToast } from "primevue/usetoast";
import BaseModal from "../../components/BaseModal.vue";
import { searchRecycleOrder, searchUnknownOrder, searchDataOrder, getRecycleByUserIdOrder, getUnknownByUserId, getDataOrderByUserId } from "@/api";

const router = useRouter();
const toast = useToast();
const searchQuery = ref("");
const showDetailModal = ref(false);
const extendDuration = ref("3"); // 默认选中3个月
const isExtended = ref(false);
const selectedOrder = ref(null);
const orders = ref([]);
const loading = ref(false);
const error = ref(null);
const activeTab = ref("recycle"); // 默认选中Recycle选项卡
const searchPerformed = ref(false); // 是否执行过搜索

// 根据搜索条件过滤订单
const filteredOrders = computed(() => {
	if (!searchQuery.value) return orders.value;

	const query = searchQuery.value.toLowerCase();
	return orders.value.filter((order) => {
		return (
			(order.id && order.id.toString().toLowerCase().includes(query)) ||
			(order.orderNumber && order.orderNumber.toString().toLowerCase().includes(query)) ||
			(order.deviceClassification && order.deviceClassification.toLowerCase().includes(query)) ||
			(order.deviceType && order.deviceType.toLowerCase().includes(query)) ||
			(order.status && order.status.toLowerCase().includes(query)) ||
			(order.deviceBrand && order.deviceBrand.toLowerCase().includes(query)) ||
			// 数据订单特有字段
			(order.dataType && order.dataType.toLowerCase().includes(query)) ||
			(order.dataSize && order.dataSize.toLowerCase().includes(query)) ||
			(order.storageDuration && order.storageDuration.toLowerCase().includes(query)) ||
			(order.retrievalStatus && order.retrievalStatus.toLowerCase().includes(query))
		);
	});
});

// 状态样式
const getStatusClass = (status) => {
	const classes = {
		Completed: "text-green-600 bg-green-50 px-2 py-1 rounded-full text-sm",
		Processing: "text-yellow-600 bg-yellow-50 px-2 py-1 rounded-full text-sm",
		Pending: "text-blue-600 bg-blue-50 px-2 py-1 rounded-full text-sm",
		Cancelled: "text-red-600 bg-red-50 px-2 py-1 rounded-full text-sm",
		CANCELLED: "text-red-600 bg-red-50 px-2 py-1 rounded-full text-sm",
		REPLIED: "text-green-600 bg-green-50 px-2 py-1 rounded-full text-sm",
		Finished: "text-green-600 bg-green-50 px-2 py-1 rounded-full text-sm",
		Progressing: "text-yellow-600 bg-yellow-50 px-2 py-1 rounded-full text-sm",
		Retrieving: "text-blue-600 bg-blue-50 px-2 py-1 rounded-full text-sm",
		Retrieved: "text-green-600 bg-green-50 px-2 py-1 rounded-full text-sm",
		Failed: "text-red-600 bg-red-50 px-2 py-1 rounded-full text-sm",
	};
	return classes[status] || "text-gray-600 bg-gray-50 px-2 py-1 rounded-full text-sm";
};

// 格式化日期时间
const formatDateTime = (orderInfo) => {
	let dateTime = Reflect.has(orderInfo, "createTime") ? Reflect.get(orderInfo, "createTime") : Reflect.get(orderInfo, "createdAt");
	if (!dateTime) {
		dateTime = Reflect.get(orderInfo, "createdTime");
	}
	if (!dateTime) return "N/A";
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

const userStore = inject("userStore");

// 获取订单数据
const fetchOrders = async () => {
	loading.value = true;
	error.value = null;
	orders.value = [];
	searchPerformed.value = false;

	try {
		let response;

		const user = userStore.getUser();
		if (!user || !user.userId) {
			toast.add({
				severity: "error",
				summary: "Error",
				detail: "Please login to continue",
				life: 3000,
			});
			return;
		}

		// 根据当前选中的tab调用不同的API
		if (activeTab.value === "recycle") {
			response = await getRecycleByUserIdOrder(user.userId);
		} else if (activeTab.value === "unknown") {
			response = await getUnknownByUserId(user.userId);
		} else if (activeTab.value === "data") {
			response = await getDataOrderByUserId(user.userId);
		}

		if (response && Array.isArray(response)) {
			orders.value = response.map((order) => ({
				...order,
				// 映射状态
				status: mapStatusValue(order.status),
			}));
			console.log(`${activeTab.value.toUpperCase()} orders loaded:`, orders.value);
		} else {
			orders.value = [];
			console.warn(`No ${activeTab.value} orders returned or invalid response format`);
		}
	} catch (err) {
		console.error(`Failed to fetch ${activeTab.value} orders:`, err);
		error.value = err.message || `Failed to load ${activeTab.value} orders. Please try again.`;
		toast.add({
			severity: "error",
			summary: "Error",
			detail: `Failed to load ${activeTab.value} orders`,
			life: 3000,
		});
	} finally {
		loading.value = false;
	}
};

// 映射状态值为显示文本
const mapStatusValue = (status) => {
	const statusMap = {
		0: "Pending",
		1: "Processing",
		2: "Completed",
		3: "Cancelled",
		0: "Pending",
		1: "Processing",
		2: "Completed",
		3: "Cancelled",
	};

	// 如果status已经是字符串且不是数字字符串，则直接返回
	if (typeof status === "string" && isNaN(status)) {
		return status;
	}

	return statusMap[status] || status;
};

// 搜索订单
const handleSearch = async () => {
	if (!searchQuery.value.trim()) {
		toast.add({
			severity: "info",
			summary: "Info",
			detail: "Please enter an order number to search",
			life: 3000,
		});
		return;
	}

	loading.value = true;
	error.value = null;
	orders.value = [];
	searchPerformed.value = true;

	try {
		let response;
		const orderNumber = searchQuery.value.trim();

		// 根据当前选中的tab调用不同的搜索API
		if (activeTab.value === "recycle") {
			response = await searchRecycleOrder(orderNumber);
		} else if (activeTab.value === "unknown") {
			response = await searchUnknownOrder(orderNumber);
		} else if (activeTab.value === "data") {
			response = await searchDataOrder(orderNumber);
		}

		if (response) {
			// 如果返回的是对象而非数组，将其转换为数组
			if (!Array.isArray(response)) {
				orders.value = [
					{
						...response,
						status: mapStatusValue(response.status),
					},
				];
			} else {
				orders.value = response.map((order) => ({
					...order,
					status: mapStatusValue(order.status),
				}));
			}

			console.log(`Search results for order number ${orderNumber}:`, orders.value);

			if (orders.value.length === 0) {
				toast.add({
					severity: "info",
					summary: "Info",
					detail: `No ${activeTab.value} orders found with order number: ${orderNumber}`,
					life: 3000,
				});
			}
		} else {
			orders.value = [];
			console.warn(`No orders found with order number: ${orderNumber}`);
			toast.add({
				severity: "info",
				summary: "Info",
				detail: `No ${activeTab.value} orders found with order number: ${orderNumber}`,
				life: 3000,
			});
		}
	} catch (err) {
		console.error(`Failed to search for order:`, err);
		error.value = err.message || `Failed to search for the order. Please try again.`;
		toast.add({
			severity: "error",
			summary: "Error",
			detail: `Failed to search for the order`,
			life: 3000,
		});
	} finally {
		loading.value = false;
	}
};

// 清除搜索
const clearSearch = () => {
	searchQuery.value = "";
	searchPerformed.value = false;
	fetchOrders();
};

const viewOrderDetail = (order) => {
	selectedOrder.value = order;
	showDetailModal.value = true;
	isExtended.value = false;
};

const startRecycling = () => {
	if (activeTab.value === "data") {
		router.push("/data-service");
	} else {
		router.push("/recycle-now");
	}
};

const handleExtend = () => {
	toast.add({
		severity: "success",
		summary: "Success",
		detail: `Storage duration extended successfully.`,
		life: 3000,
	});

	// 点击后隐藏整个扩展选项
	isExtended.value = true;
};

// 组件挂载时获取订单数据
onMounted(() => {
	fetchOrders();
});
</script>
