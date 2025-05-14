import { defineConfig, loadEnv } from "vite";
import vue from "@vitejs/plugin-vue";
import path from "path";

// https://vitejs.dev/config/
export default defineConfig(({ command, mode }) => {
	// 根据当前工作目录中的 `mode` 加载 .env 文件
	// 设置第三个参数为 '' 来加载所有环境变量，而不管是否有 `VITE_` 前缀。
	const env = loadEnv(mode, process.cwd(), "");

	return {
		plugins: [vue()],
		resolve: {
			alias: {
				"@": path.resolve(__dirname, "./src"),
			},
		},
		server: {
			host: "0.0.0.0",
			port: 5000,
			open: true,
			proxy: {
				// 使用代理，当请求到/api时，会将请求代理到目标服务器
				"/proxy": {
					target: "http://api.ewaste.cc:8081",
					// target: "http://localhost:8081",
					changeOrigin: true,
					rewrite: (path) => path.replace(/^\/proxy/, ""),
				},
			},
			allowedHosts: ["ewaste.cc"],
		},
		build: {
			// 生产环境打包配置
			outDir: "dist",
			assetsDir: "assets",
			// 小于此阈值的导入或引用资源将内联为 base64 编码，以避免额外的http请求
			assetsInlineLimit: 4096,
		},
	};
});
