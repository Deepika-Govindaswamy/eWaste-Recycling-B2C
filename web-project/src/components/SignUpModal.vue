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

            <h2 class="text-center text-xl mb-6">SignUp eWaste</h2>

            <!-- SignUp Form -->
            <form @submit.prevent="handleSignUp" class="space-y-4">
                <div class="relative">
                    <span class="absolute left-3 top-3 text-gray-400">👤</span>
                    <input type="text" placeholder="Username" class="w-full pl-10 pr-4 py-2 rounded-md border border-gray-300 focus:outline-none focus:border-blue-500" v-model="form.username" />
                </div>

                <div class="relative">
                    <span class="absolute left-3 top-3 text-gray-400">📧</span>
                    <input type="email" placeholder="Email" class="w-full pl-10 pr-4 py-2 rounded-md border border-gray-300 focus:outline-none focus:border-blue-500" v-model="form.email" />
                </div>

                <div class="relative">
                    <span class="absolute left-3 top-3 text-gray-400">🔑</span>
                    <input type="password" placeholder="Password" class="w-full pl-10 pr-4 py-2 rounded-md border border-gray-300 focus:outline-none focus:border-blue-500" v-model="form.password" />
                </div>

                <div class="relative">
                    <span class="absolute left-3 top-3 text-gray-400">🔑</span>
                    <input
                        type="password"
                        placeholder="Confirm Password"
                        class="w-full pl-10 pr-4 py-2 rounded-md border border-gray-300 focus:outline-none focus:border-blue-500"
                        v-model="form.confirmPassword"
                    />
                </div>

                <button type="submit" class="w-full bg-blue-500 text-white py-2 rounded-md hover:bg-blue-600">Sign Up</button>

                <div class="text-center">
                    <a href="#" @click.prevent="switchToLogin" class="text-blue-500 hover:text-blue-600"> Already have an account? Login </a>
                </div>
            </form>
        </div>
    </div>
</template>

<script setup lang="ts">
import { reactive } from "vue";
import logo from "/logo.jpg";


const props = defineProps<{
    isOpen: boolean;
}>();

const emit = defineEmits(["close", "switchToLogin"]);

const form = reactive({
    username: "",
    email: "",
    password: "",
    confirmPassword: "",
});

const closeModal = () => {
    emit("close");
};

const switchToLogin = () => {
    emit("switchToLogin");
};

const handleSignUp = () => {
    // Handle signup logic here
    console.log("Sign up attempt:", form);
};
</script>
