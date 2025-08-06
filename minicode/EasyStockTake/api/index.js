import http from "@/utils/http"

/*资产列表*/
export function getAssetList(data) {
  return http.get(`/system/asset/list`,{
    params:{
      ...data
    }
  })
}