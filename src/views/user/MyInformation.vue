<template>
	<div class="bg-white rounded-lg shadow-sm">
		<!-- 头像区域 -->
		<div class="flex justify-center pt-8 pb-6 relative">
			<div class="relative">
				<img :src="avatarUrl" alt="Avatar" class="w-32 h-32 rounded-full object-cover border-4 border-[#0B7373]" />
				<button @click="handleEditAvatar" class="absolute bottom-0 right-0 bg-white rounded-full p-2 shadow-md border border-gray-200">
					<span class="text-gray-600 text-sm font-medium">Edit</span>
				</button>
			</div>
		</div>

		<!-- 信息表格 -->
		<div class="px-8 pb-8">
			<table class="w-full border-separate border-spacing-y-4">
				<tbody>
					<tr>
						<td class="w-1/3 text-gray-600 font-medium">Name</td>
						<td class="w-2/3 text-gray-900">{{ userInfo.username || "" }}</td>
						<td class="w-24 text-right">
							<button @click="showEditModal('name')" class="text-[#0B7373] text-sm border border-[#0B7373] rounded px-3 py-1 hover:bg-[#0B7373] hover:text-white transition-colors">
								Change
							</button>
						</td>
					</tr>
					<tr>
						<td class="w-1/3 text-gray-600 font-medium">First Name</td>
						<td class="w-2/3 text-gray-900">{{ userInfo.firstName || "" }}</td>
						<td class="w-24 text-right">
							<button
								@click="showEditModal('firstName')"
								class="text-[#0B7373] text-sm border border-[#0B7373] rounded px-3 py-1 hover:bg-[#0B7373] hover:text-white transition-colors">
								Change
							</button>
						</td>
					</tr>
					<tr>
						<td class="w-1/3 text-gray-600 font-medium">Last Name</td>
						<td class="w-2/3 text-gray-900">{{ userInfo.lastName || "" }}</td>
						<td class="w-24 text-right">
							<button
								@click="showEditModal('lastName')"
								class="text-[#0B7373] text-sm border border-[#0B7373] rounded px-3 py-1 hover:bg-[#0B7373] hover:text-white transition-colors">
								Change
							</button>
						</td>
					</tr>
					<!-- <tr>
						<td class="w-1/3 text-gray-600 font-medium">Gender</td>
						<td class="w-2/3 text-gray-900">{{ userInfo.gender || '' }}</td>
						<td class="w-24 text-right">
							<button
								@click="showEditModal('gender')"
								class="text-[#0B7373] text-sm border border-[#0B7373] rounded px-3 py-1 hover:bg-[#0B7373] hover:text-white transition-colors">
								Change
							</button>
						</td>
					</tr> -->
					<!-- <tr>
						<td class="w-1/3 text-gray-600 font-medium">Birth Date</td>
						<td class="w-2/3 text-gray-900">{{ userInfo.birthDate || '' }}</td>
						<td class="w-24 text-right">
							<button
								@click="showEditModal('birthDate')"
								class="text-[#0B7373] text-sm border border-[#0B7373] rounded px-3 py-1 hover:bg-[#0B7373] hover:text-white transition-colors">
								Change
							</button>
						</td>
					</tr> -->
					<tr>
						<td class="w-1/3 text-gray-600 font-medium">Email</td>
						<td class="w-2/3 text-gray-900">{{ userInfo.email || "" }}</td>
						<td class="w-24 text-right">
							<button
								@click="showEditModal('email')"
								class="text-[#0B7373] text-sm border border-[#0B7373] rounded px-3 py-1 hover:bg-[#0B7373] hover:text-white transition-colors">
								Change
							</button>
						</td>
					</tr>
					<tr>
						<td class="w-1/3 text-gray-600 font-medium">Phone Number</td>
						<td class="w-2/3 text-gray-900">{{ userInfo.phone || "" }}</td>
						<td class="w-24 text-right">
							<button
								@click="showEditModal('phone')"
								class="text-[#0B7373] text-sm border border-[#0B7373] rounded px-3 py-1 hover:bg-[#0B7373] hover:text-white transition-colors">
								Change
							</button>
						</td>
					</tr>
					<tr>
						<td class="w-1/3 text-gray-600 font-medium">Account Number</td>
						<td class="w-2/3 text-gray-900">EW {{ userInfo.userId }}</td>
						<td class="w-24"></td>
					</tr>
					<tr>
						<td class="w-1/3 text-gray-600 font-medium">Password</td>
						<td class="w-2/3 text-gray-900">**********</td>
						<td class="w-24 text-right">
							<button
								@click="showEditModal('password')"
								class="text-[#0B7373] text-sm border border-[#0B7373] rounded px-3 py-1 hover:bg-[#0B7373] hover:text-white transition-colors">
								Change
							</button>
						</td>
					</tr>
				</tbody>
			</table>

			<!-- Upgrade 按钮 -->
			<div class="mt-8 text-center">
				<!-- <button
					@click="handleUpgrade"
					class="w-full md:w-auto md:px-8 py-2 bg-[#0B7373] text-white rounded-full text-lg font-medium hover:bg-[#096363] transition-colors shadow-lg">
					Upgrade
				</button> -->
				<button
					@click="handleLogout"
					class="ml-6 w-full md:w-auto md:px-8 py-2 bg-[#0B7373] text-white rounded-full text-lg font-medium hover:bg-[#096363] transition-colors shadow-lg">
					Logout
				</button>
			</div>
		</div>

		<!-- 编辑模态框 -->
		<BaseModal v-if="showModal" v-model="showModal">
			<div class="p-4 md:p-6 w-full md:w-[460px] max-w-[460px]">
				<h2 class="text-[#0B7373] text-xl md:text-2xl font-medium mb-6 md:mb-8 text-center">
					{{
						currentField === "password"
							? "Change Your Password"
							: currentField === "email"
							? "Change Your Email"
							: currentField === "phone"
							? "Change Your Phone Number"
							: currentField === "gender"
							? "Change Your Gender"
							: currentField === "name"
							? "Change Your Username"
							: currentField === "firstName"
							? "Change Your First Name"
							: currentField === "lastName"
							? "Change Your Last Name"
							: "Change Your Birth Date"
					}}
				</h2>

				<!-- 密码修改表单 -->
				<div v-if="currentField === 'password'" class="space-y-4 md:space-y-6">
					<!-- Email -->
					<div class="grid grid-cols-[80px_1fr] md:grid-cols-[100px_1fr] items-center">
						<label class="text-gray-600 text-sm md:text-base">Email:</label>
						<input
							type="text"
							v-model="editForm.email"
							class="w-full px-2 md:px-3 py-2 border border-gray-300 rounded bg-gray-50 text-sm md:text-base"
							placeholder="xxxxx@xxx.com" />
					</div>

					<!-- Old Password -->
					<div class="grid grid-cols-[80px_1fr] md:grid-cols-[100px_1fr] items-center">
						<label class="text-gray-600 text-sm md:text-base">Old:</label>
						<input type="password" v-model="editForm.oldPassword" class="w-full px-2 md:px-3 py-2 border border-gray-300 rounded text-sm md:text-base" placeholder="Old Password" />
					</div>

					<!-- New Password -->
					<div class="grid grid-cols-[80px_1fr] md:grid-cols-[100px_1fr] items-center">
						<label class="text-gray-600 text-sm md:text-base">New:</label>
						<input type="password" v-model="editForm.newPassword" class="w-full px-2 md:px-3 py-2 border border-gray-300 rounded text-sm md:text-base" placeholder="New Password" />
					</div>
				</div>

				<!-- 性别修改表单 -->
				<div v-else-if="currentField === 'gender'" class="flex flex-col md:flex-row gap-4 md:gap-8 justify-center items-center">
					<label class="inline-flex items-center">
						<input type="radio" v-model="editForm.newValue" value="Male" class="w-4 h-4 text-[#0B7373]" />
						<span class="ml-2 text-sm md:text-base">Male</span>
					</label>
					<label class="inline-flex items-center">
						<input type="radio" v-model="editForm.newValue" value="Female" class="w-4 h-4 text-[#0B7373]" />
						<span class="ml-2 text-sm md:text-base">Female</span>
					</label>
					<label class="inline-flex items-center">
						<input type="radio" v-model="editForm.newValue" value="Private" class="w-4 h-4 text-[#0B7373]" />
						<span class="ml-2 text-sm md:text-base">Private</span>
					</label>
				</div>

				<!-- 生日修改表单 -->
				<div v-else-if="currentField === 'birthDate'" class="flex flex-col md:flex-row gap-4 justify-center items-center">
					<div class="flex items-center gap-2 w-full md:w-auto md:min-w-[120px]">
						<span class="text-gray-600 text-sm md:text-base w-12 md:w-8">DD:</span>
						<select v-model="editForm.day" class="flex-1 md:flex-none md:w-16 px-2 md:px-3 py-2 border border-gray-300 rounded text-sm md:text-base">
							<option v-for="day in 31" :key="day" :value="String(day).padStart(2, '0')">
								{{ String(day).padStart(2, "0") }}
							</option>
						</select>
					</div>
					<div class="flex items-center gap-2 w-full md:w-auto md:min-w-[120px]">
						<span class="text-gray-600 text-sm md:text-base w-12 md:w-9">MM:</span>
						<select v-model="editForm.month" class="flex-1 md:flex-none md:w-16 px-2 md:px-3 py-2 border border-gray-300 rounded text-sm md:text-base">
							<option v-for="month in 12" :key="month" :value="String(month).padStart(2, '0')">
								{{ String(month).padStart(2, "0") }}
							</option>
						</select>
					</div>
					<div class="flex items-center gap-2 w-full md:w-auto md:min-w-[120px]">
						<span class="text-gray-600 text-sm md:text-base w-12 md:w-8">YY:</span>
						<select v-model="editForm.year" class="flex-1 md:flex-none md:w-24 px-2 md:px-3 py-2 border border-gray-300 rounded text-sm md:text-base">
							<option v-for="year in years" :key="year" :value="year">
								{{ year }}
							</option>
						</select>
					</div>
				</div>

				<!-- 邮箱、手机号、用户名、姓氏、名字修改表单 -->
				<div v-else>
					<div class="grid grid-cols-[80px_1fr] md:grid-cols-[100px_1fr] items-center">
						<label class="text-gray-600 text-sm md:text-base">New:</label>
						<input
							:type="currentField === 'email' ? 'email' : 'text'"
							v-model="editForm.newValue"
							class="w-full px-2 md:px-3 py-2 border border-gray-300 rounded text-sm md:text-base"
							:placeholder="getFieldPlaceholder(currentField)" />
					</div>
				</div>

				<!-- 按钮组 -->
				<div class="flex justify-center gap-3 pt-4 md:pt-6">
					<button @click="showModal = false" class="w-[100px] md:w-[120px] py-2 bg-[#8C8C8C] text-white rounded text-sm md:text-base">Cancel</button>
					<button
						@click="handleSave"
						class="w-[100px] md:w-[120px] py-2 bg-[#0B7373] text-white rounded text-sm md:text-base flex justify-center items-center"
						:disabled="isSaving">
						<span v-if="isSaving" class="inline-block w-4 h-4 border-2 border-t-transparent border-white rounded-full animate-spin mr-2"></span>
						{{ isSaving ? "Saving..." : "Save" }}
					</button>
				</div>
			</div>
		</BaseModal>

		<!-- 头像选择弹窗 -->
		<BaseModal v-if="showAvatarModal" v-model="showAvatarModal">
			<div class="p-6 w-full max-w-[460px]">
				<h2 class="text-[#0B7373] text-2xl font-medium mb-6 text-center">Select Avatar</h2>

				<div class="grid grid-cols-3 gap-4">
					<div
						v-for="n in 9"
						:key="n"
						class="cursor-pointer rounded-lg p-2 transition-all"
						:class="{ 'bg-[#e6f7f6] border-2 border-[#0B7373]': selectedAvatar === `/user-photo/${n}.png` }"
						@click="selectedAvatar = `/user-photo/${n}.png`">
						<img :src="`/user-photo/${n}.png`" alt="Avatar option" class="w-full h-24 object-cover rounded-lg" />
					</div>
				</div>

				<!-- 按钮组 -->
				<div class="flex justify-center gap-4 mt-6">
					<button @click="showAvatarModal = false" class="w-[120px] py-2 bg-[#8C8C8C] text-white rounded">Cancel</button>
					<button @click="saveAvatar" class="w-[120px] py-2 bg-[#0B7373] text-white rounded">Save</button>
				</div>
			</div>
		</BaseModal>
	</div>
