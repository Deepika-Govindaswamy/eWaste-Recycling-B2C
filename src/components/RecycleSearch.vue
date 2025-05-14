<template>
  <div class="w-full max-w-4xl mx-auto bg-white rounded-full p-2 shadow-lg flex">
    <div class="text-gray-700 px-4 py-2 flex-shrink-0">
      {{ label }}
    </div>
    <input 
      v-model="searchText" 
      type="text" 
      :placeholder="placeholder" 
      class="flex-1 px-4 py-2 outline-none rounded-l-full"
      @keyup.enter="handleSearch"
    />
    <button 
      class="bg-teal-400 text-white px-6 py-2 rounded-full flex items-center gap-2 hover:bg-teal-500 transition-colors"
      @click="handleSearch"
    >
      <MagnifyingGlassIcon class="w-5 h-5" />
      {{ buttonText }}
    </button>
  </div>
  <div v-if="searchResults.length > 0" class="mt-4 bg-white rounded-lg shadow-lg p-4 max-w-4xl mx-auto">
    <h3 class="text-lg font-bold mb-2">Search Results</h3>
    <ul class="divide-y">
      <li v-for="(result, index) in searchResults" :key="index" class="py-3 flex justify-between">
        <div>
          <p class="font-medium">{{ result.name }}</p>
          <p class="text-gray-600 text-sm">{{ result.address }}</p>
          <p class="text-gray-500 text-xs mt-1">{{ result.distance }} km | {{ result.acceptedItems }}</p>
        </div>
        <button class="text-[#0B7373] hover:text-teal-700 flex items-center">
          <MapPinIcon class="w-5 h-5 mr-1" />
          View on Map
        </button>
      </li>
    </ul>
  </div>
  <div v-if="isSearching" class="mt-4 text-center">
    <ArrowPathIcon class="w-8 h-8 text-[#0B7373] animate-spin inline-block" />
    <p class="mt-2 text-gray-600">Searching for nearby recycling points...</p>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { MagnifyingGlassIcon, MapPinIcon, ArrowPathIcon } from '@heroicons/vue/24/outline'

const props = defineProps({
  label: {
    type: String,
    default: 'Find your nearest donation or recycling point'
  },
  placeholder: {
    type: String,
    default: 'Enter an address or postcode'
  },
  buttonText: {
    type: String,
    default: 'Search'
  }
})

const emit = defineEmits(['search', 'select-location'])

const searchText = ref('')
const isSearching = ref(false)
const searchResults = ref([])

// Mock search functionality
const handleSearch = async () => {
  if (!searchText.value.trim()) return
  
  isSearching.value = true
  searchResults.value = []
  
  // Simulate API request delay
  await new Promise(resolve => setTimeout(resolve, 1500))
  
  // Mock search results
  searchResults.value = [
    {
      name: 'Green Recycling Center',
      address: '123 Main St, Anytown',
      distance: '1.2',
      acceptedItems: 'Electronics, Batteries, Cables'
    },
    {
      name: 'Eco Disposal Station',
      address: '456 High St, Othertown',
      distance: '3.5',
      acceptedItems: 'Computers, Phones, Appliances'
    },
    {
      name: 'Recycle Resource Point',
      address: '789 Park Ave, Somewhere',
      distance: '5.8',
      acceptedItems: 'All Electronic Devices'
    }
  ]
  
  isSearching.value = false
  emit('search', { query: searchText.value, results: searchResults.value })
}
</script> 