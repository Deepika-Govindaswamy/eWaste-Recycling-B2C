import { post, get, put } from "@/utils/request";
import qs from "qs";

/**
 * User login
 * @param {string} username - Username
 * @param {string} password - Password
 */
export const loginAPI = (email, password) => {
	return post(
		"/deviceOwner/login",
		{
			email,
			password,
		},
		{
			withCredentials: true, // 确保登录请求特别强调携带凭据
		}
	);
};

// register
/**
 * Register device owner
 * @param {Object} data - Registration parameters
 * @param {string} data.email - Owner email
 */
export const registerOwner = (data) => {
	return post("/deviceOwner/registerOwner", data);
};

export const generateQrAPI = (deviceOwnerId, recycle) => {
	return get("/generate-qr?deviceOwnerId=" + deviceOwnerId + "&recycle=" + recycle);
};

// 获取当前用户信息
export const getCurrentUser = (userId) => {
	return get(`/deviceOwner/currentUser?userId=${userId}`);
};

// 修改用户名
export const updateUsername = (userId, username) => {
	return put(`/deviceOwner/setUsername?userId=${userId}&username=${username}`);
};

// 更新用户资料
export const updateUserProfile = (userId, profileData) => {
	return put(`/deviceOwner/updateProfile?userId=${userId}`, profileData);
};

// 修改用户密码
export const changePassword = (email, oldPassword, newPassword) => {
	return put(`/deviceOwner/changePassword?email=${email}&oldPassword=${oldPassword}&newPassword=${newPassword}`);
};

/**
 * 提交设备回收信息
 * @param {Object} deviceData - 设备信息
 * @param {number} deviceData.userid - 用户ID
 * @param {string} deviceData.classification - 分类(recycle)
 * @param {string} deviceData.type - 设备类型
 * @param {string} deviceData.brand - 品牌
 * @param {string} deviceData.name - 设备名称
 * @param {string} deviceData.color - 颜色
 * @param {string} deviceData.storage - 存储容量
 * @param {string} deviceData.grade - 成色等级(A,B,C,D)
 * @param {number} deviceData.suggestedPrice - 建议价格
 */
export const saveDeviceRecycle = (deviceData) => {
	const queryString = qs.stringify(deviceData);
	return post(`/api/device-recycle/save-device?${queryString}`);
};

/**
 * 计算数据检索服务价格
 * @param {Object} retrievalData - 数据检索服务参数
 * @param {string} retrievalData.dataType - 数据类型(Files, Media, Full Backup)
 * @param {string} retrievalData.dataSize - 数据大小(Small, Medium, Large, Huge)
 * @param {string} retrievalData.storageDuration - 存储期限(Standard, Express, Longer, Longest)
 * @returns {Promise} - 返回包含价格的Promise
 */
export const calculateDataRetrievalPrice = (retrievalData) => {
	const queryString = qs.stringify(retrievalData);
	return post(`/api/data-retrieval/calculate-price?${queryString}`);
};

// 获取所有设备类型选项
export const getDeviceTypes = () => {
	return get("/api/device-recycle/gettypes");
};

//, 根据类型获取品牌选项
export const getDeviceBrands = (type) => {
	return get(`/api/device-recycle/getbrands?type=${type}`);
};

// 根据类型和品牌获取设备名称选项
export const getDeviceNames = (type, brand) => {
	return get(`/api/device-recycle/getnames?type=${type}&brand=${brand}`);
};

// 根据类型、品牌和名称获取颜色选项
export const getDeviceColors = (type, brand, name) => {
	return get(`/api/device-recycle/getcolors?type=${type}&brand=${brand}&name=${name}`);
};

// 根据类型、品牌、名称和颜色获取存储选项
export const getDeviceStorages = (type, brand, name, color) => {
	return get(`/api/device-recycle/getstorages?type=${type}&brand=${brand}&name=${name}&color=${color}`);
};

/**
 * 计算设备回收价格
 * @param {string} type - 设备类型
 * @param {string} brand - 品牌
 * @param {string} name - 设备名称
 * @param {string} color - 颜色
 * @param {string} storage - 存储容量
 * @param {string} grade - 成色等级(A,B,C,D)
 * @returns {Promise} - 返回包含价格的Promise
 */
export const calculateRecyclePrice = (type, brand, name, color, storage, grade) => {
	return get(`/api/device-recycle/calculate-price?type=${type}&brand=${brand}&name=${name}&color=${color}&storage=${storage}&grade=${grade}`);
};

/**
 * 确认设备回收订单
 * @param {number} deviceId - 设备ID
 * @returns {Promise} - 返回确认结果的Promise
 */