</template>

<script setup>
import { ref, computed, onMounted, inject } from "vue";
import BaseModal from "../../components/BaseModal.vue";
import { getCurrentUser, updateUsername, updateUserProfile, changePassword } from "@/api";
import { useToast } from "primevue/usetoast";
import { withLoading } from "@/utils/loading";
import { useRouter } from "vue-router";

const userStore = inject("userStore");
const toast = useToast();
const router = useRouter();

const avatarUrl = ref("/user-photo/1.png");
const showModal = ref(false);
const showAvatarModal = ref(false);
const selectedAvatar = ref("");
const currentField = ref("");
const isSaving = ref(false);
const userInfo = ref({});

const editForm = ref({
	email: "",
	newValue: "",
	value: "",
	day: "01",
	month: "01",
	year: "1990",
	oldPassword: "",
	newPassword: "",
});

// 生成年份选项（1900-当前年份）
const years = computed(() => {
	const currentYear = new Date().getFullYear();
	const years = [];
	for (let year = currentYear; year >= 1900; year--) {
		years.push(year);
	}
	return years;
});

// 获取表单字段对应的占位符文本
const getFieldPlaceholder = (field) => {
	const placeholders = {
		email: "New Email",
		phone: "New Phone Number",
		name: "New Username",
		firstName: "New First Name",
		lastName: "New Last Name",
	};
	return placeholders[field] || "New Value";
};

