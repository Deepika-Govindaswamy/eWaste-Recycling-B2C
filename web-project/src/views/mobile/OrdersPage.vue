<template>
    <div class="min-h-screen bg-gray-100 pb-20">
        <!-- Search Bar -->
        <div class="bg-white p-4 sticky top-0 shadow-sm">
            <div class="relative">
                <input type="text" v-model="searchQuery" placeholder="Search orders..." class="w-full pl-10 pr-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:border-blue-500" />
                <span class="absolute left-3 top-1/2 -translate-y-1/2 text-gray-400">🔍</span>
            </div>
        </div>

        <!-- Orders List -->
        <div class="p-4">
            <div class="space-y-4">
                <div v-for="order in filteredOrders" :key="order.id" class="bg-white rounded-lg shadow p-4">
                    <div class="flex justify-between items-start mb-2">
                        <div>
                            <h3 class="font-semibold">{{ order.type }}</h3>
                            <p class="text-sm text-gray-500">Order ID: {{ order.id }}</p>
                        </div>
                        <div :class="getStatusColor(order.status)">{{ order.status }}</div>
                    </div>
                    <div class="text-sm text-gray-600 mb-4">
                        <p>Date: {{ order.date }}</p>
                        <p>{{ order.details }}</p>
                    </div>
                    <button class="text-blue-500 text-sm" @click="showOrderDetail(order)">View Details</button>
                </div>
            </div>
        </div>

        <!-- Footer -->
        <footer class="bg-white border-t fixed bottom-0 w-full">
            <div class="grid grid-cols-3 divide-x">
                <router-link to="/mobile" class="p-4 text-center text-gray-600 hover:text-blue-500">
                    <div class="text-xl mb-1">🏠</div>
                    <div class="text-sm">Index</div>
                </router-link>
                <router-link to="/mobile/orders" class="p-4 text-center text-blue-500">
                    <div class="text-xl mb-1">📋</div>
                    <div class="text-sm">Order</div>
                </router-link>
                <router-link to="/mobile/account" class="p-4 text-center text-gray-600 hover:text-blue-500">
                    <div class="text-xl mb-1">👤</div>
                    <div class="text-sm">Account</div>
                </router-link>
            </div>
        </footer>

        <!-- Order Detail Modal -->
        <OrderDetailModal :is-open="showDetailModal" :order="selectedOrder" @close="showDetailModal = false" />
    </div>
</template>

<script setup lang="ts">
import { ref, computed } from "vue";
import OrderDetailModal from "../../components/OrderDetailModal.vue";

const searchQuery = ref("");
const filterStatus = ref("All");
const showDetailModal = ref(false);
const selectedOrder = ref(null);

// Mock orders data
const orders = [
    {
        id: "RO123456",
        type: "Recycling Order",
        status: "Completed",
        date: "March 15, 2024",
        details: "Device: iPhone 13 Pro",
    },
    {
        id: "DM123456",
        type: "Data Management",
        status: "In Progress",
        date: "March 10, 2024",
        details: "Size: 2.5GB",
    },
    {
        id: "RO123457",
        type: "Recycling Order",
        status: "Error",
        date: "March 5, 2024",
        details: "Device: MacBook Pro",
    },
];

const filteredOrders = computed(() => {
    return orders.filter((order) => {
        const matchesSearch =
            order.id.toLowerCase().includes(searchQuery.value.toLowerCase()) ||
            order.type.toLowerCase().includes(searchQuery.value.toLowerCase()) ||
            order.details.toLowerCase().includes(searchQuery.value.toLowerCase());

        const matchesFilter = filterStatus.value === "All" || order.status === filterStatus.value;

        return matchesSearch && matchesFilter;
    });
});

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

const showOrderDetail = (order) => {
    selectedOrder.value = order;
    showDetailModal.value = true;
};
</script>
