import request from '@/utils/request'


// 获取流程模板列表
export function getProcessTemplateList() {
  return request.get('/process/template/list')
}

// 添加流程模板
export function addProcessTemplate(data) {
  return request.post('/process/template', data,{
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

// 删除流程模板
export function deleteProcessTemplate(id) {
  return request.delete(`/process/template/${id}`)
}

// 查找流程模板详情
export function getProcessTemplateDetail(id) {
  return request.get(`/process/template/${id}`)
}

// 修改流程模板
export function updateProcessTemplate(data) {
  return request.put(`/process/template`,data)
}

// 查找流程文件
export function getBpmnFile(id,type) {
  return request.get(`/process/template/getBpmnFile/${id}/${type}`)
}




