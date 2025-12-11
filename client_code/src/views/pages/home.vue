<template>
  <div>
    <div class="home_box">
      <!-- 服饰信息推荐 -->
      <div class="recomList_view">
        <div class="recomList_title">
          <span>服饰信息推荐</span>
        </div>
        <div class="recommend_list_one">
          <div
            class="recommend_item animation_box"
            v-for="(item, index) in fushixinxiRecomList"
            :key="index"
            @click="detailClick('fushixinxi', item.id)"
          >
            <div class="recommend_img_box">
              <img
                class="recommend_img"
                v-if="isHttp(item.tupian)"
                :src="item.tupian.split(',')[0]"
                alt=""
              />
              <img
                class="recommend_img"
                v-else
                :src="
                  item.tupian ? $config.url + item.tupian.split(',')[0] : ''
                "
                alt=""
              />
            </div>
            <div class="recommend_content">
              <div class="recommend_title">
                {{ item.mingcheng }}
              </div>
              <div class="recommend_title">
                服装风格：{{ item.fuzhuangfengge }}
              </div>
              <div class="recommend_bottom">
                <div class="recommend_like" v-if="item.thumbsupNumber">
                  <span class="iconfont icon-thumb-up-line1 like_icon"></span>
                  <div class="num">{{ item.thumbsupNumber }}</div>
                </div>
                <div class="recommend_collect" v-if="item.storeupNumber">
                  <el-icon><StarFilled /></el-icon>
                  <div class="num">{{ item.storeupNumber }}</div>
                </div>
                <div class="recommend_clickNum" v-if="item.clickNumber">
                  <el-icon><View /></el-icon>
                  <div class="num">{{ item.clickNumber }}</div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div class="recommend_more_view" @click="moreClick('fushixinxi')">
          <span class="recommend_more_text">查看更多</span>
        </div>
      </div>
      <!-- 文化解说首页展示 -->
      <div class="homeList_view">
        <div class="homeList_title">
          <span>文化解说展示</span>
        </div>
        <div class="home_list_two">
          <mySwiper
            :data="wenhuajieshuoHomeList"
            :type="3"
            :loop="false"
            :navigation="false"
            :pagination="false"
            :paginationType="1"
            :scrollbar="false"
            :slidesPerView="3"
            :spaceBetween="20"
            :autoHeight="false"
            :centeredSlides="false"
            :freeMode="false"
            :effectType="0"
            :direction="horizontal"
            :autoplay="true"
            :slidesPerColumn="1"
          >
            <template #default="scope">
              <div
                class="home_item animation_box"
                @click="detailClick('wenhuajieshuo', scope.row.id)"
              >
                <div class="home_img_box">
                  <img
                    class="home_img"
                    v-if="isHttp(scope.row.tupian)"
                    :src="scope.row.tupian.split(',')[0]"
                    alt=""
                  />
                  <img
                    class="home_img"
                    v-else
                    :src="
                      scope.row.tupian
                        ? $config.url + scope.row.tupian.split(',')[0]
                        : ''
                    "
                    alt=""
                  />
                </div>
                <div class="home_content">
                  <div class="home_title">
                    {{ scope.row.biaoti }}
                  </div>
                </div>
              </div>
            </template>
          </mySwiper>
        </div>
        <div class="homeList_more_view" @click="moreClick('wenhuajieshuo')">
          <span class="homeList_more_text">查看更多</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, getCurrentInstance } from 'vue'
