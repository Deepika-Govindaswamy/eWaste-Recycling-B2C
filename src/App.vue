<template>
	<div class="min-h-screen flex flex-col">
		<TheHeader v-if="!$route.meta.hideHeader" />

		<router-view></router-view>
		<TheFooter v-if="!$route.meta.hideFooter" />
		<Toast />
		<GlobalLoading />
	</div>
</template>

<script setup>
import { onMounted } from 'vue';
import TheHeader from "./components/TheHeader.vue";
import TheFooter from "./components/TheFooter.vue";
import Toast from "primevue/toast";
import GlobalLoading from "./components/GlobalLoading.vue";
import { resetLoading } from './utils/loading';
import { useRoute } from 'vue-router';

const $route = useRoute();

// 确保在组件挂载时重置加载状态
onMounted(() => {
	resetLoading();
});
</script>

<style>
.p-toast {
	z-index: 9999 !important;
}

.p-toast-top-right,
.p-toast-top-left,
.p-toast-top-center {
	z-index: 9999 !important;
}

.p-toast-bottom-right,
.p-toast-bottom-left,
.p-toast-bottom-center {
	z-index: 9999 !important;
}
</style>
