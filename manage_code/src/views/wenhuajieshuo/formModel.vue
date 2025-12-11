<template>
  <div>
    <el-dialog
      modal-class="edit_form_modal"
      class="edit_form"
      v-model="formVisible"
      :title="formTitle"
      width="50%"
      destroy-on-close
      :fullscreen="false"
    >
      <el-form
        class="formModel_form"
        ref="formRef"
        :model="form"
        :rules="rules"
      >
        <el-row>
          <el-col :span="24">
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

          <el-col :span="24">
            <el-form-item prop="tupian" label="图片">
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
          <el-col :span="24">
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
          <el-col :span="24">
            <el-form-item label="发布时间" prop="fabushijian">
              <el-date-picker
                class="list_date"
                v-model="form.fabushijian"
                format="YYYY 年 MM 月 DD 日"
                value-format="YYYY-MM-DD"
                type="datetime"
                :readonly="!isAdd || disabledForm.fabushijian ? true : false"
                placeholder="请选择发布时间"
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
                :value="form.neirong"
                placeholder="请输入内容"
                :readonly="!isAdd || disabledForm.neirong ? true : false"
                class="list_editor"
                @change="(e) => editorChange(e, 'neirong')"
              ></editor>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer v-if="isAdd || type == 'logistics' || type == 'reply'">
        <span class="formModel_btn_box">
          <el-button class="cancel_btn" @click="closeClick">取消</el-button>
          <el-button class="confirm_btn" type="primary" @click="save">
            提交
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>
<script setup>
import {
  reactive,
  ref,
  getCurrentInstance,
  nextTick,
  computed,
  defineEmits,
} from 'vue'
import { useStore } from 'vuex'
const store = useStore()
const user = computed(() => store.getters['user/session'])
const context = getCurrentInstance()?.appContext.config.globalProperties
const emit = defineEmits(['formModelChange'])
//基础信息
const tableName = 'wenhuajieshuo'
const formName = '文化解说'
//基础信息
//form表单
const form = ref({})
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
const formVisible = ref(false)
const isAdd = ref(false)
const formTitle = ref('')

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
//表单验证

const formRef = ref(null)
const id = ref(0)
const type = ref('')
//图片上传回调
const tupianUploadSuccess = (e) => {
  form.value.tupian = e
}
//视频上传回调
const shipinUploadSuccess = (e) => {
  form.value.shipin = e
}

//获取唯一标识
const getUUID = () => {
  return new Date().getTime()
}
//重置
const resetForm = () => {
  form.value = {
    biaoti: '',
    tupian: '',
    jianjie: '',
    shipin: '',
    neirong: '',
    fabushijian: '',
    thumbsupNumber: '',
    crazilyNumber: '',
  }
}
//获取info
const getInfo = () => {
  context
    ?.$http({
      url: `${tableName}/info/${id.value}`,
      method: 'get',
    })
    .then((res) => {
      let reg = new RegExp('../../../file', 'g')
      res.data.data.neirong = res.data.data.neirong
        ? res.data.data.neirong.replace(
            reg,
            '../../../traditionalClothing/file'
          )
        : ''
      form.value = res.data.data
      formVisible.value = true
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
  resetForm()
  form.value.fabushijian = context?.$toolUtil.getCurDate()
  if (formId) {
    id.value = formId
    type.value = formType
  }
  if (formType == 'add') {
    isAdd.value = true
    formTitle.value = '新增' + formName
    formVisible.value = true
  } else if (formType == 'info') {
    isAdd.value = false
    formTitle.value = '查看' + formName
    getInfo()
  } else if (formType == 'edit') {
    isAdd.value = true
    formTitle.value = '修改' + formName
    getInfo()
  } else if (formType == 'cross') {
    isAdd.value = true
    formTitle.value = formNames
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
    formVisible.value = true
  }

  context
    ?.$http({
      url: `${context?.$toolUtil.storageGet('sessionTable')}/session`,
      method: 'get',
    })
    .then((res) => {
      var json = res.data.data
    })
}
//初始化
//声明父级调用
defineExpose({
  init,
})
//关闭
const closeClick = () => {
  formVisible.value = false
}
//富文本
const editorChange = (e, name) => {
  form.value[name] = e
}
//提交
const save = async () => {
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
        crossUserId = user.value.id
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
                .then(async (res) => {
                  emit('formModelChange')
                  context?.$toolUtil.message(`操作成功`, 'success')
                  formVisible.value = false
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
          .then(async (res) => {
            emit('formModelChange')
            context?.$toolUtil.message(`操作成功`, 'success')
            formVisible.value = false
          })
      }
    } else {
      context.$message.error('请完善信息')
    }
  })
}
//修改跨表数据
const changeCrossData = async (row) => {
  if (type.value == 'cross') {
    await context
      ?.$http({
        url: `${crossTable.value}/update`,
        method: 'post',
        data: row,
      })
      .then((res) => {})
  }
}
</script>
<style lang="scss" scoped>
// 表单
.formModel_form {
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
  .cancel_btn {
  }
  .cancel_btn:hover {
  }

  .confirm_btn {
  }
  .confirm_btn:hover {
  }
}
</style>
