<template>
    <nav>
        <div :class="[
            'flex',
            isVertical ? 'flex-col space-y-2' : 'items-center space-x-4'
        ]">
            <template v-for="item in navigationItems" :key="item.path">
                <router-link 
                    :to="item.path" 
                    :class="[
                        'flex items-center space-x-2 px-4 py-2 rounded-md transition-colors',
                        isVertical ? 'w-full' : '',
                        route.path === item.path 
                            ? 'bg-blue-50 text-blue-500' 
                            : 'text-gray-700 hover:bg-gray-100'
                    ]"
                >
                    <span class="text-lg">{{ item.icon }}</span>
                    <span>{{ item.name }}</span>
                </router-link>
            </template>
        </div>
    </nav>
</template>

<script setup lang="ts">
import { useRoute } from 'vue-router';
import { navigationItems } from '../config/navigation';

const route = useRoute();

defineProps<{
    isVertical?: boolean;
}>();
</script> 