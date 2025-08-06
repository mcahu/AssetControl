import request from '@/utils/request'

// 获取资产归还列表
export function getReturnList(data) {
  return request.get('/system/assignments/list', { params: data })
}

// 获取位置树形结构
export function getLocationTree() {
  return request.get('/system/location/list')
}

// 获取部门树形结构
export function deptList() {
  return request.get('/department/tree')
}

// 获取可归还资产列表
export function getAssetList(data) {
  return request.get('/system/asset/list',{params:data})
}

// 新增资产归还记录
export function addReturn(data) {
  return request.post('/system/assignments', data)
}

// 获取资产归还详情
export function getReturnDetail(data) {
  return request.get('/system/assignments/detailAll',{ params: data } )
}


// 删除资产归还记录
export function deleteReturn(id) {
  return request.delete(`/system/returns/delete/${id}`)
}

// 编辑资产归还记录
export function editReturn(data) {
  return request.put('/system/returns/edit', data)
}