import moment from 'moment'
import { useRouter } from 'vue-router'
const context = getCurrentInstance()?.appContext.config.globalProperties
const router = useRouter()
//服饰信息推荐
const fushixinxiRecomList = ref([])
const getfushixinxiRecomList = () => {
  let autoSortUrl = 'fushixinxi/autoSort'
  if (context?.$toolUtil.storageGet('frontToken')) {
    autoSortUrl = 'fushixinxi/autoSort2'
  }
  let params = {
    page: 1,
    limit: 5,
  }
  context
    ?.$http({
      url: autoSortUrl,
      method: 'get',
      params: params,
    })
    .then((res) => {
      fushixinxiRecomList.value = res.data.data.list
      fushixinxiRecomList.value.forEach((item) => {
        if (!isHttp(item.tupian)) {
          item.imgUrls = item.tupian
            .split(',')
            .map((item) => context.$config.url + item)
        }
      })
    })
}
//文化解说首页展示
const wenhuajieshuoHomeList = ref([])
const getwenhuajieshuoHomeList = () => {
  let params = {
    page: 1,
    limit: 6,
  }
  context
    ?.$http({
      url: 'wenhuajieshuo/list',
      method: 'get',
      params: params,
    })
    .then((res) => {
      wenhuajieshuoHomeList.value = res.data.data.list
      wenhuajieshuoHomeList.value.forEach((item) => {
        if (!isHttp(item.tupian)) {
          item.imgUrls = item.tupian
            .split(',')
            .map((item) => context.$config.url + item)
        }
      })
    })
}
//判断图片链接是否带http
const isHttp = (str) => {
  return str && str.substr(0, 4) == 'http'
}
//跳转详情
const detailClick = (table, id) => {
  router.push(`/index/${table}Detail?id=${id}`)
}
const moreClick = (table) => {
  router.push(`/index/${table}List`)
}
const init = () => {
  //服饰信息推荐
  getfushixinxiRecomList()
  //文化解说首页展示
  getwenhuajieshuoHomeList()
}
init()
</script>

<style lang="scss">
.home_box {
}

