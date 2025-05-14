<template>
    <BaseModal :modelValue="modelValue" @update:modelValue="$emit('update:modelValue', $event)" width="md" customClass="w-full max-w-md">
        <div class="p-6">
            <div class="flex items-center justify-between mb-6">
                <div class="flex items-center">
                    <img src="/images/logo.png" alt="Logo" class="h-12 mr-4" />
                    <h2 class="text-2xl font-bold">Commission Receipt</h2>
                </div>
            </div>

            <div class="text-center mb-8">
                <h3 class="text-2xl font-bold mb-4">Payment Succeed!</h3>
            </div>

            <div class="border border-gray-200 rounded-lg overflow-hidden">
                <table class="min-w-full divide-y divide-gray-200">
                    <tbody>
                        <tr class="border-b border-gray-200">
                            <td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Order Number</td>
                            <td class="px-6 py-4"></td>
                        </tr>
                        <tr class="border-b border-gray-200">
                            <td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Time</td>
                            <td class="px-6 py-4"></td>
                        </tr>
                        <tr class="border-b border-gray-200">
                            <td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Price</td>
                            <td class="px-6 py-4"></td>
                        </tr>
                        <tr class="border-b border-gray-200">
                            <td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">VAT.</td>
                            <td class="px-6 py-4"></td>
                        </tr>
                        <tr>
                            <td class="px-6 py-4 whitespace-nowrap w-1/3 bg-gray-50 font-semibold">Company</td>
                            <td class="px-6 py-4"></td>
                        </tr>
                    </tbody>
                </table>
            </div>

            <div class="mt-6 flex justify-center space-x-4">
                <button class="bg-gray-200 text-gray-700 px-6 py-2 rounded-md hover:bg-gray-300 transition-colors w-24" @click="$emit('update:modelValue', false)">Cancel</button>
                <button class="bg-[#81D8D0] text-white px-6 py-2 rounded-md hover:bg-[#6ecbc3] transition-colors w-24" @click="saveReceipt">Save</button>
            </div>
        </div>
    </BaseModal>
</template>

<script setup>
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
    price: {
        type: Number,
        default: 25.0,
    },
    company: {
        type: String,
        default: "Recycle Tech Ltd",
    },
});

const emit = defineEmits(["update:modelValue", "save"]);

// 保存收据
const saveReceipt = () => {
    emit("save", {
        orderNumber: props.orderNumber,
        time: formattedTime.value,
        price: props.price,
        vat: vat.value,
        company: props.company,
        total: props.price + vat.value,
    });
    emit("update:modelValue", false);
};
</script>
