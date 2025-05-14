<template>
  <Teleport to="body">
    <Transition name="fade">
      <div v-if="shouldShow" class="fixed inset-0 z-[9999] flex items-center justify-center bg-black/50">
        <div class="bg-white rounded-lg shadow-lg p-6 max-w-md mx-auto text-center">
          <ProgressSpinner style="width:50px;height:50px" strokeWidth="4" class="mb-4 mx-auto" />
          <p v-if="loading.message" class="text-gray-700 font-medium">{{ loading.message }}</p>
        </div>
      </div>
    </Transition>
  </Teleport>
</template>

<script setup>
import { ref, onMounted, onUnmounted, watch, computed } from 'vue';
import { loading, LoadingService, resetLoading } from '../utils/loading';
import ProgressSpinner from 'primevue/progressspinner';

// 本地状态控制，初始为false
const initialized = ref(false);

// 计算属性，只有在初始化完成后且全局loading.isLoading为true时才显示
const shouldShow = computed(() => {
  return initialized.value && loading.isLoading.value;
});

// 确保组件挂载后再显示，避免初始加载闪烁
onMounted(() => {
  // 确保加载状态被重置
  resetLoading();
  
  // 延迟设置初始化完成标志，确保组件挂载后不立即显示
  setTimeout(() => {
    initialized.value = true;
    console.log('GlobalLoading initialized, loading state:', loading.isLoading.value);
  }, 500);
});

// 监听loading状态变化 - 用于调试
watch(() => loading.isLoading.value, (newVal) => {
  console.log('Loading state changed:', newVal);
});
</script>

<style scoped>
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}

:deep(.p-progress-spinner-circle) {
  stroke: #81D8D0 !important;
}
</style> 