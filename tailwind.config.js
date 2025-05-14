/** @type {import('tailwindcss').Config} */
export default {
  content: [
    "./index.html",
    "./src/**/*.{vue,js,ts,jsx,tsx}",
  ],
  theme: {
    extend: {
      fontFamily: {
        'comic': ['ComicSansBold', 'Negreta'],
        'comic-none': ['ComicSansBold', 'sans-serif']
      },
    },
  },
  plugins: [],
} 