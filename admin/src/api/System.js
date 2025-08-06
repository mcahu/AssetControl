import request from "@/utils/request";
/*登录接口*/
export const login=(data)=>{
    return request.post("/system/login",data)
}

/*退出登录接口*/

export const logout=()=>{
    return request.post("/system/logout")
}