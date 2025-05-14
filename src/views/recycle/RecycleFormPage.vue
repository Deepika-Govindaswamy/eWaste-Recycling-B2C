<template>
    <div class="bg-[url('/images/bg/recyle-now-bg.png')] bg-cover bg-center">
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
					<strong class="text-[#0B7373]">Recycle:</strong> Clearly know your device's model, name, features, etc. Your device is a second-hand product with a certain degree of
					usage marks and wear (e.g. second-hand smartphones, laptops, hard drives, etc., that were mass-produced in previous years and widely circulated in the market).
                </p>
                <hr class="my-6" />
            </div>

            <!-- 表单 -->
            <div>
                <h2 class="text-xl font-bold mb-4">Help us with finishing the below survey to estimate the value of your device.</h2>
                <p class="text-sm text-gray-500 mb-6">" <span class="text-[#0B7373]">*</span> " indicates required fields</p>

                <form class="space-y-6" @submit.prevent="handleSubmit">
                    <!-- 设备类型 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Device Type <span class="text-red-500">*</span></label>
						<select v-model="formData.type" class="w-full p-2 border border-gray-300 rounded" required @change="onTypeChange">
                            <option value="">Select Device Type</option>
							<option v-for="type in deviceTypes" :key="type" :value="type">{{ type }}</option>
                        </select>
						<div v-if="isLoading.type" class="text-sm text-gray-500 mt-1">Loading...</div>
                    </div>

                    <!-- 品牌 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Brand <span class="text-red-500">*</span></label>
						<select v-model="formData.brand" class="w-full p-2 border border-gray-300 rounded" required @change="onBrandChange" :disabled="!formData.type || isLoading.brand">
                            <option value="">Select Brand</option>
							<option v-for="brand in deviceBrands" :key="brand" :value="brand">{{ brand }}</option>
                        </select>
						<div v-if="isLoading.brand" class="text-sm text-gray-500 mt-1">Loading...</div>
                    </div>

                    <!-- 名称 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Name <span class="text-red-500">*</span></label>
						<select v-model="formData.name" class="w-full p-2 border border-gray-300 rounded" required @change="onNameChange" :disabled="!formData.brand || isLoading.name">
							<option value="">Select Name</option>
							<option v-for="name in deviceNames" :key="name" :value="name">{{ name }}</option>
						</select>
						<div v-if="isLoading.name" class="text-sm text-gray-500 mt-1">Loading...</div>
                    </div>

                    <!-- 颜色 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Color <span class="text-red-500">*</span></label>
						<select v-model="formData.color" class="w-full p-2 border border-gray-300 rounded" required @change="onColorChange" :disabled="!formData.name || isLoading.color">
                            <option value="">Select Color</option>
							<option v-for="color in deviceColors" :key="color" :value="color">{{ color }}</option>
                        </select>
						<div v-if="isLoading.color" class="text-sm text-gray-500 mt-1">Loading...</div>
                    </div>

                    <!-- 存储 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Storage <span class="text-red-500">*</span></label>
						<select v-model="formData.storage" class="w-full p-2 border border-gray-300 rounded" required @change="updatePrice" :disabled="!formData.color || isLoading.storage">
                            <option value="">Select Storage</option>
							<option v-for="storage in deviceStorages" :key="storage" :value="storage">{{ storage }}</option>
                        </select>
						<div v-if="isLoading.storage" class="text-sm text-gray-500 mt-1">Loading...</div>
                    </div>

                    <!-- 等级 -->
                    <div>
                        <label class="block text-gray-700 font-medium mb-2">Grade <span class="text-red-500">*</span></label>
						<select v-model="formData.grade" class="w-full p-2 border border-gray-300 rounded" required @change="updatePrice">
                            <option value="">Select Grade</option>
							<option value="A">A (Brand New - Mint condition, no signs of use)</option>
							<option value="B">B (Like New - Excellent condition, minimal wear)</option>
							<option value="C">C (Good - Good condition, some signs of use)</option>
							<option value="D">D (Fair - Fair condition, visible wear)</option>
                        </select>
                    </div>

					<!-- 估算价格 -->
                    <div>
						<label class="block text-gray-700 font-medium mb-2">Estimated Price</label>
						<div class="flex items-center">
							<span class="text-xl font-bold text-[#0B7373]">£{{ calculatedPrice }}</span>
							<div v-if="isLoading.price" class="ml-2">
								<span class="w-4 h-4 border-2 border-t-transparent border-[#0B7373] rounded-full animate-spin inline-block"></span>
								<span class="text-sm text-gray-500">Calculating...</span>
							</div>
						</div>
                    </div>

                    <!-- 按钮 -->
                    <div class="flex pt-4 gap-8">
                        <button
                            type="button"
                            class="bg-gray-500 hover:bg-gray-600 text-white px-28 py-2 shadow-lg shadow-[#aaaaaa] rounded-md transition-colors duration-300 flex items-center"
							@click="handleCancel">
                            Cancel
                        </button>
                        <button
                            type="submit"
                            class="bg-[#81D8D0] hover:bg-[#6ecbc3] shadow-lg shadow-[#6ecbc3] text-white px-28 py-2 rounded-md transition-colors duration-300 flex items-center"
							:disabled="isSubmitting || isLoading.price">
                            <span v-if="isSubmitting" class="w-4 h-4 border-2 border-t-transparent border-white rounded-full animate-spin mr-2"></span>
							{{ isSubmitting ? "Submitting..." : "Next" }}
                        </button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</template>

<script setup>
import { ref, inject, onMounted, watch } from "vue";
import { useRouter } from "vue-router";
import { useToast } from "primevue/usetoast";
import { 
	getDeviceTypes, 
	getDeviceBrands, 
	getDeviceNames, 
	getDeviceColors, 
	getDeviceStorages, 
	calculateRecyclePrice,
	saveRecycleDevice,
	confirmRecycleOrder,
	generateDeviceQrCode 
} from "@/api";

const router = useRouter();
const toast = useToast();
const userStore = inject("userStore");
const isSubmitting = ref(false);
const calculatedPrice = ref(0);

// 数据列表
const deviceTypes = ref([]);
const deviceBrands = ref([]);
const deviceNames = ref([]);
const deviceColors = ref([]);
const deviceStorages = ref([]);

// 加载状态
const isLoading = ref({
	type: false,
	brand: false,
	name: false,
	color: false,
	storage: false,
	price: false
});

const formData = ref({
	type: "",
	brand: "",
	name: "",
	color: "",
	storage: "",
	grade: "",
	suggestedPrice: "",
});

// 初始化加载设备类型
const loadDeviceTypes = async () => {
	try {
		isLoading.value.type = true;
		const response = await getDeviceTypes();
		deviceTypes.value = response;
	} catch (error) {
		console.error("Failed to load device types:", error);
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Failed to load device types",
			life: 3000,
		});
	} finally {
		isLoading.value.type = false;
	}
};

