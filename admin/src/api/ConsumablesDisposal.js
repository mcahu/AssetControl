import request from '@/utils/request'

// 获取位置树形结构
export function getWareHouse() {
    return request.get('/system/materialRepository/list')
}

// 获取处置列表
export function getDisposalList(data) {
    return request.get('/system/materialDisposal/list',{ params: data })
}

// 新增耗材处置单
export function addDisposal(data) {
    return request.post('/system/materialDisposal', data)
}

// 查询耗材处置单和详情
export function getDisposalMaterialDetail(disposalId) {
    return request.get(`/system/materialDisposal/detail/${disposalId}`)
}

// 查询耗材处置单和详情
export function deleteConsumablesDisposal(disposalId) {
    return request.delete(`/system/materialDisposal/${disposalId}`)
}
