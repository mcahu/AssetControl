import request from '@/utils/request'

// 查询资产盘点记录列表
export function listRecords(query) {
  return request({
    url: '/check/records/list',
    method: 'get',
    params: query
  })
}

// 查询资产盘点记录详细
export function getRecords(id) {
  return request({
    url: '/check/records/' + id,
    method: 'get'
  })
}

// 新增资产盘点记录
export function addRecords(data) {
  return request({
    url: '/check/records',
    method: 'post',
    data: data
  })
}

// 修改资产盘点记录
export function updateRecords(data) {
  return request({
    url: '/check/records',
    method: 'put',
    data: data
  })
}

// 删除资产盘点记录
export function delRecords(id) {
  return request({
    url: '/check/records/' + id,
    method: 'delete'
  })
}
