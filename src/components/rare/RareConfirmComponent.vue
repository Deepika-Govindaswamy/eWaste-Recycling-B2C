<template>
    <div class="bg-[#F5F5F5] bg-[url('/images/bg/background6.png')] bg-center bg-cover bg-no-repeat">
        <div class="mx-auto px-4 bg-[rgba(241,236,251,0.5)] min-h-screen">
            <!-- Breadcrumb navigation -->
            <div class="container mx-auto flex items-center text-sm py-6">
                <router-link to="/" class="text-[#0B7373] hover:text-teal-700 font-medium">Home</router-link>
                <span class="mx-2 text-[#0B7373]">></span>
                <router-link to="/recycle-now" class="text-[#0B7373] hover:text-teal-700 font-medium">Recycle Now</router-link>
                <span class="mx-2 text-[#0B7373]">></span>
                <router-link to="/recycle/rare" class="text-[#0B7373] hover:text-teal-700 font-medium">Rare</router-link>
                <span class="mx-2 text-[#0B7373]">></span>
                <span class="text-[#0B7373] font-medium">Confirm</span>
            </div>

            <!-- Main content -->
            <div class="container mx-auto">
                <h1 class="text-2xl font-bold mb-6 text-[#0B7373]">Check all the information of your device again.</h1>

                <div class="max-w-3xl">
                    <!-- Order information table -->
                    <div class="mb-8 border-t border-gray-300">
                        <div class="flex border-b border-gray-300">
                            <div class="w-1/3 py-3 px-4 font-bold text-gray-700 border-r border-solid border-gray-300">Category</div>
                            <div class="w-2/3 py-3 px-4">Rare</div>
                        </div>

                        <div class="flex border-b border-gray-300">
                            <div class="w-1/3 py-3 px-4 font-bold text-gray-700 border-r border-solid border-gray-300">Device name</div>
                            <div class="w-2/3 py-3 px-4">iPhone 16 pro max Custom edition</div>
                        </div>

                        <div class="flex border-b border-gray-300">
                            <div class="w-1/3 py-3 px-4 font-bold text-gray-700 border-r border-solid border-gray-300">Device appearance</div>
                            <div class="w-2/3 py-3 px-4">Gold and Brown Leather</div>
                        </div>

                        <div class="flex border-b border-gray-300">
                            <div class="w-1/3 py-3 px-4 font-bold text-gray-700 border-r border-solid border-gray-300">Device features</div>
                            <div class="w-2/3 py-3 px-4">1T, 5000M Pixel, M4 Chip</div>
                        </div>

                        <div class="flex border-b border-gray-300">
                            <div class="w-1/3 py-3 px-4 font-bold text-gray-700 border-r border-solid border-gray-300">Device usage</div>
                            <div class="w-2/3 py-3 px-4">Brand new, no damage, no activate</div>
                        </div>

                        <div class="flex border-b border-gray-300">
                            <div class="w-1/3 py-3 px-4 font-bold text-gray-700 border-r border-solid border-gray-300">Special Value</div>
                            <div class="w-2/3 py-3 px-4">18K gold body, calf leather back cover, diamond embellishments.</div>
                        </div>

                        <div class="flex border-b border-gray-300">
                            <div class="w-1/3 py-3 px-4 font-bold text-gray-700 border-r border-solid border-gray-300">Device pictures</div>
                            <div class="w-2/3 py-3 px-4">
                                <div class="w-32 h-32 border border-gray-300 rounded-md overflow-hidden">
                                    <!-- <img src="/images/rare-device.jpg" alt="Device" class="w-full h-full object-cover" /> -->
                                </div>
                            </div>
                        </div>
                    </div>

                    <!-- Checkboxes -->
                    <div class="mb-8 space-y-4">
                        <div class="flex items-start">
                            <input type="checkbox" id="receive-emails" class="h-5 w-5 text-[#797979] focus:ring-[#797979] border-gray-300 rounded mt-1 mr-2" />
                            <label for="receive-emails" class="text-gray-700">I would like to xxxxx from www.xxx.com</label>
                        </div>

                        <div class="flex items-start">
                            <input type="checkbox" id="agree-terms" class="h-5 w-5 text-[#797979] focus:ring-[#797979] border-gray-300 rounded mt-1 mr-2" />
                            <label for="agree-terms" class="text-gray-700">
                                I agree to the
                                <a href="#" class="text-[#0B7373] underline">privacy policy</a>
                                and
                                <a href="#" class="text-[#0B7373] underline">terms & conditions.</a>
                            </label>
                        </div>
                    </div>

                    <!-- Action buttons -->
                    <div class="flex gap-4">
                        <button type="button" class="bg-gray-500 hover:bg-gray-600 text-white px-16 py-2 rounded-md transition-colors duration-300" @click="goBack">Back</button>

                        <button type="button" class="bg-[#81D8D0] hover:bg-[#6ecbc3] text-white px-16 py-2 rounded-md transition-colors duration-300" @click="submitForm">Submit</button>
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<script setup>
import { useRouter } from "vue-router";

const router = useRouter();

const goBack = () => {
    router.push("/recycle/rare");
};

const submitForm = () => {
    router.push("/recycle/rare-result");
};
</script>

<style>
/* Override the default checkbox color */
input[type="checkbox"]:checked {
    background-color: #797979;
    border-color: #797979;
    color: #797979;
}
</style>
