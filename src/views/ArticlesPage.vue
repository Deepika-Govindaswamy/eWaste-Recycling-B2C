<template>
	<div class="articles-page">
		<div class="breadcrumb-container">
			<div class="container mx-auto px-4">
				<div class="flex items-center py-4">
					<router-link to="/" class="text-gray-600 hover:text-primary-600">Home</router-link>
					<span class="mx-2 text-gray-500">></span>
					<span class="text-gray-900">Articles</span>
				</div>
			</div>
		</div>

		<div class="container mx-auto px-4 py-8">
			<h1 class="text-3xl font-bold text-center mb-10">Relevant Articles</h1>

			<div v-if="!selectedArticle" class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-20">
				<div
					v-for="(article, index) in articles"
					:key="index"
					class="article-card rounded-lg overflow-hidden shadow-md transition-shadow hover:shadow-lg cursor-pointer bg-white"
					@click="showArticleDetail(article)">
					<div class="h-48 overflow-hidden">
						<img :src="article.image" :alt="article.title" class="w-full h-full object-cover" />
					</div>
					<div class="p-5 bg-white">
						<h3 class="text-xl font-bold mb-2">{{ article.title }}</h3>
						<p class="text-gray-600 mb-4">
							{{ article.description }}
						</p>
					</div>
				</div>
			</div>

			<!-- Visual Pagination (no functionality) -->
			<div v-if="!selectedArticle" class="pagination flex justify-center mt-10 gap-6">
				<button class="pagination-btn active w-10 h-10 rounded bg-primary-600 text-white flex items-center justify-center">1</button>
				<button class="pagination-btn w-10 h-10 rounded bg-gray-200 text-gray-700 flex items-center justify-center mx-2">2</button>
				<button class="pagination-btn w-10 h-10 rounded bg-gray-200 text-gray-700 flex items-center justify-center mr-2">3</button>
				<button class="pagination-btn w-10 h-10 rounded bg-gray-200 text-gray-700 flex items-center justify-center">4</button>
			</div>

			<!-- Article detail view -->
			<div v-if="selectedArticle" class="grid grid-cols-1 gap-6">
				<div class="article-detail bg-white rounded-lg shadow-md p-6 mb-8">
					<button @click="selectedArticle = null" class="back-button flex items-center text-primary-600 hover:text-primary-700 mb-6">
						<span class="mr-2">
							<svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5" viewBox="0 0 20 20" fill="currentColor">
								<path
									fill-rule="evenodd"
									d="M9.707 14.707a1 1 0 01-1.414 0l-4-4a1 1 0 010-1.414l4-4a1 1 0 011.414 1.414L7.414 9H15a1 1 0 110 2H7.414l2.293 2.293a1 1 0 010 1.414z"
									clip-rule="evenodd" />
							</svg>
						</span>
						<span>Back to Articles</span>
					</button>

					<div class="article-image mb-6">
						<img :src="selectedArticle.image" :alt="selectedArticle.title" class="w-full h-64 object-cover rounded-lg" />
					</div>

					<h2 class="text-2xl font-bold mb-4">{{ selectedArticle.articleInfo?.title || selectedArticle.title }}</h2>

					<div class="article-content text-gray-700 whitespace-pre-line">
						{{ selectedArticle.articleInfo?.description || selectedArticle.description }}
					</div>
				</div>
			</div>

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
import img1 from "@/assets/articles/1.jpg";
import img2 from "@/assets/articles/2.jpg";
import img3 from "@/assets/articles/3.jpg";
import img4 from "@/assets/articles/4.png";
import img5 from "@/assets/articles/5.png";

const selectedArticle = ref(null);

const showArticleDetail = (article) => {
	selectedArticle.value = article;
	window.scrollTo({
		top: 0,
		behavior: "smooth",
	});
};

