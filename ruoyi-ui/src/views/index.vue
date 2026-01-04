<template>
  <div class="dashboard-editor-container">
    <el-row :gutter="40" class="panel-group">
      <el-col :xs="12" :sm="12" :lg="12" class="card-panel-col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-people">
            <i class="el-icon-user-solid card-panel-icon" />
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">今日访客数</div>
            <div class="card-panel-num">{{ stats.todayCount }}</div>
          </div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="12" :lg="12" class="card-panel-col">
        <div class="card-panel">
          <div class="card-panel-icon-wrapper icon-message">
            <i class="el-icon-s-home card-panel-icon" />
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">当前在场人数</div>
            <div class="card-panel-num">{{ stats.currentCount }}</div>
          </div>
        </div>
      </el-col>
    </el-row>

    <el-row style="background:#fff;padding:16px 16px 0;margin-bottom:32px;">
      <div id="mainChart" style="width: 100%;height:400px;"></div>
    </el-row>
  </div>
</template>

<script>
import * as echarts from 'echarts'; // 引入ECharts
import { getDashboardStats } from "@/api/visitor/record";

export default {
  name: "Index",
  data() {
    return {
      stats: {
        todayCount: 0,
        currentCount: 0
      },
      chart: null
    };
  },
  mounted() {
    this.getStats();
    window.addEventListener('resize', () => {
          this.chart && this.chart.resize();
        });
  },
  activated() {
      this.getStats();
    },
  methods: {
    getStats() {
      getDashboardStats().then(response => {
        this.stats = response; // 这里会自动解构 todayCount 和 currentCount
        if (this.chart) {
                    this.chart.setOption({
                        series: [{
                            data: [
                                { value: this.stats.currentCount, name: '当前在场' },
                                { value: Math.max(0, this.stats.todayCount - this.stats.currentCount), name: '已离开' }
                            ]
                        }]
                    });
                } else {
                    this.initChart();
                }
              });
            },
initChart() {
  this.chart = echarts.init(document.getElementById('mainChart'));
  this.chart.setOption({
    title: { text: '今日访客状态', left: 'center' },
    tooltip: { trigger: 'item' },
    // 1. 在这里自定义颜色数组 [绿色, 灰色]
    color: ['#13ce66', '#909399'],
    legend: { orient: 'vertical', left: 'left' },
    series: [
      {
        name: '访问情况',
        type: 'pie',
        radius: ['40%', '70%'], // 变成环形图，更好看
        avoidLabelOverlap: false,
        itemStyle: {
          borderRadius: 10,
          borderColor: '#fff',
          borderWidth: 2
        },
        data: [
          // 2. 确保数据对应颜色顺序
          {
              value: this.stats.todayCount - this.stats.todayLeftCount,
              name: '当前在场'
            },
          // 计算已离开人数（防止出现负数）
          {
              value: this.stats.todayLeftCount,
              name: '已离开'
            }
        ]
      }
    ]
  });
}
  }
};
</script>

<style lang="scss" scoped>
.dashboard-editor-container {
  padding: 32px;
  background-color: rgb(240, 242, 245);
  position: relative;

  .panel-group {
    margin-top: 18px;
    .card-panel-col {
      margin-bottom: 32px;
    }
    .card-panel {
      height: 108px;
      cursor: pointer;
      font-size: 12px;
      position: relative;
      overflow: hidden;
      color: #666;
      background: #fff;
      box-shadow: 4px 4px 40px rgba(0, 0, 0, .05);
      border-color: rgba(0, 0, 0, .05);

      .card-panel-icon-wrapper {
        float: left;
        margin: 14px 0 0 14px;
        padding: 16px;
        transition: all 0.38s ease-out;
        border-radius: 6px;
      }
      .card-panel-icon {
        float: left;
        font-size: 48px;
      }
      .card-panel-description {
        float: right;
        font-weight: bold;
        margin: 26px 26px 26px 0;
        .card-panel-text {
          line-height: 18px;
          color: rgba(0, 0, 0, 0.45);
          font-size: 16px;
          margin-bottom: 12px;
        }
        .card-panel-num {
          font-size: 20px;
        }
      }
    }
  }
}
</style>
