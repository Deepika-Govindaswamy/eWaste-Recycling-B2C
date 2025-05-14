<template>
    <div class="bg-[#F5F5F5] bg-[url('/images/bg/background6.png')] bg-center bg-cover bg-no-repeat">
        <div class="mx-auto px-4 bg-[rgba(241,236,251,0.5)] min-h-screen">
            <!-- Breadcrumb navigation -->
            <div class="container mx-auto flex items-center text-sm py-6">
                <router-link to="/" class="text-[#0B7373] hover:text-teal-700 font-medium">Home</router-link>
                <span class="mx-2 text-[#0B7373]">></span>
                <router-link to="/data-service" class="text-[#0B7373] hover:text-teal-700 font-medium">Data Service</router-link>
                <span class="mx-2 text-[#0B7373]">></span>
                <span class="text-[#0B7373] font-medium">Data Erase</span>
            </div>

            <!-- Main content -->
            <div class="container mx-auto">
                <h1 class="text-2xl font-bold mb-6">You have selected the <span class="text-[#0B7373]">Data Erase</span> service.</h1>

                <div class="mb-6">
                    <p class="mb-2 font-comic">
                        <span class="text-[#0B7373] font-bold">Data Erase:</span> We will provide a free data erasure service to protect your privacy and facilitate the subsequent recycling of your
                        device.
                    </p>

                    <div class="flex items-start mt-4">
                        <div class="bg-[#0B7373] rounded-full w-8 h-8 flex items-center justify-center text-white mr-2 flex-shrink-0">
                            <span class="font-bold">!</span>
                        </div>
                        <p class="text-gray-700">This action is <span class="text-[#0B7373] font-medium">irreversible</span>.</p>
                    </div>
                </div>

                <hr class="my-6 border-gray-300" />

                <!-- Search section (top) -->
                <div class="mb-8">
                    <h2 class="text-2xl font-bold text-[#0B7373] mb-6">Search the nearest service center</h2>

                    <div class="flex flex-col md:flex-row gap-4 mb-4 lg:w-3/5">
                        <div class="flex-grow">
                            <input type="text" placeholder="Enter your Postcode to search the nearest center" class="w-full p-3 border border-gray-300 rounded-md" />
                        </div>
                        <button class="bg-[#81D8D0] text-white px-6 py-3 rounded-md hover:bg-[#6ecbc3] flex items-center">
                            <img src="/images/search.png" class="w-5 h-5 mr-2" />
                            Search
                        </button>
                    </div>
                </div>

                <!-- Map and Help section (bottom, side by side) -->
                <div class="flex flex-col lg:flex-row gap-8">
                    <!-- Left column - Map -->
                    <div class="lg:w-3/5">
                        <div class="border border-gray-300 rounded-md overflow-hidden relative">
                            <div class="text-xs absolute top-2 left-2 z-10 bg-white px-2 py-1 rounded text-blue-600 hover:underline cursor-pointer">View larger map</div>
                            <GoogleMap api-key="AIzaSyDMmkXSEkBNcKeQOOAjgfOCPUty_RUb3Og" class="w-full h-[300px]" :zoom="2" :disable-default-ui="true">
                                <Marker :options="{ lat: 40.689247, lng: -74.044502 }" />
                            </GoogleMap>
                            <!-- <img src="/images/google-map.png" class="w-full h-[300px] object-cover" /> -->
                        </div>
                    </div>

                    <!-- Right column - Help section -->
                    <div class="lg:w-2/5">
                        <div class="bg-white border-l-4 border-[#81D8D0] p-6 rounded-r-md shadow-md h-full">
                            <div class="flex items-start">
                                <div class="mr-4">
                                    <svg xmlns="http://www.w3.org/2000/svg" class="h-10 w-10 text-gray-500" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                                        <path
                                            stroke-linecap="round"
                                            stroke-linejoin="round"
                                            stroke-width="2"
                                            d="M8.228 9c.549-1.165 2.03-2 3.772-2 2.21 0 4 1.343 4 3 0 1.4-1.278 2.575-3.006 2.907-.542.104-.994.54-.994 1.093m0 3h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z"
                                        />
                                    </svg>
                                </div>
                                <div>
                                    <h3 class="text-xl font-bold mb-2">How do I deal with my old device?</h3>
                                    <p class="mb-2">Repair? Donate? Sell? Recycle?</p>
                                    <p class="mb-4">Or just let us take care of the rest.</p>

                                    <p class="font-medium">Experience smarter recycling:</p>
                                    <p>Fast, reliable, and more comprehensive than ever.</p>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Navigation buttons -->
                <div class="flex justify-between mt-8">
                    <router-link to="/" class="flex items-center text-[#0B7373] font-medium space-x-2">
                        <img src="/images/arrow-left.png" class="w-8 h-8 transform" />
                        <span>Back to Home</span>
                    </router-link>

                    <router-link to="/recycle-now" class="flex items-center text-[#0B7373] font-medium space-x-2">
                        <span>Recycle Now</span>
                        <img src="/images/arrow-left.png" class="w-8 h-8 transform rotate-180" />
                    </router-link>
                </div>
            </div>
        </div>
    </div>
</template>

<script setup>
import { GoogleMap, Marker } from "vue3-google-map";
</script>
