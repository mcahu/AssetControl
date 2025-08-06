import http from "@/utils/http"


export function getAssetList(data) {
  return http.get('/system/asset/list' + data)
}