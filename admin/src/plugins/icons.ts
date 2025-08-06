// 全局注册图标组件 待使用
import {
  Search,
  Refresh,
  Edit,
  Delete,
} from '@element-plus/icons-vue'

import type { App } from 'vue'

export default {
  install: (app: App) => {
    app.component('Search', Search)
    app.component('Refresh', Refresh)
    app.component('Edit', Edit)
    app.component('Delete', Delete)
  }
}