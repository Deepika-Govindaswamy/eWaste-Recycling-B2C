<template>
    <div class="min-h-screen bg-gray-100">
        <!-- Header -->
        <div class="bg-white p-4">
            <div class="flex items-center space-x-4">
                <div class="w-16 h-16 bg-gray-200 rounded-full">
                    <!-- User Avatar -->
                </div>
                <div>
                    <div class="font-semibold">Username</div>
                    <button class="text-blue-500" @click="handleLogout">Log Out</button>
                </div>
            </div>
        </div>

        <!-- Menu List -->
        <div class="mt-4 bg-white">
            <router-link to="/mobile/account/info" class="flex items-center justify-between p-4 border-b">
                <span>My Information</span>
                <span class="text-gray-400">&gt;</span>
            </router-link>
            <router-link to="/mobile/account/device" class="flex items-center justify-between p-4 border-b">
                <span>Device</span>
                <span class="text-gray-400">&gt;</span>
            </router-link>
            <router-link to="/mobile/account/data" class="flex items-center justify-between p-4 border-b">
                <span>Data</span>
                <span class="text-gray-400">&gt;</span>
            </router-link>
            <router-link to="/mobile/account/privacy" class="flex items-center justify-between p-4">
                <span>Privacy</span>
                <span class="text-gray-400">&gt;</span>
            </router-link>
        </div>
    </div>
</template>

<script setup lang="ts">
const handleLogout = () => {
    localStorage.removeItem("isLoggedIn");
    window.location.href = "/mobile";
};
</script>
