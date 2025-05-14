<template>
	<div class="bg-[url('/images/bg/background5.png')] bg-center bg-cover bg-no-repeat">
		<div class="container mx-auto py-12 px-4">
			<div class="py-3 mb-4">
				<div class="container mx-auto flex items-center text-sm">
					<router-link to="/" class="text-[#0B7373] hover:text-teal-700">Home</router-link>
					<span class="mx-2 text-gray-500">></span>
					<router-link to="/recycle-now" class="text-[#0B7373] hover:text-teal-700">Recycle Now</router-link>
					<span class="mx-2 text-gray-500">></span>
					<span class="text-gray-700">Unknown</span>
				</div>
			</div>

			<div class="mb-8">
				<h2 class="text-xl font-bold mb-4">You have confirmed that your device belongs to the <span class="text-[#0B7373]">Unknown</span>.</h2>
				<p class="text-gray-700 mb-6">
					<strong class="text-[#0B7373]">Unknown:</strong> Your device does not fit any of the above descriptions, or you have no knowledge of its purpose, name, features, etc.
				</p>
				<hr class="my-6" />
			</div>

			<div>
				<h2 class="text-xl font-bold mb-4">Help us with finishing the below survey to estimate the value of your device.</h2>
				<p class="text-sm text-gray-500 mb-6">" <span class="text-[#0B7373]">*</span> " indicates required fields</p>

				<form
					class="space-y-6"
					@submit.prevent="handleSubmit"
					id="unknownDeviceForm"
					ref="formEl"
					action="/api/unknown-device/upload-local"
					method="post"
					enctype="multipart/form-data">
					<input
						type="hidden"
						name="data"
						:value="
							JSON.stringify({
								description: formData.description || '',
								deviceClassification: 'unknown',
								userId: userId.value,
								imageUrls: uploadedFileUrls.value,
							})
						" />

					<div>
						<label class="block text-gray-700 mb-2 text-2xl font-bold">Short Brief <span class="text-[#0B7373]">*</span></label>
						<textarea
							v-model="formData.description"
							class="w-full p-2 border border-gray-300 rounded h-32"
							placeholder="Describe anything else not included above of your device or enter 'Unknown'."
							required></textarea>
					</div>

					<div>
						<label class="block text-gray-700 mb-2 text-2xl font-bold">Device pictures <span class="text-[#0B7373]">*</span></label>
						<div class="flex flex-wrap gap-4">
							<div v-for="(file, index) in uploadedFiles" :key="index" class="w-32 h-32 border border-gray-300 rounded-md relative bg-white p-1 shadow-sm">
								<img :src="filePreviewUrls[index]" alt="Uploaded preview" class="w-full h-full object-cover rounded-md" />
								<div v-if="uploadedFileUrls[index]" class="absolute -top-2 -left-2 bg-green-500 rounded-full p-1 shadow-md">
									<svg xmlns="http://www.w3.org/2000/svg" class="h-4 w-4 text-white" viewBox="0 0 20 20" fill="currentColor">
										<path
											fill-rule="evenodd"
											d="M16.707 5.293a1 1 0 010 1.414l-8 8a1 1 0 01-1.414 0l-4-4a1 1 0 011.414-1.414L8 12.586l7.293-7.293a1 1 0 011.414 0z"
											clip-rule="evenodd" />
									</svg>
								</div>
								<button type="button" @click="removeImage(index)" class="absolute -top-2 -right-2 bg-white rounded-full p-1 shadow-md hover:bg-gray-100 transition-colors">
									<svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5 text-gray-500" viewBox="0 0 20 20" fill="currentColor">
										<path
											fill-rule="evenodd"
											d="M4.293 4.293a1 1 0 011.414 0L10 8.586l4.293-4.293a1 1 0 111.414 1.414L11.414 10l4.293 4.293a1 1 0 01-1.414 1.414L10 11.414l-4.293 4.293a1 1 0 01-1.414-1.414L8.586 10 4.293 5.707a1 1 0 010-1.414z"
											clip-rule="evenodd" />
									</svg>
								</button>
							</div>

							<label
								v-if="uploadedFiles.length < 5 && !isUploading"
								class="w-32 h-32 border-2 rounded-md flex items-center justify-center bg-white/80 hover:bg-white transition-colors cursor-pointer">
								<input type="file" accept="image/*" class="hidden" @change="handleFileUpload" multiple name="images" />
								<div class="flex flex-col items-center">
									<div class="w-10 h-10 rounded-full bg-[#81D8D0] flex items-center justify-center mb-2">
										<svg xmlns="http://www.w3.org/2000/svg" class="h-6 w-6 text-white" fill="none" viewBox="0 0 24 24" stroke="currentColor">
											<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4v16m8-8H4" />
										</svg>
									</div>
								</div>
							</label>
							<div v-if="isUploading" class="w-32 h-32 border-2 border-dashed rounded-md flex items-center justify-center bg-white/80">
								<div class="flex flex-col items-center">
									<div class="w-10 h-10 flex items-center justify-center mb-2">
										<div class="w-8 h-8 border-4 border-t-transparent border-[#81D8D0] rounded-full animate-spin"></div>
									</div>
									<span class="text-sm text-gray-500">Uploading...</span>
								</div>
							</div>
						</div>
						<p v-if="fileError" class="text-red-500 text-sm mt-2">{{ fileError }}</p>
						<p class="text-sm text-gray-500 mt-2">Upload up to 5 images (max 5MB each)</p>
					</div>

					<div class="flex pt-4 gap-8">
						<button
							type="button"
							class="bg-gray-500 hover:bg-gray-600 text-white px-28 py-2 shadow-lg shadow-[#aaaaaa] rounded-md transition-colors duration-300 flex items-center"
							@click="goBack">
							Cancel
						</button>
						<button
							type="submit"
							class="bg-[#81D8D0] hover:bg-[#6ecbc3] shadow-lg shadow-[#6ecbc3] text-white px-28 py-2 rounded-md transition-colors duration-300 flex items-center justify-center"
							:disabled="isSubmitting || isUploading || uploadedFiles.length === 0">
							<span v-if="isSubmitting" class="inline-block w-4 h-4 border-2 border-t-transparent border-white rounded-full animate-spin mr-2"></span>
							{{ isSubmitting ? "Submitting..." : "Next" }}
						</button>
					</div>
				</form>
			</div>
		</div>
	</div>
</template>

<script setup>
import { ref, inject, computed } from "vue";
import { useRouter } from "vue-router";
import { useToast } from "primevue/usetoast";
import { post } from "@/utils/request";
import { uploadUnknownDeviceJSON } from "@/api";
import { withLoading } from "@/utils/loading";

const router = useRouter();
const toast = useToast();
const userStore = inject("userStore");
const fileError = ref("");
const formEl = ref(null);
const isSubmitting = ref(false);
const isUploading = ref(false);

const user = userStore.getUser();
const userId = computed(() => user?.userId || "");

const formData = {
	description: "",
	deviceClassification: "unknown",
};

const uploadedFiles = ref([]);
const filePreviewUrls = ref([]);
const uploadedFileUrls = ref([]);

const uploadFileToServer = async (file) => {
	const formData = new FormData();
	formData.append("file", file);

	try {
		const response = await post("/file/upload", formData, {
			headers: {
				"Content-Type": "multipart/form-data",
			},
		});
		return response;
	} catch (error) {
		console.error("Failed to upload file:", error);
		throw error;
	}
};

const handleFileUpload = async (event) => {
	const files = event.target.files;
	if (!files || files.length === 0) return;

	fileError.value = "";
	isUploading.value = true;

	try {
		for (let i = 0; i < files.length; i++) {
			// 检查文件总数限制
			if (uploadedFiles.value.length >= 5) {
				fileError.value = "Maximum 5 images allowed";
				break;
			}

			const file = files[i];

			// 检查文件类型
			if (!file.type.startsWith("image/")) {
				fileError.value = "Only image files are allowed";
				continue;
			}

			// 检查文件大小（5MB限制）
			if (file.size > 5 * 1024 * 1024) {
				fileError.value = "Image size should be less than 5MB";
				continue;
			}

			// 创建预览URL
			const reader = new FileReader();
			reader.onload = (e) => {
				filePreviewUrls.value.push(e.target.result);
			};
			reader.readAsDataURL(file);

			// 上传文件到服务器
			try {
				const fileUrl = await uploadFileToServer(file);
				uploadedFiles.value.push(file);
				uploadedFileUrls.value.push(fileUrl);

				// 显示成功提示
				toast.add({
					severity: "success",
					summary: "Success",
					detail: `Image ${i + 1} uploaded successfully`,
					life: 2000,
				});
			} catch (error) {
				toast.add({
					severity: "error",
					summary: "Error",
					detail: `Failed to upload image ${i + 1}`,
					life: 3000,
				});
			}
		}
	} catch (error) {
		console.error("File upload error:", error);
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "An error occurred during file upload",
			life: 3000,
		});
	} finally {
		isUploading.value = false;
		// 清空input，允许再次选择相同文件
		event.target.value = "";
	}
};

