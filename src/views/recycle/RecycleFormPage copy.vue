<template>
    <div class="bg-[url('/images/bg/recyle-now-bg.png')] bg-cover bg-center bg-cover">
        <div class="container mx-auto py-12 px-4">
            <!-- 面包屑导航 -->
            <div class="breadcrumb py-3 px-4 mb-4">
                <div class="container mx-auto flex items-center text-sm">
                    <router-link to="/" class="text-[#0B7373] hover:text-teal-700">Home</router-link>
                    <span class="mx-2 text-gray-500">></span>
                    <router-link to="/recycle-now" class="text-[#0B7373] hover:text-teal-700">Recycle Now</router-link>
                    <span class="mx-2 text-gray-500">></span>
                    <span class="text-gray-700">Recycle</span>
                </div>
            </div>

            <!-- 确认信息 -->
            <div class="mb-8">
                <h2 class="text-xl font-bold mb-4">You have confirmed that your device belongs to the <span class="text-[#0B7373]">Recycle</span>.</h2>
                <p class="text-gray-700 mb-6">
                    <strong class="text-[#0B7373]">Recycle:</strong> Clearly know your device's model, name, features, etc. Your device is a second-hand product with a certain degree of usage marks
                    and wear (e.g. second-hand smartphones, laptops, hard drives, etc., that were mass-produced in previous years and widely circulated in the market).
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
                        <select class="w-full p-2 border border-gray-300 rounded">
                            <option>Phone</option>
                        </select>
                    </div>

                    <!-- 品牌 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Brand <span class="text-red-500">*</span></label>
                        <select class="w-full p-2 border border-gray-300 rounded">
                            <option>Apple</option>
                        </select>
                    </div>

                    <!-- 名称 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Name <span class="text-red-500">*</span></label>
                        <input type="text" value="iPhone 16" class="w-full p-2 border border-gray-300 rounded" />
                    </div>

                    <!-- 颜色 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Color <span class="text-red-500">*</span></label>
                        <select class="w-full p-2 border border-gray-300 rounded">
                            <option>Black</option>
                        </select>
                    </div>

                    <!-- 存储 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Storage <span class="text-red-500">*</span></label>
                        <select class="w-full p-2 border border-gray-300 rounded">
                            <option>256G</option>
                        </select>
                    </div>

                    <!-- 状态 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Condition <span class="text-red-500">*</span></label>
                        <select class="w-full p-2 border border-gray-300 rounded">
                            <option>Brand new (100%)</option>
                        </select>
                    </div>

                    <!-- 建议价格 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Suggested Price <span class="text-red-500">*</span></label>
                        <input type="text" placeholder="Suggested Price" class="w-full p-2 border border-gray-300 rounded" />
                    </div>

                    <!-- 按钮 -->
                    <div class="flex pt-4 gap-8">
                        <button
                            type="button"
                            class="bg-gray-500 hover:bg-gray-600 text-white px-28 py-2 shadow-lg shadow-[#aaaaaa] rounded-md transition-colors duration-300 flex items-center"
                            @click="$router.push('/recycle-now')"
                        >
                            Cancel
                        </button>
                        <button
                            type="button"
                            class="bg-[#81D8D0] hover:bg-[#6ecbc3] shadow-lg shadow-[#6ecbc3] text-white px-28 py-2 rounded-md transition-colors duration-300 flex items-center"
                            @click="$router.push('/recycle/confirm')"
                        >
                            Next
                        </button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</template>
