<template>
	<div class="about-page">
		<div class="breadcrumb-container">
			<div class="container mx-auto px-4">
				<div class="flex items-center py-4">
					<router-link to="/" class="text-gray-600 hover:text-primary-600">Home</router-link>
					<span class="mx-2 text-gray-500">></span>
					<span class="text-gray-900">About Us</span>
				</div>
			</div>
		</div>

		<div class="container mx-auto py-6 px-4 z-10 relative">
			<div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-20 mb-8">
				<div v-for="index in 7" :key="index" class="team-member bg-white rounded-lg overflow-hidden shadow-md hover:shadow-lg transition-shadow">
					<div class="h-60 overflow-hidden">
						<img :src="getTeamMemberImage(index)" :alt="`Team Member ${index}`" class="w-full h-full object-cover" />
					</div>
					<div class="p-4 text-center">
						<h3 class="font-semibold">{{ teamMembers[index - 1].name }}</h3>
						<p class="text-gray-600 text-sm">{{ teamMembers[index - 1].email }}</p>
					</div>
				</div>
			</div>

			<!-- Back to Home -->
			<div class="flex justify-end mt-8">
				<router-link to="/" class="back-home flex items-center text-primary-600 hover:text-primary-700">
					<span>Back to Home</span>
					<span class="ml-2">
						<svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5" viewBox="0 0 20 20" fill="currentColor">
							<path
								fill-rule="evenodd"
								d="M10.293 5.293a1 1 0 011.414 0l4 4a1 1 0 010 1.414l-4 4a1 1 0 01-1.414-1.414L12.586 11H5a1 1 0 110-2h7.586l-2.293-2.293a1 1 0 010-1.414z"
								clip-rule="evenodd" />
						</svg>
					</span>
				</router-link>
			</div>
		</div>
	</div>
</template>

<script setup>
import { onMounted, ref } from "vue";
import img1 from "@/assets/about/1.png";
import img2 from "@/assets/about/2.png";
import img3 from "@/assets/about/3.png";
import img4 from "@/assets/about/4.png";
import img5 from "@/assets/about/5.png";
import img6 from "@/assets/about/6.png";
import img7 from "@/assets/about/7.png";

const teamMembers = ref([
	{
		name: "Deepika Govindaswamy",
		email: "dgovindaswamy1@sheffield.ac.uk",
	},
	{
		name: "Yiming Li",
		email: "yli685@sheffield.ac.uk",
	},
	{
		name: "Wenhu Yang",
		email: "wyang47@sheffield.ac.uk",
	},
	{
		name: "Jialin Li",
		email: "jli455@sheffield.ac.uk",
	},
	{
		name: "Wenshan Yan",
		email: "wyan17@sheffield.ac.uk",
	},
	{
		name: "Beining Guo",
		email: "zzhao114@sheffield.ac.uk",
	},
	{
		name: "Zheng Zhao",
		email: "zzhao114@sheffield.ac.uk",
	},
]);

const getTeamMemberImage = (index) => {
	switch (index) {
		case 1:
			return img1;
		case 2:
			return img2;
		case 3:
			return img3;
		case 4:
			return img4;
		case 5:
			return img5;
		case 6:
			return img6;
		case 7:
			return img7;
		default:
			return img1;
	}
};

onMounted(() => {
	window.scrollTo(0, 0);
});
</script>

<style scoped>
.about-page {
	min-height: 100vh;
	position: relative;
}

.about-page::before {
	content: "";
	position: absolute;
	top: 0;
	left: 0;
	right: 0;
	bottom: 0;
	background-image: url("@/assets/about/aboutBg.png");
	background-size: cover;
	background-position: center;
	background-attachment: fixed;
	background-repeat: no-repeat;
	z-index: 0;
	opacity: 0.8;
}

.breadcrumb-container {
	background-color: rgba(255, 255, 255, 0.9);
	border-bottom: 1px solid #e5e7eb;
	position: relative;
	z-index: 1;
}

.team-member {
	transition: transform 0.3s ease;
}

.team-member:hover {
	transform: translateY(-5px);
}

.back-home {
	transition: all 0.2s ease;
}
</style>
