<template>
    <div class="bg-[url('/images/bg/background5.png')] bg-center bg-cover bg-no-repeat">
        <div class="container mx-auto py-12 px-4">
            <!-- 面包屑导航 -->
            <div class="py-3 mb-4">
                <div class="container mx-auto flex items-center text-sm">
                    <router-link to="/" class="text-[#0B7373] hover:text-teal-700">Home</router-link>
                    <span class="mx-2 text-gray-500">></span>
                    <router-link to="/recycle-now" class="text-[#0B7373] hover:text-teal-700">Recycle Now</router-link>
                    <span class="mx-2 text-gray-500">></span>
                    <span class="text-gray-700">Current</span>
                </div>
            </div>

            <!-- 确认信息 -->
            <div class="mb-8">
                <h2 class="text-xl font-bold mb-4">You have confirmed that your device belongs to the <span class="text-[#0B7373]">Current</span>.</h2>
                <p class="text-gray-700 mb-6">
                    <strong class="text-[#0B7373]">Current:</strong> Your device is brand new or a product released within the past one to two years, with little to no usage or only minor signs of
                    use, minimal wear, and a short usage period (e.g. a brand- new iPhone 16 Pro Max, or a laptop that is still under warranty with little to no damage.).
                </p>
                <hr class="my-6" />
            </div>

            <!-- 表单 -->
            <div>
                <h2 class="text-xl font-bold mb-4">Help us with finishing the below survey to estimate the value of your device.</h2>
                <p class="text-sm text-gray-500 mb-6">" <span class="text-[#0B7373]">*</span> " indicates required fields</p>

                <form class="space-y-6">
                    <!-- 设备类型 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Device Type <span class="text-red-500">*</span></label>
                        <select class="w-full p-2 border border-gray-300 rounded bg-gray-200" disabled>
                            <option>Phone</option>
                        </select>
                    </div>

                    <!-- 品牌 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Brand <span class="text-red-500">*</span></label>
                        <select class="w-full p-2 border border-gray-300 rounded bg-gray-200" disabled>
                            <option>Apple</option>
                        </select>
                    </div>

                    <!-- 名称 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Name <span class="text-red-500">*</span></label>
                        <input type="text" value="iPhone 16" class="w-full p-2 border border-gray-200 rounded" disabled />
                    </div>

                    <!-- 颜色 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Color <span class="text-red-500">*</span></label>
                        <select class="w-full p-2 border border-gray-300 rounded bg-gray-200" disabled>
                            <option>Black</option>
                        </select>
                    </div>

                    <!-- 存储 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Storage <span class="text-red-500">*</span></label>
                        <select class="w-full p-2 border border-gray-300 rounded bg-gray-200" disabled>
                            <option>256G</option>
                        </select>
                    </div>

                    <!-- 状态 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Condition <span class="text-red-500">*</span></label>
                        <select class="w-full p-2 border border-gray-300 rounded bg-gray-200" disabled>
                            <option>Brand new (100%)</option>
                        </select>
                    </div>

                    <!-- 建议价格 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Suggested Price <span class="text-red-500">*</span></label>
                        <input type="text" placeholder="Suggested Price" class="w-full p-2 border border-gray-300 rounded bg-gray-200" disabled />
                    </div>

                    <!-- 按钮 -->
                    <div class="flex pt-4 gap-8">
                        <button type="button" class="bg-gray-500 hover:bg-gray-600 text-white px-28 py-2 shadow-lg shadow-[#aaaaaa] rounded-md transition-colors duration-300 flex items-center">
                            Cancel
                        </button>
                        <button
                            type="button"
                            class="bg-[#81D8D0] hover:bg-[#6ecbc3] shadow-lg shadow-[#6ecbc3] text-white px-28 py-2 rounded-md transition-colors duration-300 flex items-center"
                            @click="goToConfirm"
                        >
                            Next
                        </button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</template>

<script setup>
import { useRouter } from "vue-router";

const router = useRouter();

const goToConfirm = () => {
    router.push("/recycle/current-confirm");
};
</script>
