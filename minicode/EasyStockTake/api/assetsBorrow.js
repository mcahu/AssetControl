import http from "@/utils/http"

// 根据用户id获取所在部门
export function getBorrowerDept(userId) {
  return http.get(`/system/user/${userId}`)
}

// 获取位置树形结构
export function getLocationTree() {
  return http.get(`/system/location/list`)
}


/*资产列表(分页)*/
export function getAssetListPage(page) {
  return http.get(`/system/asset/page`,{
    params:{
      ...page
    }
  })
}

// 新增资产借出单
export function borrowAsset(data) {
  return http.post(`/system/assignments/addAssetBorrow`,{
    ...data
  })
}



// 获取部门树形结构
export function getDeptTree() {
  return http.get(`/department/tree`)
}
// 新增资产退还单
export function returnAsset(data) {
  return http.post(`/system/assignments`,{
    ...data
  })
}