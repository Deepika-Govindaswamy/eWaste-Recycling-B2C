<template>
    <div class="bg-[url('/images/bg/background3.png')] bg-center bg-cover bg-no-repeat min-h-screen">
        <div class="bg-[rgba(241,236,251,0.2)] min-h-screen">
            <div class="container mx-auto py-12 px-4">
                <div class="py-3 mb-4">
                    <div class="container mx-auto flex items-center text-sm">
                        <router-link to="/" class="text-[#0B7373] hover:text-teal-700">Home</router-link>
                        <span class="mx-2 text-gray-500">></span>
                        <router-link to="/recycle-now" class="text-[#0B7373] hover:text-teal-700">Recycle Now</router-link>
                        <span class="mx-2 text-gray-500">></span>
                        <router-link to="/recycle/unknown" class="text-[#0B7373] hover:text-teal-700">Unknown</router-link>
                        <span class="mx-2 text-gray-500">></span>
                        <span class="text-gray-700">Result</span>
                    </div>
                </div>

                <div class="text-2xl font-bold text-left text-[#0B7373]">We have received your device information.</div>

                <hr class="my-6" />

                <div class="p-6 mt-8 border-l-4 border-[#0B7373] pl-4 space-y-4 font-comic">
                    <p>Based on your selected device type "Unknown," a dedicated reviewer will assess your device.</p>
                    <p>Please wait for our administrator to review your order.</p>
                    <p>We will respond with the review results within 1-3 business days.</p>
                    <p>You can check your order progress and details in your account.</p>
                    <p>Once approved, we will provide further instructions on the next steps of the recycling process.</p>
                </div>
                <hr class="mt-6" />

                <div class="text-2xl font-bold text-left text-[#0B7373] mt-8">Thanks for your trust.</div>

                <!-- 按钮 -->
                <div class="flex pt-4 gap-8">
                    <button
                        type="button"
                        class="bg-gray-500 hover:bg-gray-600 text-white px-28 py-2 shadow-lg shadow-[#aaaaaa] rounded-md transition-colors duration-300 flex items-center"
                        @click="goHome"
                    >
                        Back to Home
                    </button>
                    <button
                        type="button"
                        class="bg-[#81D8D0] hover:bg-[#6ecbc3] shadow-lg shadow-[#6ecbc3] text-white px-28 py-2 rounded-md transition-colors duration-300 flex items-center"
                        @click="viewOrder"
                    >
                        View My Order
                    </button>
                </div>
            </div>
        </div>
    </div>
</template>

<script setup>
import { useRouter } from "vue-router";

const router = useRouter();

const goHome = () => {
    router.push("/");
};

const viewOrder = () => {
    router.push("/user/orders");
};
</script>
