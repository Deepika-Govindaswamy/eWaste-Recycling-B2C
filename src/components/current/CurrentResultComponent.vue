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
                        <router-link to="/recycle/current" class="text-[#0B7373] hover:text-teal-700">Current</router-link>
                        <span class="mx-2 text-gray-500">></span>
                        <span class="text-gray-700">Result</span>
                    </div>
                </div>

                <div class="text-2xl font-bold text-left text-[#0B7373]">Your device information has been saved in the QR code below.</div>
                <div class="text-2xl font-bold text-left text-[#0B7373] mb-8">Please follow the instructions below to complete your recycling process.</div>

                <hr class="my-6" />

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
                            <div class="border border-gray-300 p-2 w-64 mb-auto">
                                <div class="p-2">
                                    <img src="/images/scan-code.png" alt="QR Code" class="w-full cursor-pointer" @click="showOrderDetail = true" />
                                </div>
                            </div>

                            <div class="mt-auto pt-4">
                                <button class="bg-[#81D8D0] hover:bg-[#6ecbc3] text-white px-6 py-3 rounded-md flex items-center">
                                    <svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5 mr-2" viewBox="0 0 20 20" fill="currentColor">
                                        <path
                                            fill-rule="evenodd"
                                            d="M3 17a1 1 0 011-1h12a1 1 0 110 2H4a1 1 0 01-1-1zm3.293-7.707a1 1 0 011.414 0L9 10.586V3a1 1 0 112 0v7.586l1.293-1.293a1 1 0 111.414 1.414l-3 3a1 1 0 01-1.414 0l-3-3a1 1 0 010-1.414z"
                                            clip-rule="evenodd"
                                        />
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
                                        class="flex-1 p-3 border border-gray-200 rounded-md focus:outline-none focus:ring-1 focus:ring-[#81D8D0] shadow-sm"
                                    />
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

    <!-- 订单详情弹框 -->
    <OrderDetailModal v-model="showOrderDetail" :order-detail="orderDetail" @activate-voucher="handleActivateVoucher" @pay-commission="handlePayCommission" @download="handleDownload" />
</template>

<script setup>
import { ref } from "vue";
import { useRouter } from "vue-router";
import OrderDetailModal from "./OrderDetailModal.vue";
import { GoogleMap, Marker } from "vue3-google-map";

const router = useRouter();
const showOrderDetail = ref(true);

// 订单详情数据
const orderDetail = ref({
    orderNumber: "CO0191202xxxxxx",
    category: "Current",
    deviceName: "iPhone 6 plus",
    deviceAppearance: "Black",
    deviceFeatures: "16G",
    deviceUsage: "5 years usage, screen damage, speaker damage",
    repairHistory: "Repaired screen twice",
    devicePicture: "/images/device-sample.jpg",
    voucherCode: "10% off - STUDENT",
    commission: "8% of The Recycle Price",
});

const goHome = () => {
    router.push("/");
};

// 处理激活优惠券
const handleActivateVoucher = () => {
    console.log("Voucher activated");
};

// 处理支付佣金
const handlePayCommission = (receiptData) => {
    console.log("Commission payment completed", receiptData);
};

// 处理下载详情
const handleDownload = () => {
    console.log("Downloading order details");
};
</script>
