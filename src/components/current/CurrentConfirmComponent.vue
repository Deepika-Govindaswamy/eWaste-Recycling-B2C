<template>
    <div class="bg-[url('/images/bg/background3.png')] bg-center bg-cover bg-no-repeat min-h-screen">
        <div class="container mx-auto py-12 px-4 mt-6">
            <!-- 面包屑导航 -->
            <div class="py-3 mb-4">
                <div class="container mx-auto flex items-center text-sm">
                    <router-link to="/" class="text-[#0B7373] hover:text-teal-700">Home</router-link>
                    <span class="mx-2 text-gray-500">></span>
                    <router-link to="/recycle-now" class="text-[#0B7373] hover:text-teal-700">Recycle Now</router-link>
                    <span class="mx-2 text-gray-500">></span>
                    <router-link to="/recycle/current" class="text-[#0B7373] hover:text-teal-700">Current</router-link>
                    <span class="mx-2 text-gray-500">></span>
                    <span class="text-gray-700">Confirm</span>
                </div>
            </div>

            <!-- 确认信息 -->
            <div class="bg-white/40 rounded-lg shadow-lg p-8 mb-8">
                <h2 class="text-2xl font-bold mb-6 text-[#0B7373]">Check all the information of your device again.</h2>

                <!-- 设备信息表格 -->
                <div class="border border-gray-200 rounded-lg overflow-hidden">
                    <table class="min-w-full divide-y divide-gray-200">
                        <tbody class="divide-y divide-gray-200">
                            <tr>
                                <td class="px-6 py-4 whitespace-nowrap w-1/3 border-r border-gray-200">
                                    <div class="text-sm font-bold text-gray-700">Category</div>
                                </td>
                                <td class="px-6 py-4 whitespace-nowrap">
                                    <div class="text-sm text-gray-900">Current</div>
                                </td>
                            </tr>
                            <tr>
                                <td class="px-6 py-4 whitespace-nowrap w-1/3 border-r border-gray-200">
                                    <div class="text-sm font-bold text-gray-700">Device Type</div>
                                </td>
                                <td class="px-6 py-4 whitespace-nowrap">
                                    <div class="text-sm text-gray-900">Phone</div>
                                </td>
                            </tr>
                            <tr>
                                <td class="px-6 py-4 whitespace-nowrap w-1/3 border-r border-gray-200">
                                    <div class="text-sm font-bold text-gray-700">Device Brand</div>
                                </td>
                                <td class="px-6 py-4 whitespace-nowrap">
                                    <div class="text-sm text-gray-900">Apple</div>
                                </td>
                            </tr>
                            <tr>
                                <td class="px-6 py-4 whitespace-nowrap w-1/3 border-r border-gray-200">
                                    <div class="text-sm font-bold text-gray-700">Device Name</div>
                                </td>
                                <td class="px-6 py-4 whitespace-nowrap">
                                    <div class="text-sm text-gray-900">iPhone 16</div>
                                </td>
                            </tr>
                            <tr>
                                <td class="px-6 py-4 whitespace-nowrap w-1/3 border-r border-gray-200">
                                    <div class="text-sm font-bold text-gray-700">Device Color</div>
                                </td>
                                <td class="px-6 py-4 whitespace-nowrap">
                                    <div class="text-sm text-gray-900">Black</div>
                                </td>
                            </tr>
                            <tr>
                                <td class="px-6 py-4 whitespace-nowrap w-1/3 border-r border-gray-200">
                                    <div class="text-sm font-bold text-gray-700">Device Storage</div>
                                </td>
                                <td class="px-6 py-4 whitespace-nowrap">
                                    <div class="text-sm text-gray-900">256G</div>
                                </td>
                            </tr>
                            <tr>
                                <td class="px-6 py-4 whitespace-nowrap w-1/3 border-r border-gray-200">
                                    <div class="text-sm font-bold text-gray-700">Device Condition</div>
                                </td>
                                <td class="px-6 py-4 whitespace-nowrap">
                                    <div class="text-sm text-gray-900">Brand New</div>
                                </td>
                            </tr>
                            <tr>
                                <td class="px-6 py-4 whitespace-nowrap w-1/3 border-r border-gray-200">
                                    <div class="text-sm font-bold text-gray-700">Suggested Price</div>
                                </td>
                                <td class="px-6 py-4 whitespace-nowrap">
                                    <div class="text-sm text-gray-900">£499.0</div>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>

                <!-- 同意条款 -->
                <div class="mt-8 space-y-4">
                    <div class="flex items-start">
                        <input id="terms" name="terms" type="checkbox" class="h-4 w-4 text-[#0B7373] focus:ring-[#0B7373] border-gray-300 rounded mt-1" />
                        <label for="terms" class="ml-2 block text-sm text-gray-700 font-bold"> I would like to xxxxx from www.xxx.com </label>
                    </div>
                    <div class="flex items-start">
                        <input id="privacy" name="privacy" type="checkbox" class="h-4 w-4 text-[#0B7373] focus:ring-[#0B7373] border-gray-300 rounded mt-1" />
                        <label for="privacy" class="ml-2 block text-sm text-gray-700 font-bold"> I agree to the privacy policy and terms & conditions. </label>
                    </div>
                </div>
            </div>

            <!-- 按钮 -->
            <div class="flex pt-4 gap-8">
                <button
                    type="button"
                    class="bg-gray-500 hover:bg-gray-600 text-white px-28 py-2 shadow-lg shadow-[#aaaaaa] rounded-md transition-colors duration-300 flex items-center"
                    @click="goBack"
                >
                    Back
                </button>
                <button
                    type="button"
                    class="bg-[#81D8D0] hover:bg-[#6ecbc3] shadow-lg shadow-[#6ecbc3] text-white px-28 py-2 rounded-md transition-colors duration-300 flex items-center"
                    @click="submit"
                >
                    Submit
                </button>
            </div>
        </div>
    </div>
</template>

<script setup>
import { useRouter } from "vue-router";

const router = useRouter();

const goBack = () => {
    router.go(-1);
};

const submit = () => {
    router.push("/recycle/current-result");
};
</script> 