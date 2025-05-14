<template>
	<div class="p-6">
		<div class="flex items-center justify-between mb-6">
			<div class="flex items-center">
				<img src="/images/logo.png" alt="Logo" class="h-12 mr-4" />
				<h2 class="text-2xl font-bold">Order Detail</h2>
			</div>
		</div>

		<div v-if="loading" class="flex justify-center items-center p-10">
			<div class="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-[#81D8D0]"></div>
		</div>

		<div v-else-if="error" class="text-center p-10">
			<p class="text-red-500">{{ error }}</p>
			<button @click="fetchOrderDetail" class="mt-4 bg-[#81D8D0] text-white px-4 py-2 rounded-md hover:bg-[#6ecbc3] transition-colors">重试</button>
		</div>

		<div v-else class="border border-gray-200 rounded-lg overflow-hidden">
			<table class="min-w-full divide-y divide-gray-200">
				<tbody>
					<tr class="border-b border-gray-200">
						<td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Order Number</td>
						<td class="px-6 py-4">{{ orderDetail.orderNumber }}</td>
					</tr>
					<tr class="border-b border-gray-200">
						<td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Category</td>
						<td class="px-6 py-4">{{ orderDetail.classification }}</td>
					</tr>
					<tr class="border-b border-gray-200">
						<td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">User Info</td>
						<td class="px-6 py-4">{{ orderDetail.firstName }} {{ orderDetail.lastName }} ({{ orderDetail.username }})</td>
					</tr>
					<tr class="border-b border-gray-200">
						<td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Contact Email</td>
						<td class="px-6 py-4">{{ orderDetail.email }}</td>
					</tr>
					<tr class="border-b border-gray-200">
						<td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Device Type</td>
						<td class="px-6 py-4">{{ orderDetail.type }}</td>
					</tr>
					<tr class="border-b border-gray-200">
						<td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Brand</td>
						<td class="px-6 py-4">{{ orderDetail.brand }}</td>
					</tr>
					<tr class="border-b border-gray-200">
						<td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Device Name</td>
						<td class="px-6 py-4">{{ orderDetail.deviceName }}</td>
					</tr>
					<tr class="border-b border-gray-200">
						<td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Color</td>
						<td class="px-6 py-4">{{ orderDetail.color }}</td>
					</tr>
					<tr class="border-b border-gray-200">
						<td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Storage</td>
						<td class="px-6 py-4">{{ orderDetail.storage }}{{ orderDetail.storage ? "GB" : "" }}</td>
					</tr>
					<tr class="border-b border-gray-200">
						<td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Grade</td>
						<td class="px-6 py-4">{{ orderDetail.grade }}</td>
					</tr>
					<tr class="border-b border-gray-200">
						<td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Price</td>
						<td class="px-6 py-4">£{{ orderDetail.price || "N/A" }}</td>
					</tr>
					<tr class="border-b border-gray-200">
						<td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Voucher Code</td>
						<td class="px-6 py-4 flex items-center justify-between">
							<span>{{ isVoucherActivated ? "activated" : "10% discount voucher" }}</span>
							<button v-if="!isVoucherActivated" class="bg-[#81D8D0] text-white px-4 py-1 rounded-md hover:bg-[#6ecbc3] transition-colors w-24" @click="activateVoucher">
								Activate
							</button>
						</td>
					</tr>
					<tr>
						<td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Commission</td>
						<td class="px-6 py-4 flex items-center justify-between">
							<span>8% of The Recycle Price</span>
							<!-- <button class="bg-[#81D8D0] text-white px-4 py-1 rounded-md hover:bg-[#6ecbc3] transition-colors w-24" @click="payCommission">Pay</button> -->
						</td>
					</tr>
				</tbody>
			</table>
		</div>
	</div>

	<!-- 佣金支付弹框 -->
	<!-- <CommissionPaymentModal v-model="showPaymentModal" :order-number="orderDetail.orderNumber" :commission="orderDetail.commission" @payment-success="handlePaymentSuccess" /> -->

	<!-- 支付成功收据弹框 -->
	<!-- <CommissionReceiptModal v-model="showReceiptModal" :order-number="orderDetail.orderNumber" :price="25.0" @save="handleReceiptSave" /> -->
</template>

<script setup>
import { ref, onMounted } from "vue";
import { useRoute } from "vue-router";
import { useToast } from "primevue/usetoast";
import BaseModal from "../BaseModal.vue";
import CommissionPaymentModal from "./CommissionPaymentModal.vue";
import CommissionReceiptModal from "./CommissionReceiptModal.vue";
import { getQrInfo } from "@/api";

const route = useRoute();
const toast = useToast();
const loading = ref(false);
const error = ref(null);
const isVoucherActivated = ref(false);

// 获取路由参数
const userId = ref(route.query.userId);
const deviceId = ref(route.query.deviceId);

const props = defineProps({
	modelValue: {
		type: Boolean,
		required: true,
	},
	orderDetail: {
		type: Object,
		default: () => ({
			orderNumber: "CO0191202xxxxxx",
			classification: "recycle",
			firstName: "",
			lastName: "",
			username: "",
			email: "",
			type: "",
			brand: "",
			deviceName: "",
			color: "",
			storage: "",
			grade: "",
			price: null,
			voucherCode: "10% discount voucher",
			commission: "8% of The Recycle Price",
		}),
	},
});

const orderDetail = ref(props.orderDetail);
const emit = defineEmits(["update:modelValue", "activate-voucher", "pay-commission", "download"]);
const showPaymentModal = ref(false);
const showReceiptModal = ref(false);

// 获取订单详情
const fetchOrderDetail = async () => {
	if (!userId.value || !deviceId.value) {
		error.value = "参数错误：缺少userId或deviceId";
		return;
	}

	loading.value = true;
	error.value = null;

	try {
		// 调用API获取设备和用户信息
		const response = await getQrInfo(userId.value, deviceId.value);

		// 直接使用API返回的数据
		orderDetail.value = {
			...response,
			orderNumber: `ORD-${deviceId.value}`,
			deviceName: response.deviceName || "Watch-Ultra-2",
		};

		console.log("设备信息获取成功:", orderDetail.value);
	} catch (err) {
		console.error("获取订单详情失败:", err);
		error.value = "Failed to get order details, please try again later";
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Failed to get order details",
			life: 3000,
		});
	} finally {
		loading.value = false;
	}
};

const activateVoucher = () => {
	isVoucherActivated.value = true;

	toast.add({
		severity: "success",
		summary: "Success",
		detail: "Voucher activated",
		life: 3000,
	});

	emit("activate-voucher");
};

const payCommission = () => {
	showPaymentModal.value = true;
};

const handlePaymentSuccess = () => {
	showPaymentModal.value = false;
	showReceiptModal.value = true;
};

const handleReceiptSave = (receiptData) => {
	console.log("Receipt saved:", receiptData);
	emit("pay-commission", receiptData);
	showReceiptModal.value = false;
};

const downloadDetails = () => {
	emit("download");
};

// 组件挂载时获取订单详情
onMounted(() => {
	fetchOrderDetail();
});
</script>