// 推荐
.recomList_view {
  .recomList_title {
  }
  // list
  .recommend_list_one {
    .recommend_item {
    }
    .recommend_img_box {
      .recommend_img {
      }
    }
    .recommend_content {
      .recommend_title {
      }
      .recommend_price {
      }
      .recommend_bottom {
        .recommend_like {
          .like_icon {
          }
          .num {
          }
        }
        .recommend_collect {
          .el-icon {
          }
          .num {
          }
        }
        .recommend_clickNum {
          .el-icon {
          }
          .num {
          }
        }
      }
    }
  }
  // list
  // animation
  .animation_box {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box:hover {
  }
  .animation_box img {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box img:hover {
  }
  // animation
  // 更多
  .recommend_more_view {
    .recommend_more_text {
    }
  }
}
// 推荐
// 新闻资讯
.newsList_view {
  .newsList_title {
  }
  // list
  .news_list_one {
    display: flex;
    flex-wrap: wrap;
    .news_item {
      box-shadow: 0 4px 6px rgba(0, 0, 0, 0.3);
      margin: 0 10px 10px;
      background: #fff;
      display: flex;
      width: calc(33% - 20px);
      align-items: center;
      .news_img_box {
        width: 40%;
        font-size: 0;
        .news_img {
          object-fit: cover;
          width: 100%;
          height: 200px;
        }
      }
      .news_content {
        margin: 0 0 0 20px;
        width: calc(60% - 20px);
        .news_title {
          font-weight: bold;
          font-size: 20px;
        }
        .news_text {
          font-size: 14px;
          line-height: 1.5;
        }
        .news_time {
          color: #999;
          width: 100%;
          text-align: right;
        }
      }
    }
  }
  // list
  // animation
  .animation_box {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box:hover {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  .animation_box img {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box img:hover {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  // animation
  // 更多
  .news_more_view {
    .news_more_text {
    }
    .el-icon {
    }
  }
}
// 新闻资讯
// 首页展示
.homeList_view {
  .homeList_title {
  }
  // list
  .home_list_two {
    .home_item {
      .home_img_box {
        .home_img {
        }
      }
      .home_content {
        .home_title {
        }
      }
    }
  }
  // list
  // animation
  .animation_box {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box:hover {
  }
  .animation_box img {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box img:hover {
  }
  // animation
  // 更多
  .homeList_more_view {
    .homeList_more_text {
    }
  }
}
// 首页展示
</style>
<style>
.home_box {
  display: flex;
  flex-direction: column;
}

.homeList_view {
  order: 2;
}

.aboutUs_view {
  order: 3;
}

.recomList_view {
  order: 4;
}

.friendLink {
  order: 5;
}

.newsList_view {
  order: 6;
}

.systemInfo_view {
  order: 7;
}

.onlineMessage {
  order: 8;
}
.recomList_view {
  background: url(http://localhost:8080/traditionalClothing/file/b1014a34abe5404da9aba381ce0e618c.webp);
  padding: 50px calc(50% - 600px);
  position: relative;
  background-size: 100% 100%;
}

.recomList_view .recomList_title {
  width: 100%;
  font-size: 20px;
  color: var(--theme);
  margin: 0 0 30px;
}

.recomList_view .recomList_title span {
  background: url(http://localhost:8080/traditionalClothing/file/80d54ad0af844a5180b36e7219044690.webp);
  background-size: 100% 100%;
  line-height: 44px;
  width: 280px;
  display: inline-block;
  text-align: center;
}

.recomList_view .recommendList {
  display: flex;
  flex-wrap: wrap;
  row-gap: 22px;
  column-gap: 12px;
}

.recomList_view .recommendList .item:first-child {
  min-width: calc(100% - 170px);
  flex: none;
  display: flex;
  align-items: center;
}

.recomList_view .recommendList .item {
  flex: 1;
  min-width: 21%;
  max-width: 25%;
  background: #fff;
  padding: 15px;
  border-radius: 8px;
  cursor: pointer;
}

.recomList_view img {
  width: 100%;
  border-radius: 6px;
}

.recomList_view .content-box {
  display: flex;
  flex-direction: column;
  margin-top: 10px;
  flex: 1;
}

.recomList_view .content-box .title {
  order: 2;
}

.recomList_view .content-box .statistic {
  order: 3;
  display: flex;
  justify-content: space-between;
  margin-top: 10px;
}

.recomList_view .content-box .price {
  color: rgba(217, 0, 0, 1);
  font-size: 16px;
  line-height: 30px;
  border-bottom: 1px dashed rgba(172, 197, 169, 1);
  margin-bottom: 10px;
}

.recomList_view .like {
  display: flex;
  color: rgba(255, 232, 159, 1);
}

.recomList_view .collect {
  display: flex;
  color: rgba(238, 203, 185, 1);
}

.recomList_view .clickNum {
  display: flex;
  color: rgba(172, 197, 169, 1);
}

.recomList_view .img-box {
  height: 180px;
}

.recomList_view img {
  height: 100%;
  width: 100%;
  object-fit: cover;
}

.recomList_view .recommendList .item:first-child .img-box {
  width: 360px;
  height: 240px;
  margin-right: 20px;
}

.recomList_view .recommendList .item:first-child .price {
  border-bottom: none;
}

.recomList_view .recommendList .item:first-child .statistic {
  display: flex;
  justify-content: start;
  column-gap: 30px;
}

.recomList_view .categoryList {
  position: absolute;
  right: calc(50% - 600px);
  width: 140px;
  background: rgba(158, 158, 158, 1);
  line-height: 43px;
  display: grid;
  gap: 1px;
  border: 1px solid rgba(158, 158, 158, 1);
}

.recomList_view .categoryList .item {
  text-align: center;
  border: aliceblue;
  cursor: pointer;
  background: #fff;
  color: rgba(158, 158, 158, 1);
}

.recomList_view .categoryList .item.active {
  background: var(--theme);
  color: #fff;
  position: relative;
  border: none;
}

.recomList_view .categoryList .item.active:before {
  content: '1';
  position: absolute;
  height: 0px;
  width: 0;
  left: -12px;
  top: 12px;
  border-top: 9px solid transparent;
  border-bottom: 9px solid transparent;
  border-left: 0;
  border-right: 12px solid var(--theme);
}

.recomList_view .categoryList .item:nth-child(n + 7) {
  display: none;
}

.recomList_view .recommend_more_view {
  line-height: 36px;
  width: 140px;
  border: 1px solid var(--theme);
  text-align: center;
  color: var(--theme);
  position: absolute;
  right: calc(50% - 600px);
  top: 64px;
  cursor: pointer;
  display: none;
}

.recomList_view .recommend_list_one {
  display: grid;
  grid-template-columns: 2fr 3fr;
  grid-gap: 20px 30px;
}

.recomList_view .recommend_img_box {
  width: 140px;
  height: 106px;
  flex-shrink: 0;
}

.recomList_view .recommend_item {
  background: #fff;
  padding: 20px;
  border-radius: 6px;
  display: flex;
  column-gap: 20px;
}

.recomList_view .recommend_item:nth-child(1) {
  grid-area: 1/1/3/2;
  flex-direction: column;
}

.recomList_view .recommend_price {
  color: rgba(217, 0, 0, 1);
  font-size: 18px;
  line-height: 0;
}

.recomList_view .recommend_title {
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 2;
  overflow: hidden;
  text-overflow: ellipsis;
  width: 100%;
  margin-bottom: auto;
}

.recomList_view .recommend_bottom {
  display: flex;
  flex-direction: row-reverse;
  column-gap: 30px;
}

.recomList_view .recommend_content {
  display: flex;
  flex-direction: column;
  flex: 1;
}

.recomList_view .recommend_like {
  display: flex;
  color: rgba(250, 163, 116, 1);
}

.recomList_view .recommend_collect {
  display: flex;
  color: rgba(217, 208, 178, 1);
}

.recomList_view .recommend_clickNum {
  display: flex;
  color: rgba(109, 135, 106, 1);
}

.recomList_view .recommend_item:nth-child(1) .recommend_img_box {
  width: 100%;
  height: 210px;
}

.recomList_view .recommend_item:nth-child(1) .recommend_title {
  margin: 20px 0;
}

.recomList_view .recommend_item:nth-child(4) .recommend_img_box,
.recomList_view .recommend_item:nth-child(5) .recommend_img_box {
  height: 180px;
}
.homeList_view {
  background: url(http://localhost:8080/traditionalClothing/file/c21a662d025a490489daa09d5bc5e470.webp);
  padding: 100px calc(50% - 600px) 50px;
  position: relative;
  background-size: 100% 100%;
}

.homeList_view .homeList_more_view {
  position: absolute;
  top: 34px;
  right: calc(50% - 600px);
  background: rgba(203, 148, 156, 0.5);
  width: 118px;
  line-height: 36px;
  border-radius: 0;
  color: var(--theme);
  display: flex;
  justify-content: center;
  align-items: center;
  border: 1px solid var(--theme);
}

.homeList_view .homeList_title {
  position: absolute;
  top: 30px;
  background: url(http://localhost:8080/traditionalClothing/file/80d54ad0af844a5180b36e7219044690.webp);
  width: 280px;
  line-height: 44px;
  text-align: center;
  background-size: 100% 100%;
  font-size: 20px;
  color: var(--theme);
}

.homeList_view .home_item {
  background: url(http://localhost:8080/traditionalClothing/file/ebe5c38f17274150ac9e0fb795ea20da.webp);
  padding: 50px 50px 100px;
  background-size: 100% 100%;
  cursor: pointer;
}

.homeList_view img.home_img {
  width: 230px;
  height: 270px;
  border-radius: 6px;
}

.homeList_view .home_content {
  margin-top: 20px;
}

.homeList_view .home_item:hover {
  color: var(--theme);
}
</style>
