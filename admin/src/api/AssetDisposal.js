import request from '@/utils/request'

// 获取位置树形结构
export function getLocationTree() {
  return request.get('/system/location/list')
}

// 获取部门树形结构
export function deptList() {
  return request.get('/department/tree')
}

// 获取闲置资产列表(分页)
export function getAssetList(data) {
  return request.get('/system/asset/page',{params:data})
}

// 获取借用人数据
export function getBorrowerPersonList(data) {
  return request.get('/system/user/list',{params:data})
}

// 根据借用人名称查询借用人所在部门
export function getBorrowerDept(userId) {
  return request.get(`/system/user/${userId}`)
}





// 获取处置列表
export function getDisposalList(data) {
  return request.get('/system/disposal/list',{ params: data })
}

// 新增资产处置单
export function addDisposal(data) {
  return request.post('/system/disposal', data)
}

// 获取资产处置单详情
export function getDisposalDetail(data) {
  return request.get('/system/disposal/detail', { params: data })
}






