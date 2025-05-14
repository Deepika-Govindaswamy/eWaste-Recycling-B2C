<template>
    <div class="bg-[#F5F5F5] bg-[url('/images/bg/background6.png')] bg-center bg-cover bg-no-repeat">
        <div class="mx-auto px-4 bg-[rgba(241,236,251,0.5)] min-h-screen">
            <!-- Breadcrumb navigation -->
            <div class="container mx-auto flex items-center text-sm py-6">
                <router-link to="/" class="text-[#0B7373] hover:text-teal-700 font-medium">Home</router-link>
                <span class="mx-2 text-[#0B7373]">></span>
                <router-link to="/data-service" class="text-[#0B7373] hover:text-teal-700 font-medium">Data Service</router-link>
                <span class="mx-2 text-[#0B7373]">></span>
                <span class="text-[#0B7373] font-medium">Data Retrieval</span>
            </div>

            <!-- Main content -->
            <div class="container mx-auto">
                <h1 class="text-2xl font-bold mb-6">You have selected the <span class="text-[#0B7373]">Data Retrieval</span> service.</h1>

                <div class="mb-6">
                    <p class="mb-2 font-comic">
                        <span class="text-[#0B7373] font-bold">Data Retrieval:</span> We will provide a paid data retrieval service. Our staff will extract the data from your device according to your
                        requirements and securely store it on our cloud server. The data will be retained for a limited period, and the cost will vary depending on the service option you choose.
                    </p>
                </div>

                <div class="text-sm mb-6"><span class="text-[#0B7373] font-bold">" * "</span> indicates required fields</div>

                <hr class="my-6 border-gray-300" />

                <!-- Form fields -->
                <div class="max-w-3xl">
                    <!-- Device Name -->
                    <div class="mb-6">
                        <label class="block text-xl font-bold mb-2"> Device Name <span class="text-[#0B7373]">*</span> </label>
                        <input v-model="deviceName" type="text" placeholder="Device name" class="w-full p-3 border border-gray-300 rounded-md" />
                    </div>

                    <!-- Data Type -->
                    <div class="mb-6">
                        <div class="flex items-center mb-2">
                            <label class="block text-xl font-bold"> Data Type <span class="text-[#0B7373]">*</span> </label>
                            <span class="text-gray-600 ml-10">Price: £60/10/15</span>
                        </div>
                        <div class="flex flex-wrap gap-6 mt-2">
                            <div class="flex items-center">
                                <input v-model="dataType" type="radio" name="dataType" id="full-backup" value="Full Backup" class="h-5 w-5 text-[#797979] focus:ring-[#797979] border-gray-300 rounded-full mr-2" />
                                <label for="full-backup" class="text-gray-700">Full Backup</label>
                            </div>
                            <div class="flex items-center">
                                <input v-model="dataType" type="radio" name="dataType" id="files" value="Files" class="h-5 w-5 text-[#797979] focus:ring-[#797979] border-gray-300 rounded-full mr-2" checked />
                                <label for="files" class="text-gray-700">Files</label>
                            </div>
                            <div class="flex items-center">
                                <input v-model="dataType" type="radio" name="dataType" id="media" value="Media" class="h-5 w-5 text-[#797979] focus:ring-[#797979] border-gray-300 rounded-full mr-2" />
                                <label for="media" class="text-gray-700">Media</label>
                            </div>
                        </div>
                    </div>

                    <!-- Data Size -->
                    <div class="mb-6">
                        <div class="flex items-center mb-2">
                            <label class="block text-xl font-bold"> Data Size <span class="text-[#0B7373]">*</span> </label>
                            <span class="text-gray-600 ml-10 inline-block">Price: £10/15/25/60</span>
                        </div>
                        <div class="flex flex-wrap gap-6 mt-2">
                            <div class="flex items-center">
                                <input v-model="dataSize" type="radio" name="dataSize" id="small" value="Small" class="h-5 w-5 text-[#797979] focus:ring-[#797979] border-gray-300 rounded-full mr-2" />
                                <label for="small" class="text-gray-700">Small (&lt; 5GB)</label>
                            </div>
                            <div class="flex items-center">
                                <input v-model="dataSize" type="radio" name="dataSize" id="medium" value="Medium" class="h-5 w-5 text-[#797979] focus:ring-[#797979] border-gray-300 rounded-full mr-2" />
                                <label for="medium" class="text-gray-700">Medium (5GB - 50GB)</label>
                            </div>
                            <div class="flex items-center">
                                <input v-model="dataSize" type="radio" name="dataSize" id="large" value="Large" class="h-5 w-5 text-[#797979] focus:ring-[#797979] border-gray-300 rounded-full mr-2" checked />
                                <label for="large" class="text-gray-700">Large (50GB - 200GB)</label>
                            </div>
                            <div class="flex items-center">
                                <input v-model="dataSize" type="radio" name="dataSize" id="huge" value="Huge" class="h-5 w-5 text-[#797979] focus:ring-[#797979] border-gray-300 rounded-full mr-2" />
                                <label for="huge" class="text-gray-700">Huge (&gt; 200GB)</label>
                            </div>
                        </div>
                    </div>

                    <!-- Storage Duration -->
                    <div class="mb-6">
                        <div class="flex items-center mb-2">
                            <label class="block text-xl font-bold"> Storage Duration <span class="text-[#0B7373]">*</span> </label>
                            <span class="text-gray-600 ml-10 inline-block">Price: £5/10/25/60</span>
                        </div>
                        <div class="flex flex-wrap gap-6 mt-2">
                            <div class="flex items-center">
                                <input v-model="storageDuration" type="radio" name="storageDuration" id="standard" value="Standard" class="h-5 w-5 text-[#797979] focus:ring-[#797979] border-gray-300 rounded-full mr-2" />
                                <label for="standard" class="text-gray-700">Standard (3-5 working days)</label>
                            </div>
                            <div class="flex items-center">
                                <input v-model="storageDuration" type="radio" name="storageDuration" id="express" value="Express" class="h-5 w-5 text-[#797979] focus:ring-[#797979] border-gray-300 rounded-full mr-2" checked />
                                <label for="express" class="text-gray-700">Express (&lt; 48hrs)</label>
                            </div>
                            <div class="flex items-center">
                                <input v-model="storageDuration" type="radio" name="storageDuration" id="longer" value="Longer" class="h-5 w-5 text-[#797979] focus:ring-[#797979] border-gray-300 rounded-full mr-2" />
                                <label for="longer" class="text-gray-700">Longer (&lt; 3 month)</label>
                            </div>
                            <div class="flex items-center">
                                <input v-model="storageDuration" type="radio" name="storageDuration" id="longest" value="Longest" class="h-5 w-5 text-[#797979] focus:ring-[#797979] border-gray-300 rounded-full mr-2" />
                                <label for="longest" class="text-gray-700">Longest (6 month)</label>
                            </div>
                        </div>
                    </div>

                    <!-- Total Price -->
                    <div class="mb-8">
                        <div class="flex items-center">
                            <h3 class="text-xl font-bold mr-4">Total Price</h3>
                            <span class="text-2xl font-bold text-[#0B7373]">£{{ totalPrice }}</span>
                        </div>
                    </div>

                    <!-- Action buttons -->
                    <div class="flex pt-4 gap-8">
                        <button type="button" class="bg-gray-500 hover:bg-gray-600 text-white px-28 py-2 shadow-lg shadow-[#aaaaaa] rounded-md transition-colors duration-300 flex items-center">
                            Cancel
                        </button>
                        <button
                            type="button"
                            class="bg-[#81D8D0] hover:bg-[#6ecbc3] shadow-lg shadow-[#6ecbc3] text-white px-28 py-2 rounded-md transition-colors duration-300 flex items-center"
                            @click="goToConfirm"
                        >
                            Next
                        </button>
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<script setup>
import { ref, watch, onMounted } from "vue";
import { useRouter } from "vue-router";
import { calculateDataRetrievalPrice } from "@/api";

