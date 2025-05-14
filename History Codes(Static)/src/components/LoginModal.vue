<template>
    <div v-if="isOpen" class="fixed inset-0 flex items-center justify-center z-50">
        <!-- Overlay -->
        <div class="absolute inset-0 bg-black bg-opacity-50" @click="closeModal"></div>

        <!-- Modal -->
        <div class="bg-white p-6 md:p-8 rounded-lg w-[90%] md:w-[400px] relative z-10">
            <!-- Close button -->
            <button @click="closeModal" class="absolute right-4 top-4 text-gray-500 hover:text-gray-700">X</button>

            <!-- Logo -->
            <div class="py-3 px-6 rounded-md text-center mb-6">
                <img :src="logo" class="w-10 h-auto mx-auto" />
            </div>

            <h2 class="text-center text-xl mb-6">Login eWaste</h2>

            <!-- Login Form -->
            <form @submit.prevent="handleLogin" class="space-y-4">
                <div class="relative">
                    <span class="absolute left-3 top-3 text-gray-400">👤</span>
                    <input type="text" placeholder="Username/Email" class="w-full pl-10 pr-4 py-2 rounded-md border border-gray-300 focus:outline-none focus:border-blue-500" v-model="form.username" />
                </div>

                <div class="relative">
                    <span class="absolute left-3 top-3 text-gray-400">🔑</span>
                    <input type="password" placeholder="Password" class="w-full pl-10 pr-4 py-2 rounded-md border border-gray-300 focus:outline-none focus:border-blue-500" v-model="form.password" />
                </div>

                <div class="text-right">
                    <a href="#" class="text-blue-500 hover:text-blue-600">Forget Your Password?</a>
                </div>

                <button type="submit" class="w-full bg-blue-500 text-white py-2 rounded-md hover:bg-blue-600">Login</button>

                <!-- Google Login -->
                <div class="mt-4 flex justify-between items-center">
                    <button class="flex items-center justify-center w-12 h-12 border border-gray-300 rounded-full hover:border-gray-400">
                        <img :src="google" alt="Google" class="w-6 h-6" />
                    </button>
                    <a href="#" @click.prevent="switchToSignUp" class="text-blue-500 hover:text-blue-600">Sign Up</a>
                </div>
            </form>
        </div>
    </div>
</template>

<script setup lang="ts">
import { ref, reactive } from "vue";
import logo from "/logo.jpg";
import google from "/google.png";

const props = defineProps<{
    isOpen: boolean;
}>();

const emit = defineEmits(["close", "switchToSignUp"]);

const form = reactive({
    username: "",
    password: "",
});

const closeModal = () => {
    emit("close");
};

const handleLogin = () => {
    // Here you would typically make an API call to verify credentials
    console.log("Login attempt:", form);

    // For demo purposes, we'll just set the login state
    localStorage.setItem("isLoggedIn", "true");

    // Close the modal
    emit("close");

    // Navigate to admin page with new route structure
    window.location.href = "/pc/admin";
};

const switchToSignUp = () => {
    emit("switchToSignUp");
};
</script>
