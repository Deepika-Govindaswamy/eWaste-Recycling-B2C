<template>
    <div class="space-y-6">
        <!-- Recycling Order -->
        <div class="bg-white rounded-lg shadow p-6">
            <div class="flex justify-between items-start mb-4">
                <div>
                    <h2 class="text-xl font-semibold mb-2">1.Recycling Order</h2>
                    <p class="text-gray-600">Order Number: ROP123456789</p>
                    <p class="text-gray-600">Order Time: 06/03/2025</p>
                </div>
                <div class="flex items-center space-x-2">
                    <div class="w-4 h-4 rounded-full bg-green-500"></div>
                    <span class="text-green-500">Finished</span>
                </div>
            </div>
            <div class="flex justify-between items-center">
                <div class="w-32 h-24 bg-gray-200 rounded"></div>
                <div class="space-x-4">
                    <a href="#" class="text-blue-500 hover:underline">View Details</a>
                    <a href="#" class="text-blue-500 hover:underline">View My Qr Code</a>
                </div>
            </div>
        </div>

        <!-- Estimating Order -->
        <div class="bg-white rounded-lg shadow p-6">
            <div class="flex justify-between items-start mb-4">
                <div>
                    <h2 class="text-xl font-semibold mb-2">2.Estimating Order</h2>
                    <p class="text-gray-600">Order Number: EOP123456789</p>
                    <p class="text-gray-600">Order Time: 06/03/2025</p>
                </div>
                <div class="flex items-center space-x-2">
                    <div class="w-4 h-4 rounded-full bg-yellow-500"></div>
                    <span class="text-yellow-500">In Progress</span>
                </div>
            </div>
            <div class="flex justify-between items-center">
                <div class="w-32 h-24 bg-gray-200 rounded"></div>
                <div>
                    <a href="#" class="text-blue-500 hover:underline">View Details</a>
                </div>
            </div>
        </div>

        <!-- Data Management Order -->
        <div class="bg-white rounded-lg shadow p-6">
            <div class="flex justify-between items-start mb-4">
                <div>
                    <h2 class="text-xl font-semibold mb-2">3.Data Management Order</h2>
                    <p class="text-gray-600">Order Number: DMOP123456789</p>
                    <p class="text-gray-600">Order Time: 06/03/2025</p>
                    <p class="text-gray-600">Data Type: Images</p>
                    <p class="text-gray-600">Data Quantity: 2TB</p>
                    <p class="text-gray-600">Data Expired: 06/06/2025</p>
                </div>
                <div class="flex items-center space-x-2">
                    <div class="w-4 h-4 rounded-full bg-red-500"></div>
                    <span class="text-red-500">Error</span>
                </div>
            </div>
            <div class="flex justify-between items-center">
                <div class="w-32 h-24 bg-gray-200 rounded"></div>
                <div>
                    <a href="#" class="text-blue-500 hover:underline">View Details</a>
                </div>
            </div>
        </div>
    </div>
</template>

<script setup lang="ts">
</script> 