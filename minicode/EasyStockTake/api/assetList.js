import http from "@/utils/http"

/*资产列表(分页)*/
export function getAssetListPage(page) {
  return http.get(`/system/asset/page`,{
    params:{
      ...page
    }
  })
}