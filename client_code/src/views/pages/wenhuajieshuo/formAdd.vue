<template>
  <div class="edit_view" :style="{}">
    <div class="breadcrumb-wrapper" style="width: 100%">
      <div class="bread_view">
        <el-breadcrumb separator="—" class="breadcrumb">
          <el-breadcrumb-item class="first_breadcrumb" :to="{ path: '/' }"
            >首页</el-breadcrumb-item
          >
          <el-breadcrumb-item
            class="second_breadcrumb"
            v-for="(item, index) in breadList"
            :key="index"
            >{{ item.name }}</el-breadcrumb-item
          >
        </el-breadcrumb>
      </div>
    </div>
    <el-form
      ref="formRef"
      :model="form"
      class="add_form"
      label-width="120px"
      :rules="rules"
    >
      <el-row>
        <el-col :span="12">
          <el-form-item label="标题" prop="biaoti">
            <el-input
              class="list_inp"
              v-model="form.biaoti"
              placeholder="标题"
              type="text"
              :readonly="!isAdd || disabledForm.biaoti ? true : false"
            />
          </el-form-item>
        </el-col>

        <el-col :span="12">
          <el-form-item label="图片" prop="tupian">
            <uploads
              :disabled="!isAdd || disabledForm.tupian ? true : false"
              action="file/upload"
              tip="请上传图片"
              style="width: 100%; text-align: left"
              :fileUrls="form.tupian ? form.tupian : ''"
              @change="tupianUploadSuccess"
            >
            </uploads>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="视频" prop="shipin">
            <uploads
              :disabled="!isAdd || disabledForm.shipin ? true : false"
              type="file"
              action="file/upload"
              tip="请上传视频"
              :limit="1"
              style="width: 100%; text-align: left"
              :fileUrls="form.shipin ? form.shipin : ''"
              @change="shipinUploadSuccess"
            >
            </uploads>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="发布时间" prop="fabushijian">
            <el-date-picker
              class="list_date"
              v-model="form.fabushijian"
              format="YYYY 年 MM 月 DD 日"
              value-format="YYYY-MM-DD"
              type="datetime"
              :readonly="!isAdd || disabledForm.fabushijian ? true : false"
              placeholder="请选择发布时间"
              style="width: 100%"
            />
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="简介" prop="jianjie">
            <el-input
              v-model="form.jianjie"
              placeholder="简介"
              type="textarea"
              :readonly="!isAdd || disabledForm.jianjie ? true : false"
            />
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="内容" prop="neirong">
            <editor
              class="list_editor"
              :value="form.neirong"
              placeholder="请输入内容"
              :readonly="!isAdd || disabledForm.neirong ? true : false"
              @change="(e) => editorChange(e, 'neirong')"
            ></editor>
          </el-form-item>
        </el-col>
      </el-row>
      <div class="formModel_btn_box">
        <el-button class="formModel_cancel" @click="backClick">取消</el-button>
        <el-button class="formModel_confirm" @click="save" type="success">
          保存
        </el-button>
      </div>
    </el-form>
  </div>
</template>
<script setup>
import {
  ref,
  getCurrentInstance,
  watch,
  onUnmounted,
  onMounted,
  nextTick,
  computed,
} from 'vue'
import { useRoute, useRouter } from 'vue-router'
const context = getCurrentInstance()?.appContext.config.globalProperties
const route = useRoute()
const router = useRouter()
//基础信息
const tableName = 'wenhuajieshuo'
const formName = '文化解说'
//基础信息
const breadList = ref([
  {
    name: formName,
  },
])
//获取唯一标识
const getUUID = () => {
  return new Date().getTime()
}
//form表单
const form = ref({
  biaoti: '',
  tupian: '',
  jianjie: '',
  shipin: '',
  neirong: '',
  fabushijian: '',
  thumbsupNumber: 0,
  crazilyNumber: 0,
})
const formRef = ref(null)
const id = ref(0)
const type = ref('')
const disabledForm = ref({
  biaoti: false,
  tupian: false,
  jianjie: false,
  shipin: false,
  neirong: false,
  fabushijian: false,
  thumbsupNumber: false,
  crazilyNumber: false,
  storeupNumber: false,
  discussNumber: false,
})
const isAdd = ref(false)
//表单验证
const rules = ref({
  biaoti: [{ required: true, message: '请输入', trigger: 'blur' }],
  tupian: [{ required: true, message: '请输入', trigger: 'blur' }],
  jianjie: [],
  shipin: [],
  neirong: [{ required: true, message: '请输入', trigger: 'blur' }],
  fabushijian: [],
  thumbsupNumber: [
    { validator: context.$toolUtil.validator.intNumber, trigger: 'blur' },
  ],
  crazilyNumber: [
    { validator: context.$toolUtil.validator.intNumber, trigger: 'blur' },
  ],
  storeupNumber: [
    { validator: context.$toolUtil.validator.intNumber, trigger: 'blur' },
  ],
  discussNumber: [
    { validator: context.$toolUtil.validator.intNumber, trigger: 'blur' },
  ],
})
//图片上传回调
const tupianUploadSuccess = (e) => {
  form.value.tupian = e
}
//视频上传回调
const shipinUploadSuccess = (e) => {
  form.value.shipin = e
}
//methods

