<script lang="ts" setup>
import {storeToRefs} from 'pinia'
import {useTagStore} from '@/stores/tag'
import {useRoute,useRouter} from "vue-router"
const tagStore = useTagStore()
const {tagList} = storeToRefs(tagStore)
const route = useRoute()
const router = useRouter()
console.log(route.path,88)


const isActive = (tag) => {
  return route.matched.some(match => {
    return match.path === tag.path
  })
}

const goMenu = (tag) => {
  console.log(tag, 112233)
  router.push(tag.path)
}

/**
 * 关闭标签页的方法。
 * 
 * 此方法用于处理关闭标签页的逻辑，具体步骤如下：
 * 1. 检查要关闭的标签页是否为当前激活的标签页。
 * 2. 调用 `tagStore` 中的 `removeTag` 方法来删除指定索引的标签页，同时传入该标签页是否为当前激活状态的信息。
 * 
 * @param {Object} tag - 要关闭的标签对象，包含标签的相关信息，如路径、元数据等。
 * @param {number} index - 要关闭的标签在标签列表中的索引位置。
 */
const closePage = (tag, index) => {
  // 判断当前路由的路径是否与要关闭的标签的路径相同，以此判断该标签是否为当前激活的标签页
  const isCurrent = route.path === tag.path;
  
  // 调用 tagStore 中的 removeTag 方法，传入要删除的标签的索引以及该标签是否为当前激活状态的信息，以执行删除标签的操作
  tagStore.removeTag(index, isCurrent);
}

const handleClickIndexTag = () => {
  router.push('/')
}
</script>

<template>
    <div class="tag-box">
      <el-tag type="info" effect="plain" class="index-tag" @click="handleClickIndexTag">
        首页
      </el-tag>
      <el-tag class="el-tag" type="info" v-for="(tag,index) in tagList" :key="tag.url"  effect="plain"  @click="goMenu(tag)" @close="closePage(tag,index)" closable :class="isActive(tag) ? 'success' : 'info'">
        {{ tag.meta.title }}
      </el-tag>
    </div>
</template>

<style lang="less" scoped>
.tag-box {
  width: 95%;
  display: flex;
  flex-wrap: nowrap;
  overflow-x: auto;
  margin-top: 10px;
  scrollbar-width: none; /* Firefox */
  &::-webkit-scrollbar {
    display: none; /* Chrome/Safari */
  }

  .el-tag {
    padding: 12px 8px;
    margin-right: 10px;
    color: #495060;
    border: 1px solid #e5e7ea;
  }

  .el-tag.success {
    color: #fff;
    background: #4297ff;
    border: 1px solid #4297ff;
  }

  :deep(.el-tag.success .el-tag__close) {
    color: #fff !important;
  }

  :deep(.el-tag.success .el-tag__close svg) {
    fill: #fff !important;
  }

  .el-tag.info {
    color: #495060;
    background: #fdfdfd;
  }
}
.index-tag {
  cursor: pointer;

  &:hover {
    color: #67c23a;
  }
}
</style>