const removeImage = (index) => {
	uploadedFiles.value.splice(index, 1);
	filePreviewUrls.value.splice(index, 1);
	uploadedFileUrls.value.splice(index, 1);
	fileError.value = "";
};

const handleSubmit = async (event) => {
	if (!formData.description || formData.description.trim() === "") {
		toast.add({
			severity: "warn",
			summary: "Warning",
			detail: "Please provide a description of your device",
			life: 3000,
		});
		return;
	}
	if (uploadedFiles.value.length === 0) {
		toast.add({
			severity: "warn",
			summary: "Warning",
			detail: "Please upload at least one image of your device",
			life: 3000,
		});
		return;
	}

	if (!user || !userId.value) {
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Please login first",
			life: 3000,
		});
		return;
	}

	if (isSubmitting.value) {
		return;
	}

	isSubmitting.value = true;

	try {
		const submitData = {
			description: formData.description || "",
			deviceClassification: "unknown",
			imageUrls: uploadedFileUrls.value,
			userId: userId.value,
		};

		await withLoading(async () => {
			const response = await uploadUnknownDeviceJSON(userId.value, submitData);
			console.log("Unknown device uploaded successfully:", response);
			return response;
		}, "submit...");
		localStorage.setItem("unknownDeviceData", JSON.stringify(submitData));


		toast.add({
			severity: "success",
			summary: "Success",
			detail: "Your device information has been submitted successfully",
			life: 3000,
		});

		router.push("/recycle/unknown-confirm");
	} catch (error) {
		console.error("Failed to process data:", error);

		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Failed to process your device information. Please try again.",
			life: 3000,
		});
	} finally {
		isSubmitting.value = false;
	}
};

const goBack = () => {
	router.go(-1);
};
</script>