//methods
//获取info
const getInfo = () => {
  context
    ?.$http({
      url: `${tableName}/info/${id.value}`,
      method: 'get',
    })
    .then((res) => {
      let reg = new RegExp('../../../file', 'g')
      res.data.data.neirong = res.data.data.neirong.replace(
        reg,
        '../../../traditionalClothing/file'
      )
      form.value = res.data.data
    })
}
const crossRow = ref('')
const crossTable = ref('')
const crossTips = ref('')
const crossColumnName = ref('')
const crossColumnValue = ref('')
//初始化
const init = (
  formId = null,
  formType = 'add',
  formNames = '',
  row = null,
  table = null,
  statusColumnName = null,
  tips = null,
  statusColumnValue = null
) => {
  form.value.fabushijian = context?.$toolUtil.getCurDate()
  if (formId) {
    id.value = formId
    type.value = formType
  }
  if (formType == 'add') {
    isAdd.value = true
  } else if (formType == 'info') {
    isAdd.value = false
    getInfo()
  } else if (formType == 'edit') {
    isAdd.value = true
    getInfo()
  } else if (formType == 'cross') {
    isAdd.value = true
    // getInfo()
    for (let x in row) {
      if (x == 'biaoti') {
        form.value.biaoti = row[x]
        disabledForm.value.biaoti = true
        continue
      }
      if (x == 'tupian') {
        form.value.tupian = row[x]
        disabledForm.value.tupian = true
        continue
      }
      if (x == 'jianjie') {
        form.value.jianjie = row[x]
        disabledForm.value.jianjie = true
        continue
      }
      if (x == 'shipin') {
        form.value.shipin = row[x]
        disabledForm.value.shipin = true
        continue
      }
      if (x == 'neirong') {
        form.value.neirong = row[x]
        disabledForm.value.neirong = true
        continue
      }
      if (x == 'fabushijian') {
        form.value.fabushijian = row[x]
        disabledForm.value.fabushijian = true
        continue
      }
      if (x == 'thumbsupNumber') {
        form.value.thumbsupNumber = row[x]
        disabledForm.value.thumbsupNumber = true
        continue
      }
      if (x == 'crazilyNumber') {
        form.value.crazilyNumber = row[x]
        disabledForm.value.crazilyNumber = true
        continue
      }
      if (x == 'storeupNumber') {
        form.value.storeupNumber = row[x]
        disabledForm.value.storeupNumber = true
        continue
      }
      if (x == 'discussNumber') {
        form.value.discussNumber = row[x]
        disabledForm.value.discussNumber = true
        continue
      }
    }
    if (row) {
      crossRow.value = row
    }
    if (table) {
      crossTable.value = table
    }
    if (tips) {
      crossTips.value = tips
    }
    if (statusColumnName) {
      crossColumnName.value = statusColumnName
    }
    if (statusColumnValue) {
      crossColumnValue.value = statusColumnValue
    }
  }
  context
    ?.$http({
      url: `${context?.$toolUtil.storageGet('frontSessionTable')}/session`,
      method: 'get',
    })
    .then((res) => {
      var json = res.data.data
      if (localStorage.getItem('autoSave')) {
        localStorage.removeItem('autoSave')
        save()
      }
    })
}
//初始化
//取消
const backClick = () => {
  history.back()
}
//富文本数据回调
const editorChange = (e, name) => {
  form.value[name] = e
}
//提交
const save = () => {
  if (form.value.tupian != null) {
    form.value.tupian = form.value.tupian.replace(
      new RegExp(context?.$config.url, 'g'),
      ''
    )
  }
  if (form.value.shipin != null) {
    form.value.shipin = form.value.shipin.replace(
      new RegExp(context?.$config.url, 'g'),
      ''
    )
  }
  var table = crossTable.value
  var objcross = JSON.parse(JSON.stringify(crossRow.value))
  let crossUserId = ''
  let crossRefId = ''
  let crossOptNum = ''
  if (type.value == 'cross') {
    if (crossColumnName.value != '') {
      if (!crossColumnName.value.startsWith('[')) {
        for (let o in objcross) {
          if (o == crossColumnName.value) {
            objcross[o] = crossColumnValue.value
          }
        }
        //修改跨表数据
        changeCrossData(objcross)
      } else {
        crossUserId = context?.$toolUtil.storageGet('userid')
        crossRefId = objcross['id']
        crossOptNum = crossColumnName.value.replace(/\[/, '').replace(/\]/, '')
      }
    }
  }
  formRef.value.validate((valid) => {
    if (valid) {
      if (crossUserId && crossRefId) {
        form.value.crossuserid = crossUserId
        form.value.crossrefid = crossRefId
        let params = {
          page: 1,
          limit: 1000,
          crossuserid: form.value.crossuserid,
          crossrefid: form.value.crossrefid,
        }
        context
          ?.$http({
            url: `${tableName}/page`,
            method: 'get',
            params: params,
          })
          .then((res) => {
            if (res.data.data.total >= crossOptNum) {
              context?.$toolUtil.message(`${crossTips.value}`, 'error')
              return false
            } else {
              context
                ?.$http({
                  url: `${tableName}/${!form.value.id ? 'save' : 'update'}`,
                  method: 'post',
                  data: form.value,
                })
                .then((res) => {
                  context?.$toolUtil.message(`操作成功`, 'success')
                  history.back()
                })
            }
          })
      } else {
        context
          ?.$http({
            url: `${tableName}/${!form.value.id ? 'save' : 'update'}`,
            method: 'post',
            data: form.value,
          })
          .then((res) => {
            context?.$toolUtil.message(`操作成功`, 'success')
            history.back()
          })
      }
    }
  })
}
//修改跨表数据
const changeCrossData = (row) => {
  if (type.value == 'cross') {
    context
      ?.$http({
        url: `${crossTable.value}/update`,
        method: 'post',
        data: row,
      })
      .then((res) => {})
  }
}
onMounted(() => {
  type.value = route.query.type ? route.query.type : 'add'
  let row = null
  let table = null
  let statusColumnName = null
  let tips = null
  let statusColumnValue = null
  if (type.value == 'cross') {
    row = context?.$toolUtil.storageGet('crossObj')
      ? JSON.parse(context?.$toolUtil.storageGet('crossObj'))
      : {}
    table = context?.$toolUtil.storageGet('crossTable')
    statusColumnName = context?.$toolUtil.storageGet('crossStatusColumnName')
    tips = context?.$toolUtil.storageGet('crossTips')
    statusColumnValue = context?.$toolUtil.storageGet('crossStatusColumnValue')
  }
  init(
    route.query.id ? route.query.id : null,
    type.value,
    '',
    row,
    table,
    statusColumnName,
    tips,
    statusColumnValue
  )
})
onUnmounted(() => {
  Object.keys(localStorage).map((item) => {
    if (item.startsWith('cross')) {
      localStorage.removeItem(item)
    }
  })
})
</script>
<style lang="scss" scoped>
// 面包屑盒子
.bread_view {
  :deep(.breadcrumb) {
    .el-breadcrumb__separator {
    }
    .first_breadcrumb {
      .el-breadcrumb__inner {
      }
    }
    .second_breadcrumb {
      .el-breadcrumb__inner {
      }
    }
  }
}
// 表单
.add_form {
  // form item
  :deep(.el-form-item) {
    //label
    .el-form-item__label {
    }
    // 内容盒子
    .el-form-item__content {
      // 输入框
      .list_inp {
      }
      //日期选择器
      .list_date {
      }
      // 富文本
      .list_editor {
      }
      // 长文本
      .el-textarea__inner {
      }
      //图片上传样式
      .el-upload-list {
        //提示语
        .el-upload__tip {
        }
        //外部盒子
        .el-upload--picture-card {
          //图标
          .el-icon {
          }
        }
        .el-upload-list__item {
        }
      }
      //文件上传样式
      .upload-demo {
        width: 100%;
        //外部盒子
        .el-upload-dragger {
        }
        //图标
        .el-icon--upload {
        }
        //提示文字
        .el-upload__text {
          em {
          }
        }
        //提示文字
        .el-upload__tip {
        }
      }
    }
  }
}
// 按钮盒子
.formModel_btn_box {
  .formModel_cancel {
  }
  .formModel_cancel:hover {
  }

  .formModel_confirm {
  }
  .formModel_confirm:hover {
  }
}
</style>
<style>
.edit_view {
  margin: 20px auto;
  width: 1200px;
  position: relative;
  background: rgb(255, 255, 255);
  font-size: 16px;
  color: #666;
}
.edit_view .add_form {
  width: 100%;
  padding: 30px;
  border: 1px solid #eee;
}
.edit_view .add_form .el-form-item {
  margin: 0px 0px 20px;
  display: flex;
}
.edit_view .add_form .el-form-item .el-form-item__label {
  width: 150px;
  background: none;
  text-align: right;
  display: block;
  font-size: 16px;
  color: rgb(51, 51, 51);
  font-weight: 500;
}
.edit_view .add_form .el-form-item .el-form-item__content {
  display: flex;
  justify-content: flex-start;
  align-items: center;
  flex-wrap: wrap;
  width: calc(100% - 120px);
}
.edit_view .add_form .el-form-item .el-form-item__content .list_inp {
  height: 36px;
  line-height: 36px;
  border: 1px solid var(--theme);
  padding: 0px 10px;
  width: 100%;
  box-sizing: border-box;
  background: rgb(255, 255, 255);
  font-size: 16px;
}