// 获取用户信息
const fetchUserInfo = async () => {
	try {
		const user = userStore.getUser();
		if (!user || !user.userId) {
			toast.add({
				severity: "error",
				summary: "Error",
				detail: "Please log in again",
				life: 3000,
			});
			return;
		}

		await withLoading(async () => {
			const result = await getCurrentUser(user.userId);
			userInfo.value = result;

			// 设置初始表单默认值，方便后续编辑
			editForm.value.email = result.email || "";
		}, "Loading user information...");
	} catch (error) {
		console.error("Failed to fetch user info:", error);
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Failed to load user information",
			life: 3000,
		});
	}
};

const showEditModal = (field) => {
	currentField.value = field;

	// 重置表单，并设置默认值为当前用户信息
	editForm.value = {
		email: userInfo.value.email || "",
		newValue: "",
		value: "",
		day: userInfo.value.birthDate ? userInfo.value.birthDate.split("/")[0] : "01",
		month: userInfo.value.birthDate ? userInfo.value.birthDate.split("/")[1] : "01",
		year: userInfo.value.birthDate ? userInfo.value.birthDate.split("/")[2] : new Date().getFullYear().toString(),
		oldPassword: "",
		newPassword: "",
	};

	// 根据不同字段，设置对应的当前值
	if (field === "gender") {
		editForm.value.newValue = userInfo.value.gender || "Private";
	} else if (field === "name") {
		editForm.value.newValue = userInfo.value.username || "";
	} else if (field === "firstName") {
		editForm.value.newValue = userInfo.value.firstName || "";
	} else if (field === "lastName") {
		editForm.value.newValue = userInfo.value.lastName || "";
	} else if (field === "email") {
		editForm.value.newValue = userInfo.value.email || "";
	} else if (field === "phone") {
		editForm.value.newValue = userInfo.value.phone || "";
	}

	showModal.value = true;
};

