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
                <span class="text-[#0B7373] font-medium">Result</span>
            </div>

            <!-- Main content -->
            <div class="container mx-auto">
                <div class="mx-auto">
                    <h1 class="text-2xl font-bold mb-6 text-[#0B7373]">Based on the information you provided and market trends, we have summarized the following valuation data for your reference.</h1>

                    <!-- Valuation table -->
                    <div class="mb-8 overflow-x-auto">
                        <table class="w-full border-collapse border border-gray-300">
                            <thead>
                                <tr class="bg-gray-100">
                                    <th class="border border-gray-300 p-3 text-left">#</th>
                                    <th class="border border-gray-300 p-3 text-left">Pictures</th>
                                    <th class="border border-gray-300 p-3 text-left">Name</th>
                                    <th class="border border-gray-300 p-3 text-left">Appearance</th>
                                    <th class="border border-gray-300 p-3 text-left">Features</th>
                                    <th class="border border-gray-300 p-3 text-left">Usage</th>
                                    <th class="border border-gray-300 p-3 text-left">History</th>
                                    <th class="border border-gray-300 p-3 text-left">Price</th>
                                    <th class="border border-gray-300 p-3 text-left">Link</th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr v-for="(item, index) in valuationData" :key="index" class="hover:bg-gray-50">
                                    <td class="border border-gray-300 p-3 text-center">{{ index + 1 }}</td>
                                    <td class="border border-gray-300 p-3">
                                        <div class="w-16 h-16 mx-auto">
                                            <img :src="item.image" alt="Device" class="w-full h-full object-cover" />
                                        </div>
                                    </td>
                                    <td class="border border-gray-300 p-3">{{ item.name }}</td>
                                    <td class="border border-gray-300 p-3">{{ item.appearance }}</td>
                                    <td class="border border-gray-300 p-3">{{ item.features }}</td>
                                    <td class="border border-gray-300 p-3">{{ item.usage }}</td>
                                    <td class="border border-gray-300 p-3">{{ item.history }}</td>
                                    <td class="border border-gray-300 p-3">{{ item.price }}</td>
                                    <td class="border border-gray-300 p-3">
                                        <a :href="item.link" class="text-[#0B7373] hover:underline">{{ item.linkText }}</a>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>

                    <!-- Pagination -->
                    <div class="flex justify-center mb-8">
                        <div class="flex space-x-2">
                            <button
                                v-for="page in 5"
                                :key="page"
                                class="w-8 h-8 flex items-center justify-center rounded-md"
                                :class="page === currentPage ? 'bg-[#0B7373] text-white' : 'text-[#0B7373] hover:bg-gray-200'"
                                @click="currentPage = page"
                            >
                                {{ page }}
                            </button>
                            <button class="flex items-center justify-center px-3 text-[#0B7373] hover:bg-gray-200 rounded-md">
                                Next
                                <svg xmlns="http://www.w3.org/2000/svg" class="h-4 w-4 ml-1" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7" />
                                </svg>
                            </button>
                        </div>
                    </div>

                    <!-- Back to Home button -->
                    <div class="flex">
                        <router-link to="/" class="bg-gray-500 hover:bg-gray-600 text-white px-8 py-2 rounded-md transition-colors duration-300"> Back to Home </router-link>
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<script setup>
import { ref } from "vue";

const currentPage = ref(1);

const valuationData = ref([
    {
        image: "/images/u1990.png",
        name: "iPhone 6 plus",
        appearance: "Black",
        features: "16G",
        usage: "5 years...",
        history: "Repaired ...",
        price: "£100",
        link: "https://www.xxx.com",
        linkText: "www.xxx....",
    },
    {
        image: "/images/u1990.png",
        name: "iPhone 6 plus",
        appearance: "Black",
        features: "16G",
        usage: "5 years...",
        history: "Repaired ...",
        price: "£100",
        link: "https://www.xxx.com",
        linkText: "www.xxx....",
    },
    {
        image: "/images/u1990.png",
        name: "iPhone 6 plus",
        appearance: "Black",
        features: "16G",
        usage: "5 years...",
        history: "Repaired ...",
        price: "£100",
        link: "https://www.xxx.com",
        linkText: "www.xxx....",
    },
    {
        image: "/images/u1990.png",
        name: "iPhone 6 plus",
        appearance: "Black",
        features: "16G",
        usage: "5 years...",
        history: "Repaired ...",
        price: "£100",
        link: "https://www.xxx.com",
        linkText: "www.xxx....",
    },
    {
        image: "/images/u1990.png",
        name: "iPhone 6 plus",
        appearance: "Black",
        features: "16G",
        usage: "5 years...",
        history: "Repaired ...",
        price: "£100",
        link: "https://www.xxx.com",
        linkText: "www.xxx....",
    },
    {
        image: "/images/u1990.png",
        name: "iPhone 6 plus",
        appearance: "Black",
        features: "16G",
        usage: "5 years...",
        history: "Repaired ...",
        price: "£100",
        link: "https://www.xxx.com",
        linkText: "www.xxx....",
    },
    {
        image: "/images/u1990.png",
        name: "iPhone 6 plus",
        appearance: "Black",
        features: "16G",
        usage: "5 years...",
        history: "Repaired ...",
        price: "£100",
        link: "https://www.xxx.com",
        linkText: "www.xxx....",
    },
    {
        image: "/images/u1990.png",
        name: "iPhone 6 plus",
        appearance: "Black",
        features: "16G",
        usage: "5 years...",
        history: "Repaired ...",
        price: "£100",
        link: "https://www.xxx.com",
        linkText: "www.xxx....",
    },
]);
</script>
