<template>
	<BaseModal v-model="isOpen">
		<div class="py-4">
			<h2 class="text-center text-xl font-medium text-custom-teal mb-6 text-[#81D8D0]">CHOOSE COUNTRY & LANGUAGE</h2>
			<div class="border-t border-gray-100 px-2">
				<button
					v-for="country in countries"
					:key="country.code"
					class="w-full flex items-center px-4 py-4 hover:bg-gray-50 border-b border-gray-100 transition-colors"
					@click="selectCountry(country)">
					<img :src="country.flag" :alt="country.name" class="w-6 h-6" />
					<span class="ml-4 text-gray-400">{{ country.name }}</span>
				</button>
			</div>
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

const countries = [
	{
		code: "GB",
		name: "United Kingdom",
		flag: "/images/language.png",
	},
	{
		code: "CN",
		name: "China",
		flag: "/images/country/u745.png",
	},
	{
		code: "US",
		name: "United States",
		flag: "/images/country/u744.svg",
	},
	{
		code: "AU",
		name: "Australia",
		flag: "/images/country/u747.svg",
	},
	{
		code: "DE",
		name: "German",
		flag: "/images/country/u749.svg",
	},
	{
		code: "CA",
		name: "Canada",
		flag: "/images/country/u747.svg",
	},
	{
		code: "FR",
		name: "France",
		flag: "/images/country/u748.svg",
	},
];

const selectCountry = (country) => {
	console.log("Selected country:", country);
	// 这里可以添加选择国家后的逻辑
	isOpen.value = false;
};
</script>
