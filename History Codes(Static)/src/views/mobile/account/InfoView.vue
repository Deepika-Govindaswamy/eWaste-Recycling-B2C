<template>
    <div class="p-4">
        <div class="bg-white rounded-lg shadow p-6 space-y-4">
            <div class="space-y-2">
                <label class="block text-sm font-medium text-gray-700">Username</label>
                <input 
                    type="text" 
                    class="w-full px-3 py-2 border border-gray-300 rounded-md"
                    value="John Doe"
                    readonly
                >
            </div>
            <div class="space-y-2">
                <label class="block text-sm font-medium text-gray-700">Email</label>
                <input 
                    type="email" 
                    class="w-full px-3 py-2 border border-gray-300 rounded-md"
                    value="john@example.com"
                    readonly
                >
            </div>
            <div class="space-y-2">
                <label class="block text-sm font-medium text-gray-700">Phone</label>
                <input 
                    type="tel" 
                    class="w-full px-3 py-2 border border-gray-300 rounded-md"
                    value="+1 234 567 890"
                    readonly
                >
            </div>
        </div>
    </div>
</template>

<script setup lang="ts">
</script> 