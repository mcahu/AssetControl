import http from "@/utils/http"

// 根据用户id获取所在部门
export function getFixDept(userId) {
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

/*新增资产维修*/
export function repairAsset(data) {
  return http.post(`/system/repair`,{
    ...data
  })
}

