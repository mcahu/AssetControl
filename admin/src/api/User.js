import request from '@/utils/request'

// 查询系统用户基础信息列表
export function listUser(query) {
  return request({
    url: '/system/user/list',
    method: 'get',
    params: query
  })
}

export function listAllUser(query) {
  return request({
    url: '/system/user/listall',
    method: 'get',
    params: query
  })
}

// 查询系统用户基础信息详细
export function getUser(id) {
  return request({
    url: '/system/user/' + id,
    method: 'get'
  })
}

// 新增系统用户基础信息
export function addUser(data) {
  return request({
    url: '/system/user',
    method: 'post',
    data: data
  })
}

// 修改系统用户基础信息
export function updateUser(data) {
  return request({
    url: '/system/user',
    method: 'put',
    data: data
  })
}

// 删除系统用户基础信息
export function delUser(id) {
  return request({
    url: '/system/user/' + id,
    method: 'delete'
  })
}
