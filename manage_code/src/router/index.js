	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import zulinche from '@/views/zulinche/list'
	import shangmendizhi from '@/views/shangmendizhi/list'
	import discusssheyingzuopin from '@/views/discusssheyingzuopin/list'
	import qicaizulin from '@/views/qicaizulin/list'
	import storeup from '@/views/storeup/list'
	import discussqicaibaike from '@/views/discussqicaibaike/list'
	import huishoubaojia from '@/views/huishoubaojia/list'
	import users from '@/views/users/list'
	import qicaifenlei from '@/views/qicaifenlei/list'
	import dingdanwancheng from '@/views/dingdanwancheng/list'
	import qicaihuishou from '@/views/qicaihuishou/list'
	import zulinxuzu from '@/views/zulinxuzu/list'
	import yonghu from '@/views/yonghu/list'
	import sunhuaituihui from '@/views/sunhuaituihui/list'
	import sheyingzuopin from '@/views/sheyingzuopin/list'
	import discussqicaizulin from '@/views/discussqicaizulin/list'
	import config from '@/views/config/list'
	import qicaibaike from '@/views/qicaibaike/list'
	import huishouwancheng from '@/views/huishouwancheng/list'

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
			path: '/zulinche',
			name: '租赁车',
			component: zulinche
		}
		,{
			path: '/shangmendizhi',
			name: '上门地址',
			component: shangmendizhi
		}
		,{
			path: '/discusssheyingzuopin',
			name: '摄影作品评论',
			component: discusssheyingzuopin
		}
		,{
			path: '/qicaizulin',
			name: '器材租赁',
			component: qicaizulin
		}
		,{
			path: '/storeup',
			name: '我的收藏',
			component: storeup
		}
		,{
			path: '/discussqicaibaike',
			name: '器材百科评论',
			component: discussqicaibaike
		}
		,{
			path: '/huishoubaojia',
			name: '回收报价',
			component: huishoubaojia
		}
		,{
			path: '/users',
			name: '管理员',
			component: users
		}
		,{
			path: '/qicaifenlei',
			name: '器材分类',
			component: qicaifenlei
		}
		,{
			path: '/dingdanwancheng',
			name: '订单完成',
			component: dingdanwancheng
		}
		,{
			path: '/qicaihuishou',
			name: '器材回收',
			component: qicaihuishou
		}
		,{
			path: '/zulinxuzu',
			name: '租赁续租',
			component: zulinxuzu
		}
		,{
			path: '/yonghu',
			name: '用户',
			component: yonghu
		}
		,{
			path: '/sunhuaituihui',
			name: '损坏退回',
			component: sunhuaituihui
		}
		,{
			path: '/sheyingzuopin',
			name: '摄影作品',
			component: sheyingzuopin
		}
		,{
			path: '/discussqicaizulin',
			name: '器材租赁评论',
			component: discussqicaizulin
		}
		,{
			path: '/config',
			name: '轮播图',
			component: config
		}
		,{
			path: '/qicaibaike',
			name: '器材百科',
			component: qicaibaike
		}
		,{
			path: '/huishouwancheng',
			name: '回收完成',
			component: huishouwancheng
		}
		]
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
