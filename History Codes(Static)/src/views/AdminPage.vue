<template>
    <div class="min-h-screen bg-gray-100">
        <!-- Top Navigation -->
        <header class="bg-white shadow-sm">
            <div class="mx-auto px-4 sm:px-6 lg:px-8">
                <div class="flex justify-between h-16">
                    <!-- Left side - Logo -->
                    <div class="flex items-center">
                        <div class="text-xl font-bold text-blue-500">eWaste Admin</div>
                    </div>

                    <!-- Right side - Navigation -->
                    <div class="flex items-center">
                        <AdminNav class="hidden md:flex" />
                    </div>
                </div>
            </div>
        </header>

        <div class="flex">
            <!-- Sidebar -->
            <div class="fixed left-0 top-16 w-64 h-[calc(100vh-4rem)] bg-white shadow-lg">
                <div class="p-4">
                    <AdminNav :isVertical="true" />
                </div>
            </div>

            <!-- Main Content -->
            <div class="ml-64 flex-1 p-8">
                <div class="flex items-center justify-between mb-8">
                    <h1 class="text-2xl font-semibold">
                        <span class="text-gray-500 cursor-pointer" @click="$router.go(-1)">&lt;</span>
                        {{ currentRouteName }}
                    </h1>
                </div>

                <router-view></router-view>
            </div>
        </div>
    </div>
</template>

<script setup lang="ts">
import { computed } from "vue";
import { useRoute } from "vue-router";
import AdminNav from "../components/AdminNav.vue";

const route = useRoute();
const currentRouteName = computed(() => {
    const name = route.name as string;
    return name?.split("-")[1]?.charAt(0).toUpperCase() + name?.split("-")[1]?.slice(1) || "Home";
});
</script>