export const confirmRecycleOrder = (deviceId) => {
	return post(`/api/recycle-orders/qr/${deviceId}/confirm`);
};

/**
 * 生成设备回收二维码
 * @param {number} deviceOwnerId - 设备所有者ID
 * @param {number} deviceId - 设备ID
 * @returns {Promise} - 返回二维码数据的Promise
 */
export const generateDeviceQrCode = (deviceOwnerId, deviceId) => {
	return get(`/api/qr/generate?deviceOwnerId=${deviceOwnerId}&deviceId=${deviceId}`);
};

/**
 * 保存设备回收信息
 * @param {Object} deviceData - 设备信息对象
 * @returns {Promise} - 返回保存结果的Promise，包含设备ID
 */
export const saveRecycleDevice = (deviceData) => {
	deviceData.price = deviceData.suggestedPrice;
	const queryString = qs.stringify(deviceData);
	return post(`/api/device-recycle/save-device?${queryString}`);
};

/**
 * 获取设备二维码信息
 * @param {number} userId - 用户ID
 * @param {number} deviceId - 设备ID
 * @returns {Promise} - 返回设备和用户详细信息
 */
export const getQrInfo = (userId, deviceId) => {
	return get(`/api/qr/info?deviceOwnerId=${userId}&deviceId=${deviceId}`);
};

/**
 * 获取用户订单列表
 * @param {number} userId - 用户ID
 * @returns {Promise} - 返回用户订单列表
 */
export const getUserOrders = () => {
	return get(`/api/recycle-orders/qr`);
};

/**
 * 获取未知类型设备的订单列表
 * @returns {Promise} - 返回未知类型设备的订单列表
 */
export const getUnknownOrders = () => {
	return get(`/api/recycle-orders/unknown`);
};

/**
 * 通过订单号搜索Recycle类型订单
 * @param {string} orderNumber - 订单号
 * @returns {Promise} - 返回订单详情
 */
export const searchRecycleOrder = (orderNumber) => {
	return get(`/api/recycle-orders/qr/${orderNumber}`);
};
export const getRecycleByUserIdOrder = (userId) => {
	return get(`/api/recycle-orders/by-device-owner/${userId}`);
};

/**
 * 通过订单号搜索Unknown类型订单
 * @param {string} orderNumber - 订单号
 * @returns {Promise} - 返回订单详情
 */
export const searchUnknownOrder = (orderNumber) => {
	return get(`/api/recycle-orders/unknown/${orderNumber}`);
};
export const getUnknownByUserId = (userId) => {
	return get(`/api/recycle-orders/unknown/by-device-owner/${userId}`);
};

/**
 * 获取数据服务类型订单列表
 * @returns {Promise} - 返回数据服务订单列表
 */
export const getDataOrders = () => {
	return get(`/api/data-orders`);
};

/**
 * 通过订单号搜索数据服务类型订单
 * @param {string} orderNumber - 订单号
 * @returns {Promise} - 返回订单详情
 */
export const searchDataOrder = (orderNumber) => {
	return get(`/api/data-orders/by-order-number/${orderNumber}`);
};

export const getDataOrderByUserId = (userId) => {
	return get(`/api/data-orders/by-device-owner/${userId}`);
};

/**
 * 请求数据检索服务
 * @param {Object} requestData - 请求数据
 * @param {number} requestData.deviceOwnerId - 设备所有者ID
 * @param {string} requestData.deviceName - 设备名称
 * @param {string} requestData.dataType - 数据类型
 * @param {string} requestData.dataSize - 数据大小
 * @param {string} requestData.storageDuration - 存储期限
 * @param {number} requestData.price - 价格
 * @returns {Promise} - 返回请求结果的Promise
 */
export const requestDataRetrievalService = (requestData) => {
	const queryString = qs.stringify(requestData);
	return post(`/api/data-retrieval/request-service?${queryString}`);
};

export const uploadUnknownDeviceJSON = (userId, data) => {
	return post(`/api/unknown-device/upload-local?userId=${userId}`, data);
};
export const testCookieAPI = () => {
	return get(`/deviceOwner/test-cookie`);
};

export const sendEmailAPI = (firstName, lastName, email) => {
	return post(`/subscription/subscribe?firstName=${firstName}&lastName=${lastName}&email=${email}`);
};

export const getDataOrderDetail = (orderNumber) => {
	return get(`/api/data-retrieval/order/${orderNumber}`);
};

export const paySuccessSendEmailAPI = (email, orderNumber) => {
	return post(`/subscription/send-secure-link?email=${email}&orderNumber=${orderNumber}`);
};