const articles = ref([
	{
		title: "Importance",
		description: "A huge amount of electrical items are purchased each year and currently only a small proportion, particularly small items, are collected for recycling.",
		image: img1,
		articleInfo: {
			title: "Why is it important to recycle electrical items?",
			description: `A huge amount of electrical items are purchased each year and currently only a small proportion, particularly small items, are collected for recycling. Many of us are not aware that items such as irons, toasters and mobile phones can be recycled. These items have a tendency to sit in a cupboard or drawer and gather dust, when in fact they could be put to better use.

Electrical items contain a range of materials that can be separated for recycling and used in new products, such as plastics and precious metals including gold and copper. All this saves resources and energy.

Making one new desktop computer and monitor uses over 240kgs of fossil fuel, 21kgs of chemicals (including rare non-renewable elements), and 1.5 tonnes of fresh water. Reusing and recycling WEEE as much as possible can save precious resources and saves a significant amount of energy.

E-waste is the term used to describe electrical items that are improperly discarded at the end of their useful life. When e-waste ends up in landfill it can cause hazardous substances to leak out and cause soil and water contamination – harming wildlife and even human health.`,
		},
	},
	{
		title: "Changing",
		description:
			"From April 2025, all businesses and non-domestic premises in England with more than 10 full time equivalent staff will be required to separate their dry recyclable and food waste from residual waste as part of the Government's Simpler Recycling legislation.",
		image: img2,
		articleInfo: {
			title: "Workplace Recycling in England is changing",
			description: `From April 2025, all businesses and non-domestic premises in England with more than 10 full time equivalent staff will be required to separate their dry recyclable and food waste from residual waste as part of the Government's Simpler Recycling legislation.

Small businesses with fewer than 10 full time employees are temporarily exempt until the 31st of March 2027.

The legislation affects all sectors including:
1.Retail and wholesale            2.Offices                3.Hospitality
4.Health and social care         5.Education         6.Food manufacturing

Transport and storage sectors
Businesses and non-domestic premises have been working hard behind the scenes to change their existing recycling schemes. The changes include food waste, introducing a brand-new recycling scheme and purchasing new recycling bins to collect dry recyclables and food waste.`,
		},
	},
	{
		title: "Recycle Week",
		description: "annual event. A celebration of recycling across the nation, galvanising the public to recycling more of the right things, more often.",
		image: img3,
		articleInfo: {
			title: "Recycle Week campaign",
			description: `Now in its 22nd year, Recycle Week is Recycle Now's flagship annual event. A celebration of recycling across the nation, galvanising the public to recycling more of the right things, more often.

We are pleased to announce that Recycle Week 2025 will run from 22 to 28 September, so save the date in your diaries!Watch this space for more information coming soon.

Recycle Week 2024 took place from 14th-20th October 2024, focusing on rescuing recyclable items from the rubbish bin. By recycling at least one extra item as part of our daily recycling routine, we can make a huge difference.

We brought this to live with our recyclable crew, made up of the top 5 items often missed in our recycling across the UK. Hube the toilet roll tube, Yogi the yoghurt pot, Dee Dee the deodorant, Fitz the perfume bottle and Rey the plastic spray bottle. With Recycle Week ambassador, JJ Chalmers, and WRAP CEO, Harriet Lamb, we visited 10 Downing Street to highlight how one billion items that could be recycled are ending up in the bin each year in UK homes.

Thank you to Boots and Tesco for sponsoring Recycle Week 2024 and supporting our mission to inspire everyone to rescue those recyclables.`,
		},
	},
	{
		title: "Impact Calculator",
		description:
			"Simply type in the total weight of e-waste or the quantity of each type of used electronics you intend to have recycled. The tool will calculate your environmental impact by determining the amount.",
		image: img4,
		articleInfo: {
			title: "e-Stewards Global Impact Calculator",
			description: `Our free Global Environmental Impact Calculator (eWaste Calculator) can be used to tally the actual environmental benefit of using e-Stewards recyclers.

Simply type in the total weight of e-waste or the quantity of each type of used electronics you intend to have recycled. The tool will calculate your environmental impact by determining the amount of:

1) Toxins Diverted (from landfill or dispersal)
2) Critical Metals Saved (recycled and not dumped)
3) Greenhouse Gases Avoided (by recycling responsibly)

These figures can be used to demonstrate and measure individual or corporate responsibility.

Our free Global Environmental Impact Calculator is available for both Android and iOS.

For more details,please visit e-stewards`,
		},
	},
	{
		title: "Battery Safety",
		description:
			"Hidden batteries inside electricals can spark dangerous fires when crushed in bin lorries and recycling centers. Battery fires also endanger lives and cause serious environmental and health risks.",
		image: img5,
		articleInfo: {
			title: "Battery Fire Prevention",
			description: `Hidden batteries inside electrical devices pose a significant fire hazard when improperly disposed of. When these batteries are crushed in waste collection vehicles or at recycling facilities, they can spark dangerous fires.

These fires not only put lives at risk but also cause substantial environmental damage and can lead to serious health issues from toxic smoke and residues.

To prevent battery fires:
- Always remove batteries from electrical devices before recycling
- Never place items with batteries in your regular waste bin
- Use designated battery recycling points for all types of batteries
- Check with your local recycling center for proper disposal methods
- Be especially careful with lithium-ion batteries found in phones, laptops, and power tools

By taking these simple precautions, you can help prevent dangerous fires and protect both people and the environment.`,
		},
	},
]);

onMounted(() => {
	window.scrollTo(0, 0);
});
</script>

<style scoped>
.articles-page {
	min-height: 100vh;
	position: relative;
}

.articles-page::before {
	content: "";
	position: absolute;
	top: 0;
	left: 0;
	right: 0;
	bottom: 0;
	background-image: url("@/assets/articles/articleBg.jpg");
	background-size: cover;
	background-position: center;
	background-attachment: fixed;
	background-repeat: no-repeat;
	z-index: 0;
}

.container {
	position: relative;
	z-index: 1;
}

.breadcrumb-container {
	background-color: rgba(255, 255, 255, 0.9);
	border-bottom: 1px solid #e5e7eb;
	position: relative;
	z-index: 1;
}

.article-card {
	transition: transform 0.3s ease;
}

.article-card:hover {
	transform: translateY(-5px);
}

.back-button {
	transition: all 0.2s ease;
}

.back-home {
	transition: all 0.2s ease;
}

.pagination-btn.active {
	background-color: #0b7373;
}

.pagination-btn:not(.active) {
	border: 1px solid #0b7373;
	color: #0b7373;
}

.article-detail {
	width: 100%;
	line-height: 1.6;
}

.article-content {
	font-size: 1.05rem;
}
</style>
