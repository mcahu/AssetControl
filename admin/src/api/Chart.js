import request from '@/utils/request'

// 获取资产分类统计数据
export function getAssetData() {
  return request.get('/system/statistic/assetCategoryStats')
}

// 获取部门资产统计数据
export function getDeptCountData() {
  return request.get('/system/statistic/assetDeptStats')
}

// 获取资产位置统计数据
export function getAssetLocationData() {
  return request.get('/system/statistic/assetLocationStats')
}

// 获取资产状态统计数据
export function getAssetStatusData() {
  return request.get('/system/statistic/assetStatusStats')
}





