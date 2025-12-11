	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import fankuipingjia from '@/views/fankuipingjia/list'
	import discusswenhuajieshuo from '@/views/discusswenhuajieshuo/list'
	import zulindingdan from '@/views/zulindingdan/list'
	import discussfushixinxi from '@/views/discussfushixinxi/list'
	import syslog from '@/views/syslog/list'
    import menu_manage from '@/views/menu_manage/list'
	import storeup from '@/views/storeup/list'
	import users from '@/views/users/list'
	import guihaixinxi from '@/views/guihaixinxi/list'
	import forum from '@/views/forum/list'
	import yonghu from '@/views/yonghu/list'
	import chat from '@/views/chat/list'
	import wenhuajieshuo from '@/views/wenhuajieshuo/list'
	import fushixinxi from '@/views/fushixinxi/list'
	import fushileixing from '@/views/fushileixing/list'
	import config from '@/views/config/list'
	import usersCenter from '@/views/users/center'

export const routes = [{
		path: '/login',
		name: 'login',
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: '首页',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true
			}
		}, {
			path: '/updatepassword',
			name: '修改密码',
			component: () => import('../views/updatepassword.vue')
		}
		
		,{
			path: '/usersCenter',
			name: '管理员个人中心',
			component: usersCenter
		}
		,{
			path: '/fankuipingjia',
			name: '反馈评价',
			component: fankuipingjia
		}
		,{
			path: '/discusswenhuajieshuo',
			name: '文化解说评论-评论',
			component: discusswenhuajieshuo
		}
		,{
			path: '/zulindingdan',
			name: '租赁订单',
			component: zulindingdan
		}
		,{
			path: '/discussfushixinxi',
			name: '服饰信息评论-评论',
			component: discussfushixinxi
		}
		,{
			path: '/syslog',
			name: '操作日志',
			component: syslog
		}
        ,{
            path: '/menu',
            name: '菜单权限管理',
            component: menu_manage
        }
		,{
			path: '/storeup',
			name: '我的收藏',
			component: storeup
		}
		,{
			path: '/users',
			name: '管理员',
			component: users
		}
		,{
			path: '/guihaixinxi',
			name: '归还信息',
			component: guihaixinxi
		}
		,{
			path: '/forum',
			name: '我的发布',
			component: forum
		}
		,{
			path: '/yonghu',
			name: '用户',
			component: yonghu
		}
		,{
			path: '/chat',
			name: '客服聊天',
			component: chat
		}
		,{
			path: '/wenhuajieshuo',
			name: '文化解说',
			component: wenhuajieshuo
		}
		,{
			path: '/fushixinxi',
			name: '服饰信息',
			component: fushixinxi
		}
		,{
			path: '/fushileixing',
			name: '服饰类型',
			component: fushileixing
		}
		,{
			path: '/config',
			name: '轮播图',
			component: config
		}
		]
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
