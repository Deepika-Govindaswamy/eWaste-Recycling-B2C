import { ref } from 'vue';

// 创建一个可响应的全局加载状态，确保初始值为false
const isLoading = ref(false);
const loadingMessage = ref('');

// 添加一个计数器来跟踪嵌套的加载调用
let loadingCounter = 0;

// 清除所有状态的函数 - 内部使用
const _clearAll = () => {
  loadingCounter = 0;
  isLoading.value = false;
  loadingMessage.value = '';
};

// 确保应用一启动就调用
_clearAll();

/**
 * 全局加载状态管理服务
 */
export const LoadingService = {
  /**
   * 显示全局加载状态
   * @param {string} message 可选加载消息
   */
  show(message = '') {
    loadingCounter++;
    loadingMessage.value = message;
    isLoading.value = true;
  },

  /**
   * 隐藏全局加载状态
   */
  hide() {
    loadingCounter = Math.max(0, loadingCounter - 1);
      isLoading.value = false;
      loadingMessage.value = '';
  },

  /**
   * 强制隐藏加载状态，无论计数器状态如何
   */
  forceHide() {
    _clearAll();
  },

  /**
   * 获取当前加载状态
   * @returns {boolean} 当前是否正在加载
   */
  isLoading() {
    return isLoading.value;
  },

  /**
   * 获取当前加载消息
   * @returns {string} 当前加载消息
   */
  getMessage() {
    return loadingMessage.value;
  },
  
  /**
   * 获取当前加载计数器
   * @returns {number} 当前加载计数器
   */
  getCounter() {
    return loadingCounter;
  }
};

/**
 * 全局加载状态的响应式对象
 */
export const loading = {
  isLoading,
  message: loadingMessage
};

/**
 * 用于包装异步函数的工具方法，自动显示和隐藏加载状态
 * @param {Function} fn 要执行的异步函数
 * @param {string} message 可选的加载消息
 * @returns {Promise} 异步函数的执行结果
 */
export const withLoading = async (fn, message = '') => {
  let result;
  try {
    LoadingService.show(message);
    result = await fn();
    return result;
  } catch (error) {
    console.error('Error in withLoading:', error);
    throw error;
  } finally {
    LoadingService.hide();
  }
};

/**
 * 重置所有加载状态
 * 在应用启动、路由变化或需要强制重置时调用
 */
export const resetLoading = () => {
  _clearAll();
};

// 暴露一个全局方法用于调试
if (typeof window !== 'undefined') {
  window.__resetLoading = resetLoading;
}

export default LoadingService; 