.edit_view .add_form .el-form-item .el-form-item__content .list_date {
  line-height: 36px;
  border: 1px solid var(--theme);
  box-sizing: border-box;
  width: 100%;
  border-radius: 0px;
  background: rgb(255, 255, 255);
  font-size: 16px;
}

.edit_view .add_form .el-form-item .el-form-item__content .el-textarea {
  border: 1px solid var(--theme);
}
.edit_view
  .add_form
  .el-form-item
  .el-form-item__content
  .el-textarea
  .el-textarea__inner {
  width: 100%;
  min-height: 150px;
  padding: 12px;
  border: 1px solid rgba(255, 255, 255, 1);
  border-radius: 0px;
  color: #666;
  font-size: 16px;
}

.edit_view
  .add_form
  .el-form-item
  .el-form-item__content
  .el-upload--picture-card {
  background-color: rgb(255, 255, 255);
  width: 100px;
  height: 90px;
  line-height: 100px;
  text-align: center;
  border: 1px solid var(--theme);
  border-radius: 0px;
  cursor: pointer;
}

.edit_view
  .add_form
  .el-form-item
  .el-form-item__content
  .el-upload--picture-card
  .el-icon {
  font-size: 32px;
  color: #999;
}

.edit_view
  .add_form
  .el-form-item
  .el-form-item__content
  .img-uploader
  .el-upload__tip {
  font-size: 15px;
  color: #666;
  margin: 0;
}

