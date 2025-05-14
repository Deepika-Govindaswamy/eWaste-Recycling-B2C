<template>
    <div class="p-4">
        <div class="space-y-4">
            <!-- Data Usage Card -->
            <div class="bg-white rounded-lg shadow p-4">
                <h3 class="font-semibold mb-2">Data Usage</h3>
                <div class="space-y-2">
                    <div class="flex justify-between text-sm">
                        <span>Used</span>
                        <span>1.5 GB</span>
                    </div>
                    <div class="w-full bg-gray-200 rounded-full h-2">
                        <div class="bg-blue-500 h-2 rounded-full" style="width: 45%"></div>
                    </div>
                    <div class="flex justify-between text-sm">
                        <span>Available</span>
                        <span>3.5 GB</span>
                    </div>
                </div>
            </div>

            <!-- Data History -->
            <div class="bg-white rounded-lg shadow p-4">
                <h3 class="font-semibold mb-2">Recent Activity</h3>
                <div class="space-y-2">
                    <div class="flex justify-between text-sm">
                        <span>Backup - March 15</span>
                        <span>500 MB</span>
                    </div>
                    <div class="flex justify-between text-sm">
                        <span>Backup - March 10</span>
                        <span>1 GB</span>
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<script setup lang="ts">
</script> 