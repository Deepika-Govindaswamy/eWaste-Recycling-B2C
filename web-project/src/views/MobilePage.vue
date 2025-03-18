<template>
    <div class="min-h-screen bg-gray-100 pb-20">
        <!-- Navigation Bar -->
        <nav class="bg-white shadow-sm">
            <div class="px-4 py-3">
                <div class="flex justify-between items-center">
                    <div class="text-blue-500 text-lg font-bold">eWaste</div>
                    <button @click="showLoginModal = true" class="px-3 py-1 rounded-md text-gray-700 hover:bg-gray-100">
                        Login
                    </button>
                </div>
            </div>
        </nav>

        <!-- Main Content Area -->
        <main class="px-4 py-6">
            <!-- Service Cards -->
            <div class="space-y-4 mb-6">
                <div 
                    class="bg-white rounded-lg shadow-sm p-4 flex justify-between items-center hover:shadow-md transition-shadow cursor-pointer"
                    @click="showRecycleForm = true"
                >
                    <h2 class="text-lg font-semibold text-gray-800">Recycle My Ewaste</h2>
                    <span class="text-xl">&gt;</span>
                </div>
                
                <div class="bg-white rounded-lg shadow-sm p-4 flex justify-between items-center hover:shadow-md transition-shadow">
                    <h2 class="text-lg font-semibold text-gray-800">Manage My Information</h2>
                    <span class="text-xl">&gt;</span>
                </div>
            </div>

            <!-- Additional Links -->
            <div class="grid grid-cols-2 gap-4 mb-6">
                <div class="bg-white rounded-lg shadow-sm p-4 text-center">
                    <h3 class="text-gray-800 font-medium">News</h3>
                </div>
                <div class="bg-white rounded-lg shadow-sm p-4 text-center">
                    <h3 class="text-gray-800 font-medium">About Us</h3>
                </div>
            </div>
        </main>

        <!-- Footer -->
        <footer class="bg-white border-t fixed bottom-0 w-full">
            <div class="grid grid-cols-3 divide-x">
                <router-link to="/mobile" class="p-4 text-center text-blue-500">
                    <div class="text-xl mb-1">🏠</div>
                    <div class="text-sm">Index</div>
                </router-link>
                <router-link to="/mobile/orders" class="p-4 text-center text-gray-600 hover:text-blue-500">
                    <div class="text-xl mb-1">📋</div>
                    <div class="text-sm">Order</div>
                </router-link>
                <router-link to="/mobile/account" class="p-4 text-center text-gray-600 hover:text-blue-500">
                    <div class="text-xl mb-1">👤</div>
                    <div class="text-sm">Account</div>
                </router-link>
            </div>
        </footer>
    </div>

    <!-- Modals -->
    <LoginModal 
        :is-open="showLoginModal" 
        @close="showLoginModal = false"
        @switch-to-sign-up="switchToSignUp"
    />
    <SignUpModal 
        :is-open="showSignUpModal"
        @close="showSignUpModal = false"
        @switch-to-login="switchToLogin"
    />
    <RecycleForm :is-open="showRecycleForm" @close="showRecycleForm = false" />
</template>

<script setup lang="ts">
import { ref } from "vue";
import LoginModal from "../components/LoginModal.vue";
import SignUpModal from "../components/SignUpModal.vue";
import RecycleForm from "../components/RecycleForm.vue";

const showLoginModal = ref(false);
const showSignUpModal = ref(false);
const showRecycleForm = ref(false);

const switchToSignUp = () => {
    showLoginModal.value = false;
    showSignUpModal.value = true;
};

const switchToLogin = () => {
    showSignUpModal.value = false;
    showLoginModal.value = true;
};
</script> 