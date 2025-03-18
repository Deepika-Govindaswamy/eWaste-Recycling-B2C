<template>
    <div v-if="isOpen" class="fixed inset-0 flex items-center justify-center z-50">
        <!-- Overlay -->
        <div class="absolute inset-0 bg-black bg-opacity-50" @click="closeModal"></div>

        <!-- Modal -->
        <div class="bg-gray-100 p-6 md:p-8 rounded-lg w-[90%] md:w-[600px] max-h-[90vh] overflow-y-auto relative z-10">
            <!-- Close button -->
            <button @click="closeModal" class="absolute right-4 top-4 text-gray-500 hover:text-gray-700">
                X
            </button>

            <h2 class="text-2xl font-semibold mb-6">A few steps to estimate the value of your ewaste...</h2>

            <form @submit.prevent="handleSubmit" class="space-y-6">
                <!-- Type of ewaste -->
                <div>
                    <label class="block text-gray-700 mb-2">1. Type of your ewaste.</label>
                    <div class="flex md:space-x-4 flex-wrap md:flex-nowrap gap-4 md:gap-0">
                        <label class="flex items-center space-x-2">
                            <input type="radio" v-model="form.type" value="current" class="form-radio">
                            <span>Current</span>
                        </label>
                        <label class="flex items-center space-x-2">
                            <input type="radio" v-model="form.type" value="recycle" class="form-radio">
                            <span>Recycle</span>
                        </label>
                        <label class="flex items-center space-x-2">
                            <input type="radio" v-model="form.type" value="rare" class="form-radio">
                            <span>Rare</span>
                        </label>
                        <label class="flex items-center space-x-2">
                            <input type="radio" v-model="form.type" value="unknown" class="form-radio">
                            <span>Unknown</span>
                        </label>
                    </div>
                    <a href="#" class="text-blue-500 text-sm hover:underline">Confuse about the type?</a>
                </div>

                <!-- Categories -->
                <div>
                    <label class="block text-gray-700 mb-2">2. General categories of your device.</label>
                    <div class="flex md:space-x-4 flex-wrap md:flex-nowrap gap-4 md:gap-0">
                        <label class="flex items-center space-x-2">
                            <input type="checkbox" v-model="form.categories" value="phones" class="form-checkbox">
                            <span>Phones</span>
                        </label>
                        <label class="flex items-center space-x-2">
                            <input type="checkbox" v-model="form.categories" value="computing" class="form-checkbox">
                            <span>Computing</span>
                        </label>
                        <label class="flex items-center space-x-2">
                            <input type="checkbox" v-model="form.categories" value="electronic" class="form-checkbox">
                            <span>Electronic</span>
                        </label>
                        <label class="flex items-center space-x-2">
                            <input type="checkbox" v-model="form.categories" value="daily" class="form-checkbox">
                            <span>Daily Used</span>
                        </label>
                    </div>
                </div>

                <!-- Device Name -->
                <div>
                    <label class="block text-gray-700 mb-2">3. Write official name of your device (e.g.iPhone 16 pro max).</label>
                    <input 
                        type="text" 
                        v-model="form.deviceName"
                        class="w-full px-4 py-2 rounded-md border border-gray-300 focus:outline-none focus:border-blue-500"
                    >
                </div>

                <!-- Features -->
                <div>
                    <label class="block text-gray-700 mb-2">4. Write Some specific features of your device.</label>
                    <textarea 
                        v-model="form.features"
                        rows="3"
                        class="w-full px-4 py-2 rounded-md border border-gray-300 focus:outline-none focus:border-blue-500"
                    ></textarea>
                </div>

                <!-- File Upload -->
                <div>
                    <label class="block text-gray-700 mb-2">5. Upload files of your device.(Brief,pictures and so on)</label>
                    <div class="border-2 border-dashed border-gray-300 rounded-lg p-4 text-center">
                        <input 
                            type="file" 
                            @change="handleFileUpload" 
                            multiple 
                            class="hidden" 
                            ref="fileInput"
                        >
                        <button 
                            type="button"
                            @click="$refs.fileInput.click()"
                            class="px-4 py-2 bg-white border border-gray-300 rounded-md hover:bg-gray-50"
                        >
                            Upload
                        </button>
                        <p class="text-sm text-gray-500 mt-2">(Can be deleted after uploading)</p>
                    </div>
                </div>

                <!-- Buttons -->
                <div class="flex space-x-4">
                    <button 
                        type="submit"
                        class="px-6 py-2 bg-blue-500 text-white rounded-md hover:bg-blue-600"
                    >
                        Submit
                    </button>
                    <button 
                        type="button"
                        @click="resetForm"
                        class="px-6 py-2 bg-gray-500 text-white rounded-md hover:bg-gray-600"
                    >
                        Reset
                    </button>
                </div>
            </form>
        </div>
    </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue';

const props = defineProps<{
    isOpen: boolean;
}>();

const emit = defineEmits(['close']);

const fileInput = ref<HTMLInputElement | null>(null);

const form = reactive({
    type: '',
    categories: [] as string[],
    deviceName: '',
    features: '',
    files: [] as File[]
});

const closeModal = () => {
    emit('close');
};

const handleFileUpload = (event: Event) => {
    const input = event.target as HTMLInputElement;
    if (input.files) {
        form.files = Array.from(input.files);
    }
};

const resetForm = () => {
    form.type = '';
    form.categories = [];
    form.deviceName = '';
    form.features = '';
    form.files = [];
};

const handleSubmit = () => {
    console.log('Form submitted:', form);
    // Handle form submission here
    closeModal();
};
</script> 