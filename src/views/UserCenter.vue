<template>
	<div class="bg-gray-50">
		<div class="bg-white border-t md:hidden">
			<nav class="flex justify-around">
				<router-link
					v-for="item in menuItems"
					:key="item.path"
					:to="item.path"
					class="flex flex-col items-center py-2 px-4"
					:class="$route.path === item.path ? 'text-[#0B7373]' : 'text-gray-500'">
					<component :is="item.icon" class="w-6 h-6" />
					<span class="text-xs mt-1">{{ item.title }}</span>
				</router-link>
			</nav>
		</div>

		<div class="max-w-[1200px] mx-auto px-4 py-6">
			<div class="flex flex-col md:flex-row gap-6">
				<div class="hidden md:block w-64 shrink-0">
					<div class="bg-white rounded-lg shadow-sm p-6">
						<nav class="space-y-4">
							<router-link
								v-for="item in menuItems"
								:key="item.path"
								:to="item.path"
								class="flex items-center px-4 py-2 text-lg rounded-md transition-colors"
								:class="[$route.path === item.path ? 'bg-[#0B7373] text-white' : 'text-gray-700 hover:bg-gray-50']">
								<component :is="item.icon" class="w-5 h-5 mr-3" />
								{{ item.title }}
							</router-link>
						</nav>
					</div>
				</div>

				<div class="flex-1 min-h-[calc(100vh-300px)]">
					<router-view></router-view>
				</div>
			</div>
		</div>
	</div>
</template>

<script setup>
import { ref, computed } from "vue";
import { useRoute } from "vue-router";

const menuItems = [
	{
		title: "My Information",
		path: "/user/info",
	},
	{
		title: "My Orders",
		path: "/user/orders",
	},
	{
		title: "Article",
		path: "/articles",
	},
	{
		title: "About Us",
		path: "/about",
	},
];

// 当前路由
const route = useRoute();
const currentTitle = computed(() => {
	const currentItem = menuItems.find((item) => item.path === route.path);
	return currentItem ? currentItem.title : "";
});
</script>
