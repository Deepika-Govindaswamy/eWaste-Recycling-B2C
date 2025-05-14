import axios from "axios";

// 创建一个Toast服务实例
let toast;

export const setToastInstance = (toastInstance) => {
	toast = toastInstance;
};

// Create axios instance
const request = axios.create({
	baseURL: "/proxy",
	timeout: 15000, // Request timeout
	headers: {
		"Content-Type": "application/json",
		Accept: "application/json",
	},
	withCredentials: true, // 添加跨域请求时携带凭据
});

// Request interceptor
request.interceptors.request.use(
	(config) => {
		// Get token from localStorage
		const token = localStorage.getItem("token");

		// Add token to request header if exists
		if (token) {
			config.headers.Authorization = `Bearer ${token}`;
		}
		return config;
	},
	(error) => {
		return Promise.reject(error);
	}
);

// Response interceptor
request.interceptors.response.use(
	(response) => {
		// 检查HTTP状态码
		if (response.status !== 200) {
			const message = `请求异常: ${response.status} ${response.statusText}`;
			console.error(message);

			// 使用Toast提示错误
			if (toast) {
				toast.add({
					severity: "error",
					summary: "请求错误",
					detail: message,
					life: 3000,
					position: "top-center",
				});
			}
		}

		// 检查响应类型是否为二进制数据
		const contentType = response.headers["content-type"];
		if (response.config.responseType === "arraybuffer" || (contentType && (contentType.includes("image/") || contentType.includes("application/octet-stream")))) {
			console.log("接收到二进制响应数据");
			return response.data; // 直接返回二进制数据，不做处理
		}

		// 处理响应数据
		const res = response.data;

		// 如果响应状态码不是200，且返回的是文字，直接提示文字
		if (response.status !== 200 && typeof res === "string") {
			console.error(`API错误: ${res}`);

			// 使用Toast提示错误
			if (toast) {
				toast.add({
					severity: "error",
					summary: "请求错误",
					detail: res,
					life: 3000,
					position: "top-center",
				});
			}

			return Promise.reject(new Error(res));
		}

		if (res.code && res.code !== 200) {
			const message = res.message || "Unknown error";
			console.error(`API error: ${message}`);

			// 使用Toast提示错误
			if (toast) {
				toast.add({
					severity: "error",
					summary: "API error",
					detail: message,
					life: 3000,
					position: "top-center",
				});
			}

			// 处理401未授权的情况
			if (res.code === 401) {
				localStorage.removeItem("token");
			}

			return Promise.reject(new Error(message));
		}

		return res;
	},
	(error) => {
		let message = error.response?.data || "请求失败";
		if (error.response) {
			switch (error.response.status) {
				case 401:
					message = "User not logged in";
					// 清除token
					localStorage.removeItem("token");
					localStorage.removeItem("user");
					break;
				case 403:
					message = "No permission";
					break;
				case 404:
					message = "resource not found";
					break;
				case 500:
					message = "service error";
					break;
			}
		} else {
			// 处理超时
			if (error.message.includes("timeout")) {
				message = "request timeout, please check the network";
			}
		}

		// 使用Toast提示错误
		if (toast) {
			toast.add({
				severity: "error",
				summary: "request error",
				detail: message,
				life: 3000,
				position: "top-center",
			});
		}

		return Promise.reject(error);
	}
);

// GET request wrapper
export const get = (url, config = {}) => {
	return request({
		method: "get",
		url,
		...config, // 传递配置对象，包括params和responseType等选项
	});
};

// POST request wrapper
export const post = (url, data = {}, config = {}) => {
	return request({
		method: "post",
		url,
		data,
		...config, // 传递配置对象
	});
};

// PUT request wrapper
export const put = (url, data = {}) => {
	return request({
		method: "put",
		url,
		data,
	});
};

// DELETE request wrapper
export const del = (url, params = {}) => {
	return request({
		method: "delete",
		url,
		params,
	});
};

export default request;
