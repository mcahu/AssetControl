import http from "@/utils/http"

// 根据用户id获取所在部门
export function getBorrowerDept(userId) {
  return http.get(`/system/user/${userId}`)
}