import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'
import AboutView from '../views/pages/AboutView.vue'
import login from '../views/pages/login.vue'
import yonghuList from '@/views/pages/yonghu/list'
import yonghuDetail from '@/views/pages/yonghu/formModel'
import yonghuAdd from '@/views/pages/yonghu/formAdd'
import yonghuRegister from '@/views/pages/yonghu/register'
import yonghuCenter from '@/views/pages/yonghu/center'
import sheyingzuopinList from '@/views/pages/sheyingzuopin/list'
import sheyingzuopinDetail from '@/views/pages/sheyingzuopin/formModel'
import sheyingzuopinAdd from '@/views/pages/sheyingzuopin/formAdd'
import storeupList from '@/views/pages/storeup/list'
import qicaibaikeList from '@/views/pages/qicaibaike/list'
import qicaibaikeDetail from '@/views/pages/qicaibaike/formModel'
import qicaibaikeAdd from '@/views/pages/qicaibaike/formAdd'
import qicaifenleiList from '@/views/pages/qicaifenlei/list'
import qicaifenleiDetail from '@/views/pages/qicaifenlei/formModel'
import qicaifenleiAdd from '@/views/pages/qicaifenlei/formAdd'
import qicaizulinList from '@/views/pages/qicaizulin/list'
import qicaizulinDetail from '@/views/pages/qicaizulin/formModel'
import qicaizulinAdd from '@/views/pages/qicaizulin/formAdd'
import zulincheList from '@/views/pages/zulinche/list'
import zulincheDetail from '@/views/pages/zulinche/formModel'
import zulincheAdd from '@/views/pages/zulinche/formAdd'
import sunhuaituihuiList from '@/views/pages/sunhuaituihui/list'
import sunhuaituihuiDetail from '@/views/pages/sunhuaituihui/formModel'
import sunhuaituihuiAdd from '@/views/pages/sunhuaituihui/formAdd'
import dingdanwanchengList from '@/views/pages/dingdanwancheng/list'
import dingdanwanchengDetail from '@/views/pages/dingdanwancheng/formModel'
import dingdanwanchengAdd from '@/views/pages/dingdanwancheng/formAdd'
import zulinxuzuList from '@/views/pages/zulinxuzu/list'
import zulinxuzuDetail from '@/views/pages/zulinxuzu/formModel'
import zulinxuzuAdd from '@/views/pages/zulinxuzu/formAdd'
import qicaihuishouList from '@/views/pages/qicaihuishou/list'
import qicaihuishouDetail from '@/views/pages/qicaihuishou/formModel'
import qicaihuishouAdd from '@/views/pages/qicaihuishou/formAdd'
import huishoubaojiaList from '@/views/pages/huishoubaojia/list'
import huishoubaojiaDetail from '@/views/pages/huishoubaojia/formModel'
import huishoubaojiaAdd from '@/views/pages/huishoubaojia/formAdd'
import shangmendizhiList from '@/views/pages/shangmendizhi/list'
import shangmendizhiDetail from '@/views/pages/shangmendizhi/formModel'
import shangmendizhiAdd from '@/views/pages/shangmendizhi/formAdd'
import huishouwanchengList from '@/views/pages/huishouwancheng/list'
import huishouwanchengDetail from '@/views/pages/huishouwancheng/formModel'
import huishouwanchengAdd from '@/views/pages/huishouwancheng/formAdd'
import menuList from '@/views/pages/menu/list'
import menuDetail from '@/views/pages/menu/formModel'
import menuAdd from '@/views/pages/menu/formAdd'
import discusssheyingzuopinList from '@/views/pages/discusssheyingzuopin/list'
import discusssheyingzuopinDetail from '@/views/pages/discusssheyingzuopin/formModel'
import discusssheyingzuopinAdd from '@/views/pages/discusssheyingzuopin/formAdd'
import discussqicaibaikeList from '@/views/pages/discussqicaibaike/list'
import discussqicaibaikeDetail from '@/views/pages/discussqicaibaike/formModel'
import discussqicaibaikeAdd from '@/views/pages/discussqicaibaike/formAdd'
import discussqicaizulinList from '@/views/pages/discussqicaizulin/list'
import discussqicaizulinDetail from '@/views/pages/discussqicaizulin/formModel'
import discussqicaizulinAdd from '@/views/pages/discussqicaizulin/formAdd'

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
		}, {
			path: 'AboutView',
			component: AboutView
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
			path: 'sheyingzuopinList',
			component: sheyingzuopinList
		}, {
			path: 'sheyingzuopinDetail',
			component: sheyingzuopinDetail
		}, {
			path: 'sheyingzuopinAdd',
			component: sheyingzuopinAdd
		}
		, {
			path: 'storeupList',
			component: storeupList
		}
		, {
			path: 'qicaibaikeList',
			component: qicaibaikeList
		}, {
			path: 'qicaibaikeDetail',
			component: qicaibaikeDetail
		}, {
			path: 'qicaibaikeAdd',
			component: qicaibaikeAdd
		}
		, {
			path: 'qicaifenleiList',
			component: qicaifenleiList
		}, {
			path: 'qicaifenleiDetail',
			component: qicaifenleiDetail
		}, {
			path: 'qicaifenleiAdd',
			component: qicaifenleiAdd
		}
		, {
			path: 'qicaizulinList',
			component: qicaizulinList
		}, {
			path: 'qicaizulinDetail',
			component: qicaizulinDetail
		}, {
			path: 'qicaizulinAdd',
			component: qicaizulinAdd
		}
		, {
			path: 'zulincheList',
			component: zulincheList
		}, {
			path: 'zulincheDetail',
			component: zulincheDetail
		}, {
			path: 'zulincheAdd',
			component: zulincheAdd
		}
		, {
			path: 'sunhuaituihuiList',
			component: sunhuaituihuiList
		}, {
			path: 'sunhuaituihuiDetail',
			component: sunhuaituihuiDetail
		}, {
			path: 'sunhuaituihuiAdd',
			component: sunhuaituihuiAdd
		}
		, {
			path: 'dingdanwanchengList',
			component: dingdanwanchengList
		}, {
			path: 'dingdanwanchengDetail',
			component: dingdanwanchengDetail
		}, {
			path: 'dingdanwanchengAdd',
			component: dingdanwanchengAdd
		}
		, {
			path: 'zulinxuzuList',
			component: zulinxuzuList
		}, {
			path: 'zulinxuzuDetail',
			component: zulinxuzuDetail
		}, {
			path: 'zulinxuzuAdd',
			component: zulinxuzuAdd
		}
		, {
			path: 'qicaihuishouList',
			component: qicaihuishouList
		}, {
			path: 'qicaihuishouDetail',
			component: qicaihuishouDetail
		}, {
			path: 'qicaihuishouAdd',
			component: qicaihuishouAdd
		}
		, {
			path: 'huishoubaojiaList',
			component: huishoubaojiaList
		}, {
			path: 'huishoubaojiaDetail',
			component: huishoubaojiaDetail
		}, {
			path: 'huishoubaojiaAdd',
			component: huishoubaojiaAdd
		}
		, {
			path: 'shangmendizhiList',
			component: shangmendizhiList
		}, {
			path: 'shangmendizhiDetail',
			component: shangmendizhiDetail
		}, {
			path: 'shangmendizhiAdd',
			component: shangmendizhiAdd
		}
		, {
			path: 'huishouwanchengList',
			component: huishouwanchengList
		}, {
			path: 'huishouwanchengDetail',
			component: huishouwanchengDetail
		}, {
			path: 'huishouwanchengAdd',
			component: huishouwanchengAdd
		}
		, {
			path: 'menuList',
			component: menuList
		}, {
			path: 'menuDetail',
			component: menuDetail
		}, {
			path: 'menuAdd',
			component: menuAdd
		}
		, {
			path: 'discusssheyingzuopinList',
			component: discusssheyingzuopinList
		}, {
			path: 'discusssheyingzuopinDetail',
			component: discusssheyingzuopinDetail
		}, {
			path: 'discusssheyingzuopinAdd',
			component: discusssheyingzuopinAdd
		}
		, {
			path: 'discussqicaibaikeList',
			component: discussqicaibaikeList
		}, {
			path: 'discussqicaibaikeDetail',
			component: discussqicaibaikeDetail
		}, {
			path: 'discussqicaibaikeAdd',
			component: discussqicaibaikeAdd
		}
		, {
			path: 'discussqicaizulinList',
			component: discussqicaizulinList
		}, {
			path: 'discussqicaizulinDetail',
			component: discussqicaizulinDetail
		}, {
			path: 'discussqicaizulinAdd',
			component: discussqicaizulinAdd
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
