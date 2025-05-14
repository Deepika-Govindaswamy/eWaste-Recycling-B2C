<template>
    <div class="container mx-auto py-8 px-4">
        <div class="py-3 mb-4">
            <div class="mx-auto flex items-center text-sm">
                <router-link to="/" class="text-[#0B7373] hover:text-teal-700">Home</router-link>
                <span class="mx-2 text-gray-500">></span>
                <span class="text-gray-700">Data Service</span>
            </div>
        </div>
        <img src="/images/data-service/u2296.png" class="w-full" />

        <!-- Service selection -->
        <div class="bg-white/80 rounded-lg shadow-xl p-8 mx-auto">
            <h2 class="text-lg text-center lg:text-left lg:text-2xl font-bold text-gray-800">Which of the following services do you need??</h2>

            <div class="flex flex-col items-center md:flex-row gap-20">
                <div class="flex-1">
                    <div class="border-l-4 border-solid border-[#81D8D0] pl-4">
                        <div class="space-y-4">
                            <div class="flex items-start">
                                <input
                                    id="data-erase"
                                    :checked="selectedService === 'erase'"
                                    type="checkbox"
                                    class="h-5 w-5 text-teal-500 focus:ring-teal-400 border-gray-300 rounded mt-1"
                                    @change="handleCheckboxChange('erase')"
                                />
                                <label for="data-erase" class="ml-2 block text-lg font-bold text-gray-700"> Data Erase </label>
                            </div>

                            <div class="flex items-start">
                                <input
                                    id="data-retrieval"
                                    :checked="selectedService === 'retrieval'"
                                    type="checkbox"
                                    class="h-5 w-5 text-teal-500 focus:ring-teal-400 border-gray-300 rounded mt-1"
                                    @change="handleCheckboxChange('retrieval')"
                                />
                                <label for="data-retrieval" class="ml-2 block text-lg font-bold text-gray-700"> Data Retrieval </label>
                            </div>
                        </div>

                        <div class="mt-8 space-y-4 text-gray-700">
                            <p class="font-medium">
                                <strong class="text-teal-600">Data Erase:</strong> We will provide a free data erasure service to protect your privacy and facilitate the subsequent recycling of your
                                device.
                            </p>
                            <p class="font-medium">
                                <strong class="text-teal-600">Data Retrieval:</strong> We will provide a paid data retrieval service. Our staff will extract the data from your device according to your
                                requirements and securely store it on our cloud server. The data will be retained for a limited period, and the cost will vary depending on the service option you
                                choose.
                            </p>
                        </div>
                    </div>
                </div>

                <div class="flex items-center justify-center">
                    <img src="/images/data-service/u2339.png" class="max-w-full w-full lg:w-auto lg:h-[340px] rounded-lg" />
                </div>
            </div>

            <button
                @click="continueToService"
                class="bg-teal-500 hover:bg-teal-600 text-white font-bold py-3 px-8 rounded-md shadow-lg transition duration-300 mt-8"
                :disabled="!selectedService"
                :class="{ 'opacity-50 cursor-not-allowed': !selectedService }"
            >
                Continue
            </button>
        </div>
    </div>
</template>

<script setup>
import { ref } from "vue";
import { useRouter } from "vue-router";

const router = useRouter();
const selectedService = ref("");

// Handle checkbox change to ensure only one is selected
const handleCheckboxChange = (value) => {
    if (selectedService.value === value) {
        selectedService.value = "";
    } else {
        selectedService.value = value;
    }
};

// Continue to selected service page
const continueToService = () => {
    if (selectedService.value === "erase") {
        router.push("/data-service/erase");
    } else if (selectedService.value === "retrieval") {
        router.push("/data-service/retrieval");
    }
};
</script>
