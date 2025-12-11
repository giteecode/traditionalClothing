<template>
	<div>
		<el-dialog modal-class="edit_form_modal" class="edit_form" v-model="formVisible" :title="formTitle" width="50%" destroy-on-close :fullscreen='false'>
			<el-form class="formModel_form" ref="formRef" :model="form" :rules="rules">
				<el-row >
					<el-col :span="24">
						<el-form-item label="订单编号" prop="dingdanbianhao">
							<el-input class="list_inp" v-model="form.dingdanbianhao" :readonly="true" placeholder="订单编号" />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="名称" prop="mingcheng">
							<el-input class="list_inp" v-model="form.mingcheng" placeholder="名称"
                                type="text"
								:readonly="!isAdd||disabledForm.mingcheng?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="服饰类型" prop="fushileixing">
							<el-input class="list_inp" v-model="form.fushileixing" placeholder="服饰类型"
                                type="text"
								:readonly="!isAdd||disabledForm.fushileixing?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="价格/天" prop="jiage">
							<el-input class="list_inp" v-model.number="form.jiage" placeholder="价格/天"
                                type="number"
								:readonly="!isAdd||disabledForm.jiage?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="租赁数量" prop="kucunshuliang">
							<el-input class="list_inp" v-model.number="form.kucunshuliang" placeholder="租赁数量"
                                type="text"
								:readonly="!isAdd||disabledForm.kucunshuliang?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="租借时间" prop="zujieshijian">
							<el-date-picker
								class="list_date"
								v-model="form.zujieshijian"
								format="YYYY 年 MM 月 DD 日"
								value-format="YYYY-MM-DD"
								type="datetime"
								:readonly="!isAdd||disabledForm.zujieshijian?true:false"
								placeholder="请选择租借时间" />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="归还时间" prop="guihaishijian">
							<el-date-picker
								class="list_date"
								v-model="form.guihaishijian"
								format="YYYY 年 MM 月 DD 日"
								value-format="YYYY-MM-DD"
								type="datetime"
								:readonly="!isAdd||disabledForm.guihaishijian?true:false"
								placeholder="请选择归还时间" />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="租借天数" prop="zujietianshu">
							<el-input class="list_inp" v-model="zujietianshu" :readonly="true" placeholder="租借天数" />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="支付金额" prop="zhifujine">
							<el-input class="list_inp" v-model="zhifujine" :readonly="true" placeholder="支付金额" />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="用户账号" prop="yonghuzhanghao">
							<el-input class="list_inp" v-model="form.yonghuzhanghao" placeholder="用户账号"
                                type="text"
								:readonly="!isAdd||disabledForm.yonghuzhanghao?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="用户姓名" prop="yonghuxingming">
							<el-input class="list_inp" v-model="form.yonghuxingming" placeholder="用户姓名"
                                type="text"
								:readonly="!isAdd||disabledForm.yonghuxingming?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="电话号码" prop="dianhuahaoma">
							<el-input class="list_inp" v-model="form.dianhuahaoma" placeholder="电话号码"
                                type="text"
								:readonly="!isAdd||disabledForm.dianhuahaoma?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="订单状态" prop="dingdanzhuangtai">
							<el-select
								class="list_sel"
								:disabled="!isAdd||disabledForm.dingdanzhuangtai?true:false"
								v-model="form.dingdanzhuangtai" 
								placeholder="请选择订单状态"
								>
								<el-option v-for="(item,index) in dingdanzhuangtaiLists" :label="item"
									:value="item"
									>
								</el-option>
							</el-select>
						</el-form-item>
					</el-col>
				</el-row>
			</el-form>
			<template #footer v-if="isAdd||type=='logistics'||type=='reply'">
				<span class="formModel_btn_box">
					<el-button class="cancel_btn" @click="closeClick">取消</el-button>
					<el-button class="confirm_btn" type="primary" @click="save"
						>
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
		defineEmits
	} from 'vue'
    import {
        useStore
    } from 'vuex';
    const store = useStore()
    const user = computed(()=>store.getters['user/session'])
	const context = getCurrentInstance()?.appContext.config.globalProperties;	
	const emit = defineEmits(['formModelChange'])
	//基础信息
	const tableName = 'zulindingdan'
	const formName = '租赁订单'
	//基础信息
	//form表单
	const form = ref({})
	const disabledForm = ref({
        dingdanbianhao : false,
        mingcheng : false,
        fushileixing : false,
        jiage : false,
        kucunshuliang : false,
        zujieshijian : false,
        guihaishijian : false,
        zujietianshu : false,
        zhifujine : false,
        yonghuzhanghao : false,
        yonghuxingming : false,
        dianhuahaoma : false,
        dingdanzhuangtai : false,
        ispay : false,
	})
	const formVisible = ref(false)
	const isAdd = ref(false)
	const formTitle = ref('')
    
	const rules = ref({
		dingdanbianhao: [
		],
		mingcheng: [
		],
		fushileixing: [
		],
		jiage: [
			{ validator: context.$toolUtil.validator.number, trigger: 'blur' },
		],
		kucunshuliang: [
			{ validator: context.$toolUtil.validator.intNumber, trigger: 'blur' },
		],
		zujieshijian: [
		],
		guihaishijian: [
		],
		zujietianshu: [
			{ validator: context.$toolUtil.validator.intNumber, trigger: 'blur' },
		],
		zhifujine: [
			{ validator: context.$toolUtil.validator.number, trigger: 'blur' },
		],
		yonghuzhanghao: [
		],
		yonghuxingming: [
		],
		dianhuahaoma: [
		],
		dingdanzhuangtai: [
		],
		ispay: [
		],
	})
	//表单验证
	
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')
	//订单状态列表
	const dingdanzhuangtaiLists = ref([])
	const zhifujine =computed(()=>{
		let c = form.value
        let a = Number(c.jiage)*Number(c.kucunshuliang)*Number(c.zujietianshu)
        form.value.zhifujine = Number(a)?Number(parseFloat(a).toFixed(2)) : 0
        return Number(a)?Number(parseFloat(a).toFixed(2)) : 0
	})
	const zujietianshu =computed(()=>{
		let d = form.value
		let a = 'd1.zujieshijian-d1.guihaishijian'
		let n = a.split('-')
		let day = getDay(d[n[0].split('d1.')[1]], d[n[1].split('d1.')[1]])
		form.value.zujietianshu = day
		return day
	})

	// 获取日期间隔 单位天
	const getDay = (first, last) => {
		let date1 = new Date(first)
		let date2 = new Date(last)
		let a = date1.getTime();
		let b = date2.getTime();
		var count = 0;
		for (var i = a; i < b; i += 24 * 3600 * 1000) {
			count++;
		}
		return count;
	}
	//获取唯一标识
	const getUUID =()=> {
      return new Date().getTime();
    }
	//重置
	const resetForm = () => {
		form.value = {
			dingdanbianhao: getUUID(),
			mingcheng: '',
			fushileixing: '',
			jiage: '',
			kucunshuliang: '',
			zujieshijian: '',
			guihaishijian: '',
			zujietianshu: '',
			zhifujine: '',
			yonghuzhanghao: '',
			yonghuxingming: '',
			dianhuahaoma: '',
			dingdanzhuangtai: '租借中',
		}
	}
	//获取info
	const getInfo = ()=>{
		context?.$http({
			url: `${tableName}/info/${id.value}`,
			method: 'get'
		}).then(res => {
			let reg=new RegExp('../../../file','g')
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
	const init=(formId=null,formType='add',formNames='',row=null,table=null,statusColumnName=null,tips=null,statusColumnValue=null)=>{
		resetForm()
		if(formId){
			id.value = formId
			type.value = formType
		}
		if(formType == 'add'){
			isAdd.value = true
			formTitle.value = '新增' + formName
			formVisible.value = true
		}else if(formType == 'info'){
			isAdd.value = false
			formTitle.value = '查看' + formName
			getInfo()
		}else if(formType == 'edit'){
			isAdd.value = true
			formTitle.value = '修改' + formName
			getInfo()
		}
		else if(formType == 'cross'){
			isAdd.value = true
			formTitle.value = formNames
			// getInfo()
			for(let x in row){
				if(x=='dingdanbianhao'){
					form.value.dingdanbianhao = row[x];
					disabledForm.value.dingdanbianhao = true;
					continue;
				}
				if(x=='mingcheng'){
					form.value.mingcheng = row[x];
					disabledForm.value.mingcheng = true;
					continue;
				}
				if(x=='fushileixing'){
					form.value.fushileixing = row[x];
					disabledForm.value.fushileixing = true;
					continue;
				}
				if(x=='jiage'){
					form.value.jiage = row[x];
					disabledForm.value.jiage = true;
					continue;
				}
				if(x=='kucunshuliang'){
					form.value.kucunshuliang = row[x];
					disabledForm.value.kucunshuliang = true;
					continue;
				}
				if(x=='zujieshijian'){
					form.value.zujieshijian = row[x];
					disabledForm.value.zujieshijian = true;
					continue;
				}
				if(x=='guihaishijian'){
					form.value.guihaishijian = row[x];
					disabledForm.value.guihaishijian = true;
					continue;
				}
				if(x=='zujietianshu'){
					form.value.zujietianshu = row[x];
					disabledForm.value.zujietianshu = true;
					continue;
				}
				if(x=='zhifujine'){
					form.value.zhifujine = row[x];
					disabledForm.value.zhifujine = true;
					continue;
				}
				if(x=='yonghuzhanghao'){
					form.value.yonghuzhanghao = row[x];
					disabledForm.value.yonghuzhanghao = true;
					continue;
				}
				if(x=='yonghuxingming'){
					form.value.yonghuxingming = row[x];
					disabledForm.value.yonghuxingming = true;
					continue;
				}
				if(x=='dianhuahaoma'){
					form.value.dianhuahaoma = row[x];
					disabledForm.value.dianhuahaoma = true;
					continue;
				}
				if(x=='dingdanzhuangtai'){
					form.value.dingdanzhuangtai = row[x];
					disabledForm.value.dingdanzhuangtai = true;
					continue;
				}
			}
			if(row){
				crossRow.value = row
			}
			if(table){
				crossTable.value = table
			}
			if(tips){
				crossTips.value = tips
			}
			if(statusColumnName){
				crossColumnName.value = statusColumnName
			}
			if(statusColumnValue){
				crossColumnValue.value = statusColumnValue
			}
			form.value.kucunshuliang = 0
			disabledForm.value.kucunshuliang = false;
			form.value.dingdanzhuangtai='租借中'
			formVisible.value = true
		}

		context?.$http({
			url: `${context?.$toolUtil.storageGet('sessionTable')}/session`,
			method: 'get'
		}).then(res => {
			var json = res.data.data
			if(json.hasOwnProperty('yonghuzhanghao')&& context?.$toolUtil.storageGet("role")!="管理员"){
				form.value.yonghuzhanghao = json.yonghuzhanghao
				disabledForm.value.yonghuzhanghao = true;
			}
			if(json.hasOwnProperty('yonghuxingming')&& context?.$toolUtil.storageGet("role")!="管理员"){
				form.value.yonghuxingming = json.yonghuxingming
				disabledForm.value.yonghuxingming = true;
			}
			if(json.hasOwnProperty('dianhuahaoma')&& context?.$toolUtil.storageGet("role")!="管理员"){
				form.value.dianhuahaoma = json.dianhuahaoma
				disabledForm.value.dianhuahaoma = true;
			}
			if(context?.$toolUtil.storageGet("role")!="管理员" && !context?.$toolUtil.storageGet("isAdmin")) {
				disabledForm.value.dingdanzhuangtai = true;
			}
		})
		dingdanzhuangtaiLists.value = "已归还,租借中".split(',')
	}
	//初始化
	//声明父级调用
	defineExpose({
		init
	})
	//关闭
	const closeClick = () => {
		formVisible.value = false
	}
	//富文本
	const editorChange = (e,name) =>{
		form.value[name] = e
	}
	//提交
	const save= async ()=>{
		var table = crossTable.value
		var objcross = JSON.parse(JSON.stringify(crossRow.value))
		if(objcross!='') {
            if(form.value.kucunshuliang==0){
                return context.$message.error('租赁数量不能为空')
            }
			objcross.kucunshuliang = objcross.kucunshuliang - form.value.kucunshuliang
			if(objcross.kucunshuliang<0){
				context?.$toolUtil.message('租赁数量不足','error')
				return false
			}
		}
		let crossUserId = ''
		let crossRefId = ''
		let crossOptNum = ''
		if(type.value == 'cross'){
			if(crossColumnName.value!=''){
				if(!crossColumnName.value.startsWith('[')){
					for(let o in objcross){
						if(o == crossColumnName.value){
							objcross[o] = crossColumnValue.value
						}
					}
					//修改跨表数据
					changeCrossData(objcross)
				}else{
					crossUserId = user.value.id
					crossRefId = objcross['id']
					crossOptNum = crossColumnName.value.replace(/\[/,"").replace(/\]/,"")
				}
			}
		}
		formRef.value.validate((valid)=>{
			if(valid){
				if(crossUserId&&crossRefId){
					form.value.crossuserid = crossUserId
					form.value.crossrefid = crossRefId
					let params = {
						page: 1,
						limit: 1000, 
						crossuserid:form.value.crossuserid,
						crossrefid:form.value.crossrefid,
					}
					context?.$http({
						url: `${tableName}/page`,
						method: 'get', 
						params: params 
					}).then(res=>{
						if(res.data.data.total>=crossOptNum){
							context?.$toolUtil.message(`${crossTips.value}`,'error')
							return false
						}else{
							context?.$http({
								url: `${tableName}/${!form.value.id ? "save" : "update"}`,
								method: 'post', 
								data: form.value 
							}).then(async res=>{
								//修改跨表数据
								await changeCrossData(objcross)
								emit('formModelChange')
								context?.$toolUtil.message(`操作成功`,'success')
                                formVisible.value = false
							})
						}
					})
				}else{
					context?.$http({
						url: `${tableName}/${!form.value.id ? "save" : "update"}`,
						method: 'post', 
						data: form.value 
					}).then(async (res)=>{
						//修改跨表数据
						await changeCrossData(objcross)
						emit('formModelChange')
						context?.$toolUtil.message(`操作成功`,'success')
                        formVisible.value = false
					})
				}
			}else{
                context.$message.error('请完善信息')
            }
		})
	}
	//修改跨表数据
	const changeCrossData = async (row)=>{
        if(type.value == 'cross'){
            await context?.$http({
                url: `${crossTable.value}/update`,
                method: 'post',
                data: row
            }).then(res=>{})
        }
	}
</script>
<style lang="scss" scoped>
	// 表单
	.formModel_form{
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
				// 下拉框
				.list_sel {
					//去掉默认样式
					.select-trigger{
						height: 100%;
						.el-input{
							height: 100%;
						}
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
