<template>
	<div>
		<main class="flex-1">
			<!-- Hero section with background image -->
			<div class="relative bg-cover bg-center bg-no-repeat h-[650px]" style="background-image: url('/images/banner.png')"></div>

			<!-- Search bar positioned over the banner bottom -->
			<div class="relative -mt-8 md:-mt-16 z-20 container mx-auto px-4">
				<div class="bg-white rounded-2xl shadow-xl p-4 max-w-4xl mx-auto flex items-center overflow-hidden">
					<div class="flex flex-col md:flex-row md:items-center gap-4 w-full overflow-hidden">
						<div class="text-gray-700 px-4 py-2 flex-shrink-0 font-medium text-center md:text-left w-full md:w-auto flex items-center">
							Find your nearest donation or recycling point
						</div>
						<div class="flex flex-col md:flex-row md:items-center gap-4 w-full">
							<div class="flex-1 flex items-center">
								<input type="text" placeholder="Enter a UK address or postcode" class="w-full px-4 py-2 outline-none rounded-full border border-gray-200 border-solid" />
							</div>
							<div class="flex items-center">
								<button
									class="bg-custom-teal text-white px-6 py-2 rounded-full flex items-center gap-2 hover:bg-custom-teal-dark transition-colors w-full md:w-auto justify-center">
									<svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5" viewBox="0 0 20 20" fill="currentColor">
										<path
											fill-rule="evenodd"
											d="M8 4a4 4 0 100 8 4 4 0 000-8zM2 8a6 6 0 1110.89 3.476l4.817 4.817a1 1 0 01-1.414 1.414l-4.816-4.816A6 6 0 012 8z"
											clip-rule="evenodd" />
									</svg>
									Search
								</button>
							</div>
						</div>
					</div>
				</div>
			</div>

			<!-- Secure Electronic Equipment Recycling & Data Management -->
			<div class="bg-[#ECF7FD] pt-14 pb-10">
				<div class="container mx-auto px-4 mb-16">
					<div class="relative" id="service-section">
						<!-- Left side content - white card with shadow -->
						<div class="bg-white rounded-lg shadow-lg p-8 border border-white md:w-[55%] relative z-10">
							<h2 class="text-2xl font-bold mb-6 text-gray-800">Secure Electronic Equipment Recycling & Data Management</h2>

							<h3 class="text-xl font-medium mb-4 text-custom-teal">Specialist Commercial Service</h3>
							<div class="border-b border-teal-200 mb-6"></div>

							<p class="text-gray-700 mb-6 font-medium">We securely collect and data sanitise:</p>

							<div class="grid grid-cols-2 gap-6">
								<div class="flex items-center gap-3">
									<img src="/images/home/u15.png" alt="Mobile Device" class="w-6 h-6" />
									<span class="text-gray-600">Mobile Device</span>
								</div>
								<div class="flex items-center gap-3">
									<img src="/images/home/u16.png" alt="Computer" class="w-6 h-6" />
									<span class="text-gray-600">Computer</span>
								</div>
								<div class="flex items-center gap-3">
									<img src="/images/home/u17.png" alt="Game Machine" class="w-6 h-6" />
									<span class="text-gray-600">Game Machine</span>
								</div>
								<div class="flex items-center gap-3">
									<img src="/images/home/u18.png" alt="Laptop" class="w-6 h-6" />
									<span class="text-gray-600">Laptop</span>
								</div>
								<div class="flex items-center gap-3">
									<img src="/images/home/u19.png" alt="Camera" class="w-6 h-6" />
									<span class="text-gray-600">Camera</span>
								</div>
								<div class="flex items-center gap-3">
									<img src="/images/home/u20.png" alt="Hard Drive" class="w-6 h-6" />
									<span class="text-gray-600">Hard Drive</span>
								</div>
								<div class="flex items-center gap-3">
									<img src="/images/home/u21.png" alt="Battery" class="w-6 h-6" />
									<span class="text-gray-600">Battery</span>
								</div>
								<div class="flex items-center gap-3">
									<img src="/images/home/u22.png" alt="Appliance" class="w-6 h-6" />
									<span class="text-gray-600">Appliance</span>
								</div>
								<div class="flex items-center gap-3">
									<img src="/images/home/u23.png" alt="Printer" class="w-6 h-6" />
									<span class="text-gray-600">Printer</span>
								</div>
								<div class="flex items-center gap-3">
									<span class="text-custom-teal text-2xl">∞</span>
									<span class="text-gray-600">Others Related</span>
								</div>
							</div>

							<div class="mt-10 flex gap-4">
								<router-link to="/recycle-now" class="bg-custom-teal text-white px-8 py-3 rounded-md hover:bg-custom-teal-dark transition-colors font-medium"
									>RECYCLE NOW</router-link
								>
								<router-link to="/data-service" class="bg-custom-teal text-white px-8 py-3 rounded-md hover:bg-custom-teal-dark transition-colors font-medium"
									>DATA SERVICE</router-link
								>
							</div>
						</div>

						<!-- Right side image - positioned absolutely -->
						<div class="md:absolute md:right-0 md:top-0 md:w-[50%] md:h-full">
							<img src="/images/home/u39.jpg" alt="Electronic devices" class="w-full h-full object-cover rounded-r-lg scale-[0.9]" />
						</div>
					</div>
				</div>
			</div>

			<!-- In focus section -->
			<div class="bg-[#F7F7F7] pt-14 pb-10">
				<div class="container mx-auto px-4 py-16 text-center">
					<h2 class="text-4xl font-bold text-teal-800 mb-4">In focus</h2>
					<p class="text-xl max-w-3xl mx-auto mb-16">
						With the best research and the smartest solutions<br />
						we're tackling electrical waste together.
					</p>

					<!-- Three cards section -->
					<div class="grid grid-cols-1 md:grid-cols-3 gap-8">
						<!-- Card 1 -->
						<div class="bg-white rounded-lg shadow-md overflow-hidden">
							<div class="h-48 bg-custom-teal-light flex items-center justify-center">
								<img src="/images/home/u49-0.png" alt="Colorful dots" class="w-full h-full object-cover" />
							</div>
							<div class="p-6 text-left">
								<h3 class="text-2xl font-bold text-gray-800 mb-3">One Mission</h3>
								<p class="text-gray-600 mb-6">
									Recycle Your Electricals is a UK-wide campaign with one mission – to get the UK reusing and recycling our old, unwanted electricals.
								</p>
								<!-- <button class="bg-custom-teal text-white px-6 py-2 rounded-md hover:bg-custom-teal-dark transition-colors">About Us</button> -->
							</div>
						</div>

						<!-- Card 2 -->
						<div class="bg-white rounded-lg shadow-md overflow-hidden">
							<div class="h-48 bg-custom-teal-light flex items-center justify-center">
								<img src="/images/home/u57-0.png" alt="Location pins" class="w-full h-full object-cover" />
							</div>
							<div class="p-6 text-left">
								<h3 class="text-2xl font-bold text-gray-800 mb-3">Simpler than you think</h3>
								<p class="text-gray-600 mb-6">
									From recycling centres to shops, charities to community drop-off points, there's over 26,600 locations on our locator to donate or recycle your old electricals.
								</p>
								<!-- <button class="bg-custom-teal text-white px-6 py-2 rounded-md hover:bg-custom-teal-dark transition-colors">Recycling centre</button> -->
							</div>
						</div>

						<!-- Card 3 -->
						<div class="bg-white rounded-lg shadow-md overflow-hidden">
							<div class="h-48 bg-custom-teal-light flex items-center justify-center">
								<img src="/images/home/u62-0.png" alt="Battery danger" class="w-full h-full object-cover" />
							</div>
							<div class="p-6 text-left">
								<h3 class="text-2xl font-bold text-gray-800 mb-3">Never bin batteries</h3>
								<p class="text-gray-600 mb-6">
									Hidden batteries inside electricals can spark dangerous fires when crushed in bin lorries and recycling centres. Battery fires also endanger lives and cause
									serious environmental and health risks.
								</p>
								<!-- <button class="bg-custom-teal text-white px-6 py-2 rounded-md hover:bg-custom-teal-dark transition-colors">Find out more</button> -->
							</div>
						</div>
					</div>
				</div>
			</div>

			<!-- Old electricals? What you can do section -->
			<div class="bg-white pt-14 pb-10">
				<div class="container mx-auto px-4 py-16 text-center">
					<h2 class="text-4xl font-bold text-teal-800 mb-4">Old electricals? What you can do</h2>
					<p class="text-xl max-w-3xl mx-auto mb-12">Anything with a plug, battery or cable can be recycled.</p>

					<!-- Four options cards -->
					<div class="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-4 gap-6">
						<!-- Repair option -->
						<div class="bg-white rounded-lg shadow-sm p-6 flex flex-col items-center border border-gray-200">
							<div class="w-16 h-16 mb-4 flex items-center justify-center">
								<img src="/images/home/Repair.png" alt="Repair" class="w-auto h-12" />
							</div>
							<h3 class="text-lg font-bold text-gray-800 mb-2">Repair</h3>
							<div class="w-12 h-1 bg-custom-teal mb-2"></div>
						</div>
						<!-- Donate option -->
						<div class="bg-white rounded-lg shadow-sm p-6 flex flex-col items-center border border-gray-200">
							<div class="w-16 h-16 mb-4 flex items-center justify-center">
								<img src="/images/home/Donate.png" alt="Donate" class="w-auto h-12" />
							</div>
							<h3 class="text-lg font-bold text-gray-800 mb-2">Donate</h3>
							<div class="w-12 h-1 bg-custom-teal mb-2"></div>
						</div>

						<!-- Sell option -->
						<div class="bg-white rounded-lg shadow-sm p-6 flex flex-col items-center border border-gray-200">
							<div class="w-16 h-16 mb-4 flex items-center justify-center">
								<img src="/images/home/Sell.png" alt="Sell" class="w-auto h-12" />
							</div>
							<h3 class="text-lg font-bold text-gray-800 mb-2">Sell</h3>
							<div class="w-12 h-1 bg-custom-teal mb-2"></div>
						</div>

						<!-- Recycle option -->
						<div class="bg-white rounded-lg shadow-sm p-6 flex flex-col items-center border border-gray-200">
							<div class="w-16 h-16 mb-4 flex items-center justify-center">
								<img src="/images/home/Recycle.png" alt="Recycle" class="w-auto h-12" />
							</div>
							<h3 class="text-lg font-bold text-gray-800 mb-2">Recycle</h3>
							<div class="w-12 h-1 bg-custom-teal mb-2"></div>
						</div>
					</div>
				</div>
			</div>

			<!-- WIN-WIN section with heart-shaped forest image -->
			<div class="bg-[#F7F7F7]">
				<div class="container mx-auto px-4 py-16 relative h-[600px]">
					<!-- Right side image -->
					<div class="absolute right-4 top-0 bottom-0 md:w-[60%] overflow-hidden rounded-lg">
						<img src="/images/home/4.jpeg" alt="Heart-shaped forest" class="w-full h-full object-cover" />
					</div>

					<!-- Left side content - white card with shadow -->
					<div class="bg-white rounded-lg shadow-lg p-8 absolute left-4 top-1/2 transform -translate-y-1/2 md:w-[50%] z-10">
						<p class="text-custom-teal font-medium mb-2">WIN-WIN</p>
						<h2 class="text-3xl font-bold text-teal-800 mb-4">See how much you'll save</h2>
						<p class="text-gray-700 mb-6">
							Discover how much CO<sub>2</sub>, energy and e-waste your organization can save with circular IT. And see what cost savings that could mean for you.
						</p>
						<button class="bg-custom-teal text-white px-6 py-3 rounded-md hover:bg-custom-teal-dark transition-colors" @click="handleToArticlesDetail">
							Calculate your impact
						</button>
					</div>
				</div>
			</div>
			<!-- Relevant articles and Sign up section wrapper -->
			<div class="bg-[#ECF7FD]">
				<!-- Relevant articles section -->
				<div class="container mx-auto px-4 py-24">
					<h2 class="text-3xl font-bold text-teal-800 mb-16">Relevant articles</h2>

					<!-- Articles grid -->
					<div class="grid grid-cols-1 md:grid-cols-3 gap-20">
						<!-- Article 1 -->
						<div
							class="bg-white rounded-xl shadow-md overflow-hidden"
							v-for="article in articles.slice(0, 3)"
							:key="article.id"
							@click="router.push(`/articleDetail?id=${article.id}`)">
							<div class="h-64 overflow-hidden">
								<img :src="article.image" alt="Apple devices" class="w-full h-full object-cover transition-transform duration-500 hover:scale-110" />
							</div>
							<div class="p-8">
								<h3 class="text-xl font-bold text-gray-800 mb-6">{{ article.title }}</h3>
								<p class="text-gray-600 leading-relaxed">
									{{ article.description }}
								</p>
							</div>
						</div>
					</div>
				</div>

				<!-- Sign up section -->
				<div class="container mx-auto px-4 pb-24 text-center">
					<button class="text-custom-teal font-medium border-b-2 border-custom-teal mb-16 hover:text-custom-teal-dark transition-colors" @click="router.push('/articles')">
						View more
					</button>

					<!-- Sign up form card -->
					<div class="max-w-3xl mx-auto relative">
						<div class="bg-white rounded-xl shadow-lg p-20">
							<h2 class="text-2xl font-bold text-teal-800 mb-8">Receive Updates Through Emai!</h2>

							<form class="text-left">
								<p class="text-gray-500 mb-6"><span class="text-red-500">*</span> Indicates required fields</p>

								<!-- Name fields -->
								<div class="mb-6">
									<label class="block text-gray-700 mb-2">Name</label>
									<div class="space-y-4">
										<div>
											<label class="block text-gray-600 text-sm mb-1">First Name</label>
											<input
												v-model="firstName"
												type="text"
												class="w-full px-4 py-2 border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-custom-teal"
												placeholder="First Name" />
										</div>
										<div>
											<label class="block text-gray-600 text-sm mb-1">Last Name</label>
											<input
												v-model="lastName"
												type="text"
												class="w-full px-4 py-2 border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-custom-teal"
												placeholder="Last Name" />
										</div>
									</div>
								</div>

								<!-- Email field -->
								<div class="mb-6">
									<label class="block text-gray-600 text-sm mb-1">Email <span class="text-red-500">*</span></label>
									<input
										v-model="email"
										type="email"
										class="w-full px-4 py-2 border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-custom-teal"
										placeholder="Email"
										required />
								</div>

								<!-- Consent checkboxes -->
								<div class="space-y-4 mb-8">
									<div class="flex items-start gap-2">
										<input type="checkbox" class="mt-1" :checked="true" />
										<label class="text-gray-600 text-sm">I would like to receive news and updates from www.xxx.com</label>
									</div>
									<div class="flex items-start gap-2">
										<input type="checkbox" class="mt-1" required :checked="true" />
										<label class="text-gray-600 text-sm"
											>I agree to the <a href="#" class="text-custom-teal hover:underline">privacy policy</a> and
											<a href="#" class="text-custom-teal hover:underline">terms & conditions</a>.</label
										>
									</div>
								</div>

								<!-- Submit button -->
								<div
									class="w-[300px] mr-auto cursor-pointer text-center bg-custom-teal text-white py-3 rounded-md hover:bg-custom-teal-dark transition-colors"
									@click="handleSendEmail">
									Submit Subscription
								</div>
							</form>
						</div>

						<!-- Decorative images -->
						<div class="absolute -bottom-10 md:-bottom-20 left-0 right-0 flex flex-wrap justify-center items-center gap-2 md:gap-2 px-4">
							<img src="/images/home/sign-up/icon2.svg" alt="Red phone" class="w-20 h-auto md:w-40 object-contain rotate-12 transform transition-transform hover:scale-105" />
							<img
								src="/images/home/sign-up/icon1.svg"
								alt="Pink laptop"
								class="w-20 h-auto md:w-40 object-contain -rotate-202 -translate-x-4 md:-translate-x-8 transform transition-transform hover:scale-105" />
							<img
								src="/images/home/sign-up/icon3.svg"
								alt="Game console"
								class="w-16 h-auto md:w-28 object-contain rotate-[50deg] -translate-x-2 md:-translate-x-6 transform transition-transform hover:scale-105" />
							<img
								src="/images/home/sign-up/icon4.svg"
								alt="Yellow device"
								class="w-14 h-auto md:w-24 object-contain rotate-[18deg] -translate-x-2 md:-translate-x-6 transform transition-transform hover:scale-105" />
							<img
								src="/images/home/sign-up/icon5.svg"
								alt="Blue controller"
								class="w-14 h-auto md:w-24 object-contain rotate-[300deg] transform transition-transform hover:scale-105" />
						</div>
					</div>
				</div>
			</div>
		</main>
	</div>
