<template>
	<div class="recycle-now-container">
		<!-- Breadcrumb navigation -->
		<div class="breadcrumb bg-white py-3 px-4 mb-4">
			<div class="container mx-auto flex items-center text-sm">
				<router-link to="/" class="text-[#0B7373] hover:text-teal-700">Home</router-link>
				<span class="mx-2 text-gray-500">></span>
				<span class="text-gray-700">Recycle Now</span>
			</div>
		</div>

		<!-- Devices icon section - Teal background -->
		<div class="py-8 px-4 mb-4">
			<div class="container mx-auto flex justify-center items-center">
				<img src="/images/recycle-now/u978.png" alt="Electronic devices" class="w-full" />
			</div>
		</div>

		<!-- Data handling option -->
		<div class="container mx-auto px-4 mb-8">
			<div class="flex items-start mb-4">
				<img src="/images/recycle-now/tip.png" class="w-8 h-8 mr-3" />
				<div>
					
					<p class="font-bold text-lg mb-1">Before recycling, would you like us to <a href="/data-service" class="text-[#0B7373]">handle your data</a> first?</p>
					<p class="text-gray-600">We offer professional data management services, including data wiping and retrieving.</p>
				</div>
			</div>

			<hr />

			<!-- Device type selection -->
			<div class="mb-8 mt-8">
				<p class="font-bold text-lg mb-4">Which of the following four options do you think your device meets?</p>
				<div class="grid grid-cols-2 md:grid-cols-4 gap-4">
					<div class="flex items-center">
						<input type="checkbox" id="recycle" :checked="selectedType === 'recycle'" @change="selectType('recycle')" class="mr-2 h-5 w-5" />
						<label for="recycle">Recycle</label>
					</div>
					<div class="flex items-center">
						<input type="checkbox" id="current" :checked="selectedType === 'current'" @change="selectType('current')" class="mr-2 h-5 w-5" />
						<label for="current">Current</label>
					</div>
					<div class="flex items-center">
						<input type="checkbox" id="rare" :checked="selectedType === 'rare'" @change="selectType('rare')" class="mr-2 h-5 w-5" />
						<label for="rare">Rare</label>
					</div>
					<div class="flex items-center">
						<input type="checkbox" id="unknown" :checked="selectedType === 'unknown'" @change="selectType('unknown')" class="mr-2 h-5 w-5" />
						<label for="unknown">Unknown</label>
					</div>
				</div>
			</div>

			<!-- Continue button -->
			<button @click="handleContinue" class="bg-teal-400 text-white px-8 py-2 rounded-md hover:bg-[#81D8D0] text-lg transition-colors" :disabled="!selectedType">Continue</button>

			<!-- Type explanation -->
			<div class="mt-10 border-l-4 border-teal-400 pl-4 py-2">
				<p class="flex items-center mb-2">
					<img src="/images/recycle-now/question.png" class="w-6 h-6 mr-3" />
					<span class="font-bold font-comic">Confused about the type?</span>
				</p>
				<div class="text-sm text-gray-700 space-y-4">
					<p class="font-comic-none">
						<strong>Recycle:</strong>Clearly know your device's model, name, features, etc. Your device is a second-hand product with a certain degree of usage marks and wear (e.g.
						second-hand smartphones, laptops, hard drives, etc., that were mass-produced in previous years and widely circulated in the market).
					</p>
					<p class="font-comic-none">
						<strong>Current:</strong> Your device is brand new or a product released within the past one to two years, with little to no usage or only minor signs of use, minimal
						wear, and a short usage period (e.g. a brand-new iPhone 16 Pro Max, or a laptop that is still under warranty with little to no damage.).
					</p>
					<p class="font-comic-none">
						<strong>Rare:</strong> Your device is a rare product on the market or has special significance, valuable markings, etc., possessing a certain level of collectible value
						and asset retention (e.g. the first-generation iPhone, devices made or decorated with rare metals or gemstones, etc.).
					</p>
					<p class="font-comic-none">
						<strong>Unknown:</strong> Your device does not fit any of the above descriptions, or you have no knowledge of its purpose, name, features, etc.
					</p>
				</div>
			</div>
		</div>
	</div>
</template>

<script setup>
import { ref, inject } from "vue";
import { useRouter } from "vue-router";
import { useToast } from "primevue/usetoast";

const userStore = inject("userStore");

const router = useRouter();
const selectedType = ref("");
const toast = useToast();

// 选择类型的函数
const selectType = (type) => {
	// 如果点击已选中的选项，则取消选择
	if (selectedType.value === type) {
		selectedType.value = "";
	} else {
		// 否则选择新的选项
		selectedType.value = type;
	}
};

// 处理继续按钮点击
const handleContinue = () => {
	if (!selectedType.value) {
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Please select a type",
			life: 3000,
		});
		return;
	}

	// 如果没登录，提示登录
	const user = userStore.getUser();
	if (!user || !user.userId) {
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Please login to continue",
			life: 3000,
		});
		return;
	}

	// 根据选择的类型跳转到不同页面
	switch (selectedType.value) {
		case "recycle":
			router.push("/recycle/recycle");
			break;
		case "unknown":
			router.push("/recycle/unknown");
			break;
		case "rare":
			router.push("/recycle/rare");
			break;
		case "current":
			router.push("/recycle/recycle");
			// router.push("/recycle/current");
			break;
		default:
			break;
	}
};
</script>

<style scoped>
/* 自定义单选框样式，使其保持方形 */
input[type="radio"] {
	appearance: none;
	-webkit-appearance: none;
	-moz-appearance: none;
	width: 20px;
	height: 20px;
	border: 2px solid #ccc;
	background-color: white;
	cursor: pointer;
}

input[type="radio"]:checked {
	background-color: #81d8d0;
	border-color: #81d8d0;
	position: relative;
}

input[type="radio"]:checked::after {
	content: "";
	position: absolute;
	top: 50%;
	left: 50%;
	transform: translate(-50%, -50%);
	width: 10px;
	height: 10px;
	background-color: white;
}
</style>
