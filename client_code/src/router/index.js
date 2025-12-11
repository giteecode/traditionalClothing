import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'
import login from '../views/pages/login.vue'
import yonghuList from '@/views/pages/yonghu/list'
import yonghuDetail from '@/views/pages/yonghu/formModel'
import yonghuAdd from '@/views/pages/yonghu/formAdd'
import yonghuRegister from '@/views/pages/yonghu/register'
import yonghuCenter from '@/views/pages/yonghu/center'
import fushileixingList from '@/views/pages/fushileixing/list'
import fushileixingDetail from '@/views/pages/fushileixing/formModel'
import fushileixingAdd from '@/views/pages/fushileixing/formAdd'
import fushixinxiList from '@/views/pages/fushixinxi/list'
import fushixinxiDetail from '@/views/pages/fushixinxi/formModel'
import fushixinxiAdd from '@/views/pages/fushixinxi/formAdd'
import storeupList from '@/views/pages/storeup/list'
import fankuipingjiaList from '@/views/pages/fankuipingjia/list'
import fankuipingjiaDetail from '@/views/pages/fankuipingjia/formModel'
import fankuipingjiaAdd from '@/views/pages/fankuipingjia/formAdd'
import wenhuajieshuoList from '@/views/pages/wenhuajieshuo/list'
import wenhuajieshuoDetail from '@/views/pages/wenhuajieshuo/formModel'
import wenhuajieshuoAdd from '@/views/pages/wenhuajieshuo/formAdd'
import syslogList from '@/views/pages/syslog/list'
import syslogDetail from '@/views/pages/syslog/formModel'
import syslogAdd from '@/views/pages/syslog/formAdd'
import forumList from '@/views/pages/forum/list'
import zulindingdanList from '@/views/pages/zulindingdan/list'
import zulindingdanDetail from '@/views/pages/zulindingdan/formModel'
import zulindingdanAdd from '@/views/pages/zulindingdan/formAdd'
import guihaixinxiList from '@/views/pages/guihaixinxi/list'
import guihaixinxiDetail from '@/views/pages/guihaixinxi/formModel'
import guihaixinxiAdd from '@/views/pages/guihaixinxi/formAdd'

const routes = [{
		path: '/',
		redirect: '/index/home'
	},
	{
		path: '/index',
		component: index,
		children: [{
			path: 'home',
			component: home
		}
		, {
			path: 'yonghuList',
			component: yonghuList
		}, {
			path: 'yonghuDetail',
			component: yonghuDetail
		}, {
			path: 'yonghuAdd',
			component: yonghuAdd
		}
		, {
			path: 'yonghuCenter',
			component: yonghuCenter
		}
		, {
			path: 'fushileixingList',
			component: fushileixingList
		}, {
			path: 'fushileixingDetail',
			component: fushileixingDetail
		}, {
			path: 'fushileixingAdd',
			component: fushileixingAdd
		}
		, {
			path: 'fushixinxiList',
			component: fushixinxiList
		}, {
			path: 'fushixinxiDetail',
			component: fushixinxiDetail
		}, {
			path: 'fushixinxiAdd',
			component: fushixinxiAdd
		}
        , {
            path: 'storeupList',
            component: storeupList
        }
		, {
			path: 'fankuipingjiaList',
			component: fankuipingjiaList
		}, {
			path: 'fankuipingjiaDetail',
			component: fankuipingjiaDetail
		}, {
			path: 'fankuipingjiaAdd',
			component: fankuipingjiaAdd
		}
		, {
			path: 'wenhuajieshuoList',
			component: wenhuajieshuoList
		}, {
			path: 'wenhuajieshuoDetail',
			component: wenhuajieshuoDetail
		}, {
			path: 'wenhuajieshuoAdd',
			component: wenhuajieshuoAdd
		}
		, {
			path: 'syslogList',
			component: syslogList
		}, {
			path: 'syslogDetail',
			component: syslogDetail
		}, {
			path: 'syslogAdd',
			component: syslogAdd
		}
		, {
			path: 'forumList',
			component: forumList
		}
		, {
			path: 'zulindingdanList',
			component: zulindingdanList
		}, {
			path: 'zulindingdanDetail',
			component: zulindingdanDetail
		}, {
			path: 'zulindingdanAdd',
			component: zulindingdanAdd
		}
		, {
			path: 'guihaixinxiList',
			component: guihaixinxiList
		}, {
			path: 'guihaixinxiDetail',
			component: guihaixinxiDetail
		}, {
			path: 'guihaixinxiAdd',
			component: guihaixinxiAdd
		}
		]
	},
	{
		path: '/login',
		component: login
	}
	,{
		path: '/yonghuRegister',
		component: yonghuRegister
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})

export default router
