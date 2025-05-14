<!-- Base Modal Component -->
<template>
    <Teleport to="body">
        <Transition name="modal">
            <div v-if="modelValue" class="fixed inset-0 z-50 overflow-y-auto" @click="closeOnBackdrop ? closeModal : null">
                <div class="flex min-h-screen items-center justify-center w-screen">
                    <!-- Backdrop -->
                    <div class="fixed inset-0 bg-black/50 transition-opacity"></div>

                    <!-- Modal Content -->
                    <div class="relative transform overflow-hidden bg-white shadow-xl transition-all" :class="[width === 'default' ? '' : width, customClass]" @click.stop>
                        <!-- Close Button -->
                        <button v-if="showClose" class="absolute right-4 top-4 text-custom-teal hover:text-custom-teal-dark" @click="closeModal">
                            <svg class="h-6 w-6" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" />
                            </svg>
                        </button>

                        <!-- Modal Content Slot -->
                        <slot></slot>
                    </div>
                </div>
            </div>
        </Transition>
    </Teleport>
</template>

<script setup>
const props = defineProps({
    modelValue: {
        type: Boolean,
        required: true,
    },
    width: {
        type: String,
        default: "default",
    },
    showClose: {
        type: Boolean,
        default: true,
    },
    customClass: {
        type: String,
        default: "w-[90%] lg:max-w-md",
    },
    closeOnBackdrop: {
        type: Boolean,
        default: false,
    }
});

const emit = defineEmits(["update:modelValue"]);

const closeModal = () => {
    emit("update:modelValue", false);
};
</script>

<style scoped>
.modal-enter-from,
.modal-leave-to {
    opacity: 0;
    transform: scale(0.95);
}

.modal-enter-to,
.modal-leave-from {
    opacity: 1;
    transform: scale(1);
}
</style>
