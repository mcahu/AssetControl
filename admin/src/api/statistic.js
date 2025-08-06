import request from '@/utils/request'

export function getInventoryWarning() {
    return request({
        url: '/system/statistic/inventoryWarning',
        method: 'get'
    })
}