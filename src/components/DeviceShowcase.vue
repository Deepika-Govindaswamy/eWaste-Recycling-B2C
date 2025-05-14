<template>
    <div class="relative min-h-[400px] mb-12">
        <!-- Center text -->
        <div class="absolute inset-0 flex items-center justify-center z-10">
            <div class="text-center text-blue-600 font-bold text-3xl md:text-4xl max-w-md transform rotate-[-5deg]">
                {{ mainText }}
            </div>
        </div>

        <!-- Device bubbles -->
        <div
            v-for="(device, index) in devices"
            :key="index"
            :class="device.position"
            class="absolute bg-teal-300/50 rounded-full flex items-center justify-center transition-all duration-500 hover:scale-110"
            :style="{ width: device.size + 'px', height: device.size + 'px' }"
            @click="showDeviceInfo(device)"
        >
            <div class="bg-teal-400/20 rounded-full flex items-center justify-center" :style="{ width: device.size * 0.8 + 'px', height: device.size * 0.8 + 'px' }">
                <component :is="device.icon" class="w-1/2 h-1/2 text-teal-700 opacity-70" />
            </div>
        </div>

        <!-- Device info modal -->
        <div v-if="selectedDevice" class="fixed inset-0 bg-black/50 flex items-center justify-center z-50" @click.self="selectedDevice = null">
            <div class="bg-white rounded-lg p-6 max-w-md w-full mx-4">
                <div class="flex justify-between items-start mb-4">
                    <h3 class="text-xl font-bold">{{ selectedDevice.name }}</h3>
                    <button @click="selectedDevice = null" class="text-gray-500 hover:text-gray-700">
                        <XMarkIcon class="w-6 h-6" />
                    </button>
                </div>
                <p class="mb-4">{{ selectedDevice.description }}</p>
                <div class="bg-teal-50 p-3 rounded-lg mb-4">
                    <h4 class="font-medium text-teal-700 mb-2">Recycling Methods</h4>
                    <ul class="list-disc pl-5 text-sm">
                        <li v-for="(method, idx) in selectedDevice.recycleMethods" :key="idx" class="mb-1">
                            {{ method }}
                        </li>
                    </ul>
                </div>
                <button class="w-full bg-teal-500 text-white py-2 rounded-lg hover:bg-teal-600 transition-colors">Learn More About Recycling</button>
            </div>
        </div>
    </div>
</template>

<script setup>
import { ref } from "vue";
import { DevicePhoneMobileIcon, ComputerDesktopIcon, HomeIcon, Battery50Icon, PlayIcon, XMarkIcon } from "@heroicons/vue/24/outline";

const props = defineProps({
    mainText: {
        type: String,
        default: "Anything with a plug, battery or cable can be reused or recycled",
    },
});

const selectedDevice = ref(null);

const devices = [
    {
        name: "Smartphones",
        position: "top-10 left-1/4",
        size: 120,
        icon: DevicePhoneMobileIcon,
        description: "Smartphones contain a variety of precious metals and rare earth elements. Proper recycling reduces environmental pollution and recovers valuable materials.",
        recycleMethods: ["Return through manufacturer recycling programs", "Drop off at electronics recycling points", "Participate in trade-in programs"],
    },
    {
        name: "Laptops",
        position: "top-1/3 right-1/4",
        size: 160,
        icon: ComputerDesktopIcon,
        description: "Laptops contain recyclable plastics, metals, and electronic components. Their batteries require special handling to avoid environmental hazards.",
        recycleMethods: ["Take to professional e-waste recycling centers", "Contact manufacturer recycling programs", "Donate to schools or charities (if still functional)"],
    },
    {
        name: "Home Appliances",
        position: "bottom-10 left-1/3",
        size: 140,
        icon: HomeIcon,
        description:
            "Large home appliances like refrigerators and washing machines contain many recyclable materials but may also contain refrigerants and other harmful substances that require professional recycling.",
        recycleMethods: ["Contact professional appliance recycling services", "Request recycling when purchasing new appliances", "Take to designated large appliance collection points"],
    },
    {
        name: "Batteries",
        position: "top-1/4 right-10",
        size: 110,
        icon: Battery50Icon,
        description: "Batteries contain heavy metals and harmful chemicals. Improper disposal can cause serious environmental pollution. They must be recycled separately.",
        recycleMethods: ["Drop off at battery recycling bins in supermarkets or electronics stores", "Take to community collection points", "Participate in dedicated battery recycling events"],
    },
    {
        name: "Gaming Devices",
        position: "bottom-20 right-1/5",
        size: 170,
        icon: PlayIcon,
        description: "Game consoles and controllers contain plastics, circuit boards, and various electronic components that can be recycled and reused, reducing electronic waste.",
        recycleMethods: ["Through console manufacturer recycling programs", "Drop off at electronics recycling centers", "Trade in or donate to charities"],
    },
];

const showDeviceInfo = (device) => {
    selectedDevice.value = device;
};
</script>
