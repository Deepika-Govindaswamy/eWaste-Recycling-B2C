<template>
    <BaseModal :modelValue="modelValue" @update:modelValue="$emit('update:modelValue', $event)" customClass="w-full lg:w-[40%]">
        <div class="p-6">
            <div class="flex items-center justify-between mb-6">
                <div class="flex items-center">
                    <img src="/images/logo.png" alt="Logo" class="h-12 mr-4" />
                    <h2 class="text-2xl font-bold">Commission Payment</h2>
                </div>
            </div>

            <div class="border border-gray-200 rounded-lg overflow-hidden">
                <table class="min-w-full divide-y divide-gray-200">
                    <tbody>
                        <tr class="border-b border-gray-200">
                            <td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Order Number</td>
                            <td class="px-6 py-4">{{ orderNumber }}</td>
                        </tr>
                        <tr class="border-b border-gray-200">
                            <td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Card Information</td>
                            <td class="px-6 py-4"></td>
                        </tr>
                        <tr class="border-b border-gray-200">
                            <td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Card Expire Date</td>
                            <td class="px-6 py-4"></td>
                        </tr>
                        <tr class="border-b border-gray-200">
                            <td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">CVV</td>
                            <td class="px-6 py-4"></td>
                        </tr>
                        <tr class="border-b border-gray-200">
                            <td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Name On Card</td>
                            <td class="px-6 py-4"></td>
                        </tr>
                        <tr class="border-b border-gray-200">
                            <td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Country or Region</td>
                            <td class="px-6 py-4"></td>
                        </tr>
                        <tr>
                            <td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Commission</td>
                            <td class="px-6 py-4"></td>
                        </tr>
                    </tbody>
                </table>
            </div>

            <div class="mt-6 flex justify-center">
                <button class="bg-gray-200 text-gray-700 px-4 py-2 rounded-md hover:bg-gray-300 transition-colors mr-2 w-24" @click="$emit('update:modelValue', false)">Cancel</button>
                <button class="bg-[#81D8D0] text-white px-4 py-2 rounded-md hover:bg-[#6ecbc3] transition-colors w-24" @click="processPayment">Pay</button>
            </div>
        </div>
    </BaseModal>
</template>

<script setup>
import { ref, computed } from "vue";
import BaseModal from "../BaseModal.vue";

const props = defineProps({
    modelValue: {
        type: Boolean,
        required: true,
    },
    orderNumber: {
        type: String,
        default: "CO0191202xxxxxx",
    },
    commission: {
        type: String,
        default: "8% of The Recycle Price",
    },
});

const emit = defineEmits(["update:modelValue", "payment-success"]);

// 处理支付
const processPayment = () => {
    emit("payment-success");
};
</script>
