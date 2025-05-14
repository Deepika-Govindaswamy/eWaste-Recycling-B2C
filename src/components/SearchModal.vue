<template>
	<BaseModal v-model="isOpen" custom-class="w-full lg:w-[60%]" :show-close="false">
		<div class="p-4 md:p-6">
			<!-- 搜索框 -->
			<div class="relative mb-6 md:mb-8">
				<input
					type="text"
					v-model="searchQuery"
					placeholder="Search Anything"
					class="w-full px-3 md:px-4 py-2.5 md:py-3 pr-16 border border-gray-200 focus:outline-none text-base md:text-lg"
					@keyup.enter="handleSearch" />
				<div class="absolute right-0 top-0 h-full flex items-center">
					<button class="px-3 md:px-4 h-full text-gray-400 hover:text-gray-600" @click="handleSearch">
						<svg xmlns="http://www.w3.org/2000/svg" class="h-4 w-4 md:h-5 md:w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
							<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
						</svg>
					</button>
					<button class="px-3 md:px-4 h-full border-l border-gray-200 text-gray-400 hover:text-gray-600" @click="closeModal">
						<svg xmlns="http://www.w3.org/2000/svg" class="h-4 w-4 md:h-5 md:w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
							<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" />
						</svg>
					</button>
				</div>
			</div>

			<!-- 快捷选项 -->
			<div class="space-y-3 md:space-y-4">
				<div class="text-sm md:text-base text-gray-600">I'm Looking For...</div>
				<div class="flex flex-wrap gap-2">
					<button
						v-for="(option, index) in quickOptions"
						:key="index"
						class="px-3 md:px-4 py-1.5 md:py-2 border border-gray-200 text-sm md:text-base text-gray-600 hover:bg-gray-50 transition-colors"
						@click="selectQuickOption(option)">
						{{ option }}
					</button>
				</div>
			</div>

			<!-- 搜索结果区域 -->
			<!-- <div v-if="searchResults.length > 0" class="mt-6 md:mt-8">
				<div class="text-xs md:text-sm text-gray-500 mb-2">搜索结果</div>
				<div class="space-y-2">
					<div v-for="(result, index) in searchResults" :key="index" class="p-2 md:p-3 hover:bg-gray-50 cursor-pointer transition-colors">
						<div class="font-medium text-sm md:text-base text-gray-700">{{ result.title }}</div>
						<div class="text-xs md:text-sm text-gray-500">{{ result.description }}</div>
					</div>
				</div>
			</div> -->

			<!-- 无搜索结果时显示 -->
			<!-- <div v-else-if="hasSearched" class="mt-6 md:mt-8 text-center text-sm md:text-base text-gray-500">未找到相关结果</div> -->
		</div>
	</BaseModal>
</template>

<script setup>
import { ref, computed } from "vue";
import BaseModal from "./BaseModal.vue";

const props = defineProps({
	modelValue: {
		type: Boolean,
		required: true,
	},
});

const emit = defineEmits(["update:modelValue"]);

const isOpen = computed({
	get: () => props.modelValue,
	set: (value) => emit("update:modelValue", value),
});

// 检测是否为移动端
const isMobile = computed(() => {
	return window.innerWidth < 768;
});

const searchQuery = ref("");
const searchResults = ref([]);
const hasSearched = ref(false);

const quickOptions = ["Recycle My Device", "Data Service", "About Us", "News"];

const handleSearch = () => {
	if (!searchQuery.value.trim()) return;

	hasSearched.value = true;
};

const selectQuickOption = (option) => {
	searchQuery.value = option;
	handleSearch();
};

const closeModal = () => {
	isOpen.value = false;
};
</script>
