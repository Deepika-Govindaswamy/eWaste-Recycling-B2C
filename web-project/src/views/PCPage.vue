<template>
  <div class="min-w-[1024px]">
    <div class="min-h-screen bg-gray-100">
      <!-- Navigation Bar -->
      <nav class="bg-white shadow-sm">
        <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div class="flex justify-between h-16">
            <div class="flex items-center">
              <div class="text-blue-500 text-xl font-bold">eWaste LOGO</div>
            </div>
            <div class="flex items-center space-x-8">
              <a href="#" class="text-gray-700 hover:text-gray-900">Service</a>
              <a href="#" class="text-gray-700 hover:text-gray-900">About Us</a>
              <a href="#" class="text-gray-700 hover:text-gray-900">News</a>
              <button @click="showLoginModal = true" class="px-4 py-2 rounded-md text-gray-700 hover:bg-gray-100">Login</button>
            </div>
          </div>
        </div>
      </nav>

      <!-- Main Content Area -->
      <main class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
        <!-- Service Cards -->
        <div class="grid gap-6 mb-8">
          <div 
            class="bg-white rounded-lg shadow-sm p-6 flex justify-between items-center hover:shadow-md transition-shadow cursor-pointer"
            @click="showRecycleForm = true"
          >
            <h2 class="text-2xl font-semibold text-gray-800">Recycle My Ewaste</h2>
            <span class="text-2xl">&gt;</span>
          </div>
          
          <div class="bg-white rounded-lg shadow-sm p-6 flex justify-between items-center hover:shadow-md transition-shadow">
            <span class="text-2xl">&lt;</span>
            <h2 class="text-2xl font-semibold text-gray-800">Data Service</h2>
          </div>
        </div>

        <!-- Banner Area -->
        <div class="grid grid-cols-3 gap-6">
          <div class="bg-white rounded-lg shadow-sm aspect-[3/4]"></div>
          <div class="bg-white rounded-lg shadow-sm aspect-[3/4] relative">
            <div class="absolute bottom-4 left-1/2 -translate-x-1/2">
              <div class="bg-blue-500 text-white px-4 py-2 rounded-md">Banner</div>
            </div>
          </div>
          <div class="bg-white rounded-lg shadow-sm aspect-[3/4]"></div>
        </div>
      </main>

      <!-- Footer -->
      <footer class="bg-white mt-12 border-t">
        <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
          <div class="grid grid-cols-4 gap-8">
            <div>
              <div class="w-16 h-16 bg-blue-500 rounded-md"></div>
            </div>
            <div class="space-y-2">
              <p class="text-gray-600">📞: 00000000000</p>
              <p class="text-gray-600">📧: ********@**.com</p>
            </div>
            <div class="space-y-2">
              <p class="hover:text-blue-500 cursor-pointer">Contact</p>
              <p class="hover:text-blue-500 cursor-pointer">News</p>
              <p class="hover:text-blue-500 cursor-pointer">Our policy</p>
            </div>
            <div class="space-y-2">
              <p class="hover:text-blue-500 cursor-pointer">Our Story</p>
              <p class="hover:text-blue-500 cursor-pointer">About Us</p>
            </div>
          </div>
        </div>
      </footer>
    </div>

    <!-- Login Modal -->
    <LoginModal 
        :is-open="showLoginModal" 
        @close="showLoginModal = false"
        @switch-to-sign-up="switchToSignUp"
    />

    <!-- SignUp Modal -->
    <SignUpModal 
        :is-open="showSignUpModal"
        @close="showSignUpModal = false"
        @switch-to-login="switchToLogin"
    />

    <!-- Recycle Form Modal -->
    <RecycleForm :is-open="showRecycleForm" @close="showRecycleForm = false" />
  </div>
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