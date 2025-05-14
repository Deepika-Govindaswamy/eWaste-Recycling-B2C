<template>
    <div class="bg-[url('/images/bg/background5.png')] bg-center bg-cover bg-no-repeat min-h-[98%] pt-6">
        <div class="container mx-auto py-12 px-4">
            <div class="breadcrumb bg-white py-3 px-4 mb-4">
                <div class="container mx-auto flex items-center text-sm">
                    <router-link to="/" class="text-[#0B7373] hover:text-teal-700">Home</router-link>
                    <span class="mx-2 text-gray-500">></span>
                    <router-link to="/recycle-now" class="text-[#0B7373] hover:text-teal-700">Recycle Now</router-link>
                    <span class="mx-2 text-gray-500">></span>
                    <span class="text-gray-700">Rare</span>
                </div>
            </div>

            <div class="mb-8">
                <h2 class="text-xl font-bold mb-4">
                    You have confirmed that your device belongs to the
                    <span class="text-[#0B7373]">
                        <a href="/recycle/rare-confirm" class="text-[#0B7373] hover:underline">Rare</a> </span
                    >.
                </h2>
                <p class="text-gray-700 mb-6">
                    <strong class="text-[#0B7373]">Rare:</strong> Your device is a rare product on the market or has special significance, valuable markings, etc., possessing a certain level of
                    collectible value and asset retention (e.g. the first-generation iPhone, devices made or decorated with rare metals or gemstones, etc.).
                </p>
                <hr class="my-6" />
            </div>

            <div>
                <h2 class="text-xl font-bold mb-4">
                    We provide access to the websites of the following companies to facilitate the recycling of your device. They are all properly certified and trustworthy.
                </h2>
            </div>

            <div class="relative mt-10 mb-16 overflow-hidden">
                <button @click="prevSlide" class="absolute left-0 top-1/2 transform -translate-y-1/2 z-10 p-2">
                    <img src="/images/rare/left.svg" class="w-12 h-12" />
                </button>

                <button @click="nextSlide" class="absolute right-0 top-1/2 transform -translate-y-1/2 z-10 p-2">
                    <img src="/images/rare/right.svg" class="w-12 h-12" />
                </button>

                <div class="carousel-container overflow-hidden px-12">
                    <div class="carousel-track flex transition-transform duration-500 ease-in-out" :style="{ transform: `translateX(-${currentPosition}px)` }">
                        <div v-for="(item, index) in companies" :key="index" class="carousel-item flex-shrink-0 px-4">
                            <div class="bg-white rounded-lg shadow-md p-6 flex items-center justify-center h-40 w-48 hover:shadow-lg transition-shadow">
                                <img :src="item" class="max-h-28 max-w-full" />
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<script setup>
import { ref, onMounted, onBeforeUnmount, computed } from "vue";

const companies = ["/images/rare/1.png", "/images/rare/2.png", "/images/rare/3.png", "/images/rare/4.svg", "/images/rare/5.svg"];

const currentPosition = ref(0);
const currentSlide = ref(0);
const itemWidth = ref(200);
const itemsPerView = ref(4);
const autoplayInterval = ref(null);

const totalSlides = computed(() => Math.ceil(companies.length / itemsPerView.value));

// 导航函数
const nextSlide = () => {
    if (currentSlide.value < totalSlides.value - 1) {
        currentSlide.value++;
        updatePosition();
    } else {
        currentSlide.value = 0;
        updatePosition();
    }
};

const prevSlide = () => {
    if (currentSlide.value > 0) {
        currentSlide.value--;
        updatePosition();
    } else {
        currentSlide.value = totalSlides.value - 1;
        updatePosition();
    }
};

const updatePosition = () => {
    currentPosition.value = currentSlide.value * (itemWidth.value * itemsPerView.value);
};

const startAutoplay = () => {
    autoplayInterval.value = setInterval(() => {
        nextSlide();
    }, 5000);
};

const stopAutoplay = () => {
    if (autoplayInterval.value) {
        clearInterval(autoplayInterval.value);
    }
};

onMounted(() => {
    const updateItemsPerView = () => {
        if (window.innerWidth < 640) {
            itemsPerView.value = 1;
        } else if (window.innerWidth < 768) {
            itemsPerView.value = 2;
        } else if (window.innerWidth < 1024) {
            itemsPerView.value = 3;
        } else {
            itemsPerView.value = 4;
        }
        updatePosition();
    };

    updateItemsPerView();
    window.addEventListener("resize", updateItemsPerView);

    startAutoplay();

    const carousel = document.querySelector(".carousel-container");
    if (carousel) {
        carousel.addEventListener("mouseenter", stopAutoplay);
        carousel.addEventListener("mouseleave", startAutoplay);
    }
});

onBeforeUnmount(() => {
    stopAutoplay();
    window.removeEventListener("resize", updateItemsPerView);

    const carousel = document.querySelector(".carousel-container");
    if (carousel) {
        carousel.removeEventListener("mouseenter", stopAutoplay);
        carousel.removeEventListener("mouseleave", startAutoplay);
    }
});
</script>

<style scoped>
.carousel-container {
    position: relative;
    margin: 0 auto;
}

.carousel-item {
    width: 200px;
    margin-right: 100px;
}

@media (max-width: 640px) {
    .carousel-item {
        width: 100%;
    }
}
</style>
