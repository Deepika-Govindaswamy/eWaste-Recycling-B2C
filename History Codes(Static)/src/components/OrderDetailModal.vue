<template>
    <div v-if="isOpen" class="fixed inset-0 flex items-center justify-center z-50">
        <!-- Overlay -->
        <div class="absolute inset-0 bg-black bg-opacity-50" @click="closeModal"></div>

        <!-- Modal -->
        <div class="bg-white p-6 md:p-8 rounded-lg w-[90%] md:w-[500px] max-h-[90vh] overflow-y-auto relative z-10">
            <!-- Close button -->
            <button @click="closeModal" class="absolute right-4 top-4 text-gray-500 hover:text-gray-700">X</button>

            <h2 class="text-xl font-semibold mb-4">Order Detail</h2>

            <!-- Order Image -->
            <div class="bg-gray-100 aspect-video rounded-lg mb-6 flex items-center justify-center">
                <span class="text-gray-400">Pic</span>
            </div>

            <!-- Order Info -->
            <div class="space-y-4">
                <div class="flex justify-between items-start">
                    <div>
                        <p class="text-sm text-gray-500">Order Number: {{ order.id }}</p>
                        <p class="text-sm text-gray-500">Order Date: {{ order.date }}</p>
                    </div>
                    <div :class="getStatusColor(order.status)">{{ order.status }}</div>
                </div>

                <div class="space-y-2">
                    <p class="font-medium">Details:</p>
                    <p class="text-sm text-gray-600">{{ order.details }}</p>
                    <p class="text-sm text-gray-600">Detail1</p>
                    <p class="text-sm text-gray-600">Detail2</p>
                </div>

                <!-- QR Code Button -->
                <button class="w-full bg-blue-500 text-white py-2 rounded-md hover:bg-blue-600">
                    QR Code
                </button>

                <!-- Show More -->
                <div class="text-center">
                    <button class="text-blue-500 hover:text-blue-600 text-sm">
                        Show more ⌄
                    </button>
                </div>
            </div>
        </div>
    </div>
</template>

<script setup lang="ts">
interface Order {
    id: string;
    type: string;
    status: string;
    date: string;
    details: string;
}

const props = defineProps<{
    isOpen: boolean;
    order: Order;
}>();

const emit = defineEmits(["close"]);

const closeModal = () => {
    emit("close");
};

const getStatusColor = (status: string) => {
    switch (status) {
        case "Completed":
            return "text-green-500";
        case "In Progress":
            return "text-yellow-500";
        case "Error":
            return "text-red-500";
        default:
            return "text-gray-500";
    }
};
</script> 