.edit_view
  .add_form
  .el-form-item
  .el-form-item__content
  .el-upload--text
  .el-upload-dragger {
  background-color: rgb(255, 255, 255);
  border: 1px solid var(--theme);
  border-radius: 0px;
  box-sizing: border-box;
  width: 360px;
  height: 180px;
  text-align: center;
  cursor: pointer;
  overflow: hidden;
}

.edit_view
  .add_form
  .el-form-item
  .el-form-item__content
  .el-upload--text
  .el-upload-dragger
  .el-icon--upload {
  font-size: 67px;
  color: var(--theme);
  line-height: 50px;
}

.edit_view
  .add_form
  .el-form-item
  .el-form-item__content
  .upload-demo
  .el-upload__tip {
  font-size: 15px;
  color: #666;
  margin: 0px 0 0;
  line-height: 1;
}

.edit_view
  .add_form
  .el-form-item
  .el-form-item__content
  .el-upload--text
  .el-upload-dragger
  em {
  color: var(--theme);
  font-size: 15px;
}

.edit_view .add_form .el-form-item .el-form-item__content .list_editor {
  width: 100%;
  height: auto;
  margin: 0px;
  padding: 0px;
  border-radius: 0px;
  border-width: 0px;
  border-style: solid;
  border-color: var(--theme);
  background-color: rgb(255, 255, 255);
}
</style>
