<script setup>
import { onMounted } from 'vue';
import axios from 'axios';
import { Chart, registerables } from 'chart.js';
import { useTokenStore } from '@/stores/token.js'

Chart.register(...registerables);
const useStore = useTokenStore();
const userInfo = JSON.parse(useStore.token);
const adminId = userInfo.id// 替换为实际 ID
const startTime = '2025-04-01T00:00:00';
const endTime = '2025-04-30T23:59:59';

onMounted(async () => {
  const response = await axios.get(`/api/admin/${adminId}/orders/statistics`, {
    params: { startTime, endTime }
  });

  const data = response.data;

  // 折线图：每日订单
  const lineCtx = document.getElementById('lineChart');
  new Chart(lineCtx, {
    type: 'line',
    data: {
      labels: data.ordersOverTime.map(p => new Date(p.date).toLocaleDateString()),
      datasets: [{
        label: '每日订单数量',
        data: data.ordersOverTime.map(p => p.count),
        borderColor: 'blue',
        fill: false
      }]
    }
  });

  // 饼图：设备类型
  const deviceCtx = document.getElementById('devicePieChart');
  new Chart(deviceCtx, {
    type: 'pie',
    data: {
      labels: Object.keys(data.countByDeviceType),
      datasets: [{
        data: Object.values(data.countByDeviceType),
        backgroundColor: ['#FF6384', '#36A2EB', '#FFCE56', '#4CAF50']
      }]
    }
  });

  // 柱状图：服务类型
  const serviceCtx = document.getElementById('serviceBarChart');
  new Chart(serviceCtx, {
    type: 'bar',
    data: {
      labels: Object.keys(data.countByServiceType),
      datasets: [{
        label: '服务类型订单数',
        data: Object.values(data.countByServiceType),
        backgroundColor: '#8E44AD'
      }]
    }
  });

  // 柱状图：订单状态
  const stateCtx = document.getElementById('stateBarChart');
  new Chart(stateCtx, {
    type: 'bar',
    data: {
      labels: Object.keys(data.countByOrderState),
      datasets: [{
        label: '订单状态分布',
        data: Object.values(data.countByOrderState),
        backgroundColor: '#F39C12'
      }]
    }
  });
});
</script>
<template>
    <el-card class="page-container">
        <template #header>
            <div class="header">
                <span>Statistic</span>
            </div>
        </template>
        <div>
    
    <!-- 折线图：每日订单 -->
    <canvas id="lineChart" class="my-4"></canvas>

    <!-- 饼图：设备类型 -->
    <canvas id="devicePieChart" class="my-4"></canvas>

    <!-- 柱状图：服务类型 -->
    <canvas id="serviceBarChart" class="my-4"></canvas>

    <!-- 柱状图：订单状态 -->
    <canvas id="stateBarChart" class="my-4"></canvas>
  </div>
    </el-card>
</template>

<style lang="scss" scoped>
.page-container {
    min-height: 100%;
    box-sizing: border-box;

    .header {
        display: flex;
        align-items: center;
        justify-content: space-between;
    }
}
</style>