</template>

<script setup>
import { onMounted, inject, ref } from "vue";
import article1 from "/images/home/articles1.jpg";
import article2 from "/images/home/articles2.jpg";
import article3 from "/images/home/articles3.jpg";
import { getCurrentUser } from "@/api";
import { sendEmailAPI } from "@/api";
import { useRouter } from "vue-router";
import { withLoading } from "@/utils/loading";
import { useToast } from "primevue/usetoast";

import img1 from "@/assets/articles/1.jpg";
import img2 from "@/assets/articles/2.jpg";
import img3 from "@/assets/articles/3.jpg";
import img4 from "@/assets/articles/4.png";
import img5 from "@/assets/articles/5.png";

const articles = ref([
	{
		id: 1,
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
		id: 2,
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
		id: 3,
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
		id: 4,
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
		id: 5,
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

const toast = useToast();

const userStore = inject("userStore");
const router = useRouter();

const firstName = ref("");
const lastName = ref("");
const email = ref("");

const handleToArticlesDetail = () => {
	router.push(`/articleDetail?id=4`);
};

onMounted(() => {
	const user = userStore.getUser();
	if (user) {
		getCurrentUser(user.userId);
	}
});

const handleSendEmail = async () => {
	if (!firstName.value || !lastName.value || !email.value) {
		toast.add({
			severity: "error",
			summary: "Error",
			detail: `Please fill in all required fields.`,
			life: 3000,
		});
		return;
	}
	const response = await withLoading(async () => {
		const res = await sendEmailAPI(firstName.value, lastName.value, email.value);
		return res;
	}, `Sending email...`);

	toast.add({
		severity: "success",
		summary: "Success",
		detail: "Email sent successfully",
		life: 3000,
		position: "top-center",
	});

	firstName.value = "";
	lastName.value = "";
	email.value = "";
};
</script>

<style scoped>
/* Custom teal color as specified (#81D8D0) */
.bg-custom-teal {
	background-color: #81d8d0;
}

.bg-custom-teal-dark {
	background-color: #6ecbc3; /* Slightly darker for hover state */
}

.bg-custom-teal-light {
	background-color: #a7e8e2; /* Lighter teal for card backgrounds */
}

.text-custom-teal {
	color: #81d8d0;
}

.text-teal-800 {
	color: #0d6868;
}

/* Other styles */
.border-teal-200 {
	border-color: rgba(129, 216, 208, 0.4);
}

/* Media queries for better responsive behavior */
@media (max-width: 768px) {
	.md\:absolute {
		position: static;
	}

	.md\:w-\[55\%\],
	.md\:w-\[50\%\] {
		width: 100%;
	}

	.md\:right-0,
	.md\:top-0 {
		right: auto;
		top: auto;
	}

	.md\:h-full {
		height: auto;
	}

	.rounded-r-lg {
		border-radius: 0.5rem;
		margin-top: 1rem;
	}
}
</style>
