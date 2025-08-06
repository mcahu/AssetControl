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

// 获取借用人所在公司
export function getBorrowerCompanyList() {
  return request.get('/system/borrowers/companyList')
}

// 获取借用人所在部门
export function getBorrowerDepartmentList() {
  return request.get('/system/borrowers/departmentList')
}

// 获取借用列表
export function getBorrowerList(data) {
  return request.get('/system/assignments/list',{ params: data })
}

// 新增资产借出单
export function addBorrower(data) {
  return request.post('/system/assignments', data)
}

// 获取资产借出单详情
export function getBorrowerDetail(data) {
  return request.get('/system/assignments/detail', { params: data })
}


//获取耗材借出单详情 
export function getBorrowerMaterialDetail(data) {
  return request.get('/system/assignments/materialDetail', { params: data })
}

// 获取耗材出库列表
export function getMaterialBorrowerList(data) {
  return request.get('/system/assignments/materialList',{ params: data })
}