const handleEditAvatar = () => {
	// 打开头像选择弹窗
	selectedAvatar.value = avatarUrl.value; // 初始选中当前头像
	showAvatarModal.value = true;
};

const saveAvatar = () => {
	// 保存选中的头像
	if (selectedAvatar.value) {
		avatarUrl.value = selectedAvatar.value;
		showAvatarModal.value = false;

		toast.add({
			severity: "success",
			summary: "Success",
			detail: "Avatar updated successfully",
			life: 3000,
		});
	}
};

const handleSave = async () => {
	if (isSaving.value) return;

	isSaving.value = true;

	try {
		if (currentField.value === "birthDate") {
			const birthDate = `${editForm.value.day}/${editForm.value.month}/${editForm.value.year}`;
			await updateUserProfile(userInfo.value.userId, {
				...userInfo.value,
				birthDate,
			});
			userInfo.value.birthDate = birthDate;
			toast.add({
				severity: "success",
				summary: "Success",
				detail: "Birthday updated successfully",
				life: 3000,
			});
		} else if (currentField.value === "password") {
			await changePassword(editForm.value.email, editForm.value.oldPassword, editForm.value.newPassword);
			toast.add({
				severity: "success",
				summary: "Success",
				detail: "Password changed successfully",
				life: 3000,
			});
		} else if (currentField.value === "name") {
			// await updateUsername(userInfo.value.userId, editForm.value.newValue);
			userInfo.value.username = editForm.value.newValue;

			await updateUserProfile(userInfo.value.userId, {
				...userInfo.value,
				username: editForm.value.newValue,
			});

			// 更新全局用户状态
			const user = userStore.getUser();
			if (user) {
				user.username = editForm.value.newValue;
				userStore.setUser(user);
				localStorage.setItem("user", JSON.stringify(user));
			}

			toast.add({
				severity: "success",
				summary: "Success",
				detail: "Username updated successfully",
				life: 3000,
			});
		} else if (["firstName", "lastName", "gender", "email", "phone"].includes(currentField.value)) {
			const updateData = { ...userInfo.value };

			if (currentField.value === "firstName") {
				updateData.firstName = editForm.value.newValue;
			} else if (currentField.value === "lastName") {
				updateData.lastName = editForm.value.newValue;
			} else if (currentField.value === "gender") {
				updateData.gender = editForm.value.newValue;
			} else if (currentField.value === "email") {
				updateData.email = editForm.value.newValue;

				// 更新全局用户状态的email
				const user = userStore.getUser();
				if (user) {
					user.email = editForm.value.newValue;
					userStore.setUser(user);
					localStorage.setItem("user", JSON.stringify(user));
				}
			} else if (currentField.value === "phone") {
				updateData.phone = editForm.value.newValue;
			}

			await updateUserProfile(userInfo.value.userId, updateData);

			// 更新本地用户信息
			userInfo.value[currentField.value] = editForm.value.newValue;

			toast.add({
				severity: "success",
				summary: "Success",
				detail: `${currentField.value.charAt(0).toUpperCase() + currentField.value.slice(1)} updated successfully`,
				life: 3000,
			});
		}

		showModal.value = false;
	} catch (error) {
		console.error("Save failed:", error);
		toast.add({
			severity: "error",
			summary: "Error",
			detail: "Failed to save changes",
			life: 3000,
		});
	} finally {
		isSaving.value = false;
	}
};

const handleUpgrade = () => {
	// 实现升级账户逻辑
	console.log("Upgrade account");
};

const handleLogout = () => {
	// 清除用户登录状态
	localStorage.removeItem("token");
	localStorage.removeItem("user");

	// 清除用户状态
	if (userStore && typeof userStore.setUser === "function") {
		userStore.setUser(null);
	}

	// 显示退出成功提示
	toast.add({
		severity: "success",
		summary: "Success",
		detail: "Logged out successfully",
		life: 3000,
	});

	// 重定向到登录页面
};

// 初始化页面时获取用户信息
onMounted(() => {
	fetchUserInfo();
});
</script>