const router = useRouter();
const deviceName = ref("");
const dataType = ref("Files");
const dataSize = ref("Large");
const storageDuration = ref("Express");
const totalPrice = ref(0);
const loading = ref(false);

// 计算价格函数
const calculatePrice = async () => {
    try {
        loading.value = true;
        const price = await calculateDataRetrievalPrice({
            dataType: dataType.value,
            dataSize: dataSize.value,
            storageDuration: storageDuration.value
        });
        totalPrice.value = price;
    } catch (error) {
        console.error('计算价格出错:', error);
    } finally {
        loading.value = false;
    }
};

watch([dataType, dataSize, storageDuration], () => {
    calculatePrice();
});

onMounted(() => {
    calculatePrice();
});

const goToConfirm = () => {
    if (!deviceName.value) {
        alert("Please enter a device name");
        return;
    }
    const formData = {
        deviceName: deviceName.value,
        dataType: dataType.value,
        dataSize: dataSize.value,
        storageDuration: storageDuration.value,
        totalPrice: totalPrice.value
    };
    localStorage.setItem('dataRetrievalFormData', JSON.stringify(formData));
    
    // 跳转到确认页面
    router.push("/data-service/confirmation");
};
</script>

<style>
/* Override the default radio button color */
input[type="radio"]:checked {
    background-color: #797979;
    border-color: #797979;
    color: #797979;
}
</style>
