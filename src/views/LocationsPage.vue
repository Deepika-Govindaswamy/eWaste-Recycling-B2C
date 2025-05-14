<template>
  <div class="container mx-auto py-12 px-4">
    <h1 class="text-3xl font-bold mb-6">Recycling Locations</h1>
    
    <div class="bg-white p-6 rounded-lg shadow-md mb-8">
      <RecycleSearch @search="handleSearch" />
    </div>
    
    <div v-if="!searchPerformed" class="text-center my-12">
      <div class="text-gray-500 text-lg">Please enter your location to find nearby recycling points</div>
    </div>
    
    <div v-else-if="locations.length > 0">
      <h2 class="text-xl font-bold mb-4">Nearby Recycling Points</h2>
      <div class="grid md:grid-cols-2 gap-6">
        <div v-for="(location, index) in locations" :key="index" class="bg-white p-6 rounded-lg shadow-md">
          <h3 class="text-lg font-bold">{{ location.name }}</h3>
          <p class="text-gray-600 mb-2">{{ location.address }}</p>
          <p class="text-gray-500 text-sm mb-4">{{ location.distance }} km | {{ location.hours }}</p>
          <div class="flex justify-between">
            <span class="text-[#0B7373] text-sm">{{ location.acceptedItems }}</span>
            <button class="text-[#0B7373] hover:text-teal-700 flex items-center">
              <span class="i-heroicons-map-pin w-5 h-5 mr-1"></span>
              Navigate
            </button>
          </div>
        </div>
      </div>
    </div>
    
    <div v-else class="text-center my-12">
      <div class="text-gray-500 text-lg">No recycling points found nearby. Please try another location.</div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import RecycleSearch from '../components/RecycleSearch.vue'

const searchPerformed = ref(false)
const locations = ref([])

const handleSearch = (data) => {
  searchPerformed.value = true
  // Simulate search results
  locations.value = data.results || []
}
</script> 