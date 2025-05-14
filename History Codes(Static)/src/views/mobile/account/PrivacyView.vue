<template>
    <div class="p-4">
        <div class="bg-white rounded-lg shadow">
            <!-- Privacy Settings -->
            <div class="p-4 border-b">
                <div class="flex items-center justify-between">
                    <div>
                        <h3 class="font-semibold">Data Sharing</h3>
                        <p class="text-sm text-gray-500">Allow app to share your data</p>
                    </div>
                    <label class="relative inline-flex items-center cursor-pointer">
                        <input type="checkbox" class="sr-only peer" checked>
                        <div class="w-11 h-6 bg-gray-200 peer-focus:outline-none rounded-full peer peer-checked:after:translate-x-full peer-checked:after:border-white after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:border-gray-300 after:border after:rounded-full after:h-5 after:w-5 after:transition-all peer-checked:bg-blue-500"></div>
                    </label>
                </div>
            </div>

            <div class="p-4 border-b">
                <div class="flex items-center justify-between">
                    <div>
                        <h3 class="font-semibold">Location Services</h3>
                        <p class="text-sm text-gray-500">Use your current location</p>
                    </div>
                    <label class="relative inline-flex items-center cursor-pointer">
                        <input type="checkbox" class="sr-only peer">
                        <div class="w-11 h-6 bg-gray-200 peer-focus:outline-none rounded-full peer peer-checked:after:translate-x-full peer-checked:after:border-white after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:border-gray-300 after:border after:rounded-full after:h-5 after:w-5 after:transition-all peer-checked:bg-blue-500"></div>
                    </label>
                </div>
            </div>

            <div class="p-4">
                <div class="flex items-center justify-between">
                    <div>
                        <h3 class="font-semibold">Notifications</h3>
                        <p class="text-sm text-gray-500">Receive app notifications</p>
                    </div>
                    <label class="relative inline-flex items-center cursor-pointer">
                        <input type="checkbox" class="sr-only peer" checked>
                        <div class="w-11 h-6 bg-gray-200 peer-focus:outline-none rounded-full peer peer-checked:after:translate-x-full peer-checked:after:border-white after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:border-gray-300 after:border after:rounded-full after:h-5 after:w-5 after:transition-all peer-checked:bg-blue-500"></div>
                    </label>
                </div>
            </div>
        </div>
    </div>
</template>

<script setup lang="ts">
</script> 