// 设备类型改变时加载品牌
const onTypeChange = async () => {
	formData.value.brand = "";
	formData.value.name = "";
	formData.value.color = "";
	formData.value.storage = "";
	formData.value.grade = "";
	deviceBrands.value = [];
	deviceNames.value = [];
	deviceColors.value = [];
	deviceStorages.value = [];
	calculatedPrice.value = 0;
	
	if (!formData.value.type) return;
	
	try {
		isLoading.value.brand = true;
		const response = await getDeviceBrands(formData.value.type);
		deviceBrands.value = response;
	} catch (error) {
		console.error("Failed to load device brands:", error);
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Failed to load device brands",
			life: 3000,
		});
	} finally {
		isLoading.value.brand = false;
	}
};

// 品牌改变时加载设备名称
const onBrandChange = async () => {
	formData.value.name = "";
	formData.value.color = "";
	formData.value.storage = "";
	formData.value.grade = "";
	deviceNames.value = [];
	deviceColors.value = [];
	deviceStorages.value = [];
	calculatedPrice.value = 0;
	
	if (!formData.value.type || !formData.value.brand) return;
	
	try {
		isLoading.value.name = true;
		const response = await getDeviceNames(formData.value.type, formData.value.brand);
		deviceNames.value = response;
	} catch (error) {
		console.error("Failed to load device names:", error);
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Failed to load device names",
			life: 3000,
		});
	} finally {
		isLoading.value.name = false;
	}
};

// 设备名称改变时加载颜色
const onNameChange = async () => {
	formData.value.color = "";
	formData.value.storage = "";
	formData.value.grade = "";
	deviceColors.value = [];
	deviceStorages.value = [];
	calculatedPrice.value = 0;
	
	if (!formData.value.type || !formData.value.brand || !formData.value.name) return;
	
	try {
		isLoading.value.color = true;
		const response = await getDeviceColors(formData.value.type, formData.value.brand, formData.value.name);
		deviceColors.value = response;
	} catch (error) {
		console.error("Failed to load device colors:", error);
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Failed to load device colors",
			life: 3000,
		});
	} finally {
		isLoading.value.color = false;
	}
};

// 颜色改变时加载存储选项
const onColorChange = async () => {
	formData.value.storage = "";
	formData.value.grade = "";
	deviceStorages.value = [];
	calculatedPrice.value = 0;
	
	if (!formData.value.type || !formData.value.brand || !formData.value.name || !formData.value.color) return;
	
	try {
		isLoading.value.storage = true;
		const response = await getDeviceStorages(formData.value.type, formData.value.brand, formData.value.name, formData.value.color);
		deviceStorages.value = response;
	} catch (error) {
		console.error("Failed to load device storages:", error);
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Failed to load device storages",
			life: 3000,
		}); 
	} finally {
		isLoading.value.storage = false;
	}
};

// 计算价格
const updatePrice = async () => {
	// 确保所有必填字段都已填写
	if (
		!formData.value.type || 
		!formData.value.brand || 
		!formData.value.name || 
		!formData.value.color || 
		!formData.value.storage || 
		!formData.value.grade
	) {
		return;
	}
	
	try {
		isLoading.value.price = true;
		calculatedPrice.value = 0;
		
		const price = await calculateRecyclePrice(
			formData.value.type,
			formData.value.brand,
			formData.value.name,
			formData.value.color,
			formData.value.storage,
			formData.value.grade
		);
		
		calculatedPrice.value = price;
		
		// 如果用户没有填写建议价格，则自动填入计算价格
		if (!formData.value.suggestedPrice) {
			formData.value.suggestedPrice = price;
		}
	} catch (error) {
		console.error("Failed to calculate price:", error);
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Failed to calculate device price",
			life: 3000,
		});
	} finally {
		isLoading.value.price = false;
	}
};

// 自动计算价格的监听器
watch(() => formData.value.grade, (newValue) => {
	if (newValue) {
		updatePrice();
	}
});

// 组件挂载时加载设备类型
onMounted(() => {
	loadDeviceTypes();
});

const handleSubmit = async () => {
    if (isSubmitting.value) return;
	
	// 如果价格未计算，先计算价格
	if (calculatedPrice.value === 0) {
		await updatePrice();
	}
    
    isSubmitting.value = true;
    
    try {
        const user = userStore.getUser();
        if (!user || !user.userId) {
            toast.add({
				severity: "error",
				summary: "Error",
				detail: "Please login to continue",
                life: 3000,
            });
			;
            return;
        }
        
        // 准备要保存的数据
        const deviceData = {
            userid: user.userId,
			classification: "recycle",
            type: formData.value.type,
            brand: formData.value.brand,
			name: formData.value.name,
            color: formData.value.color,
            storage: formData.value.storage,
            grade: formData.value.grade,
			suggestedPrice: calculatedPrice.value
        };
        
        // 将数据保存到localStorage，以便在确认页面使用
		localStorage.setItem("recycleDeviceData", JSON.stringify(deviceData));
        
        // 导航到确认页面
		router.push("/recycle/confirm");
    } catch (error) {
		console.error("Failed to process device information:", error);
        toast.add({
			severity: "error",
			summary: "Error",
			detail: error.message || "Failed to process device information",
            life: 3000,
        });
    } finally {
        isSubmitting.value = false;
    }
};

const handleCancel = () => {
	router.push("/recycle-now");
};
</script>

<style scoped>
select:disabled {
	background-color: #f3f4f6;
	cursor: not-allowed;
}
</style>
