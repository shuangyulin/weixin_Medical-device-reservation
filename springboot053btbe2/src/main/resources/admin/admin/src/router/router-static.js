import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
	import news from '@/views/modules/news/list'
	import yiliaoqixie from '@/views/modules/yiliaoqixie/list'
	import guihaixiaodu from '@/views/modules/guihaixiaodu/list'
	import zuyongyuding from '@/views/modules/zuyongyuding/list'
	import syslog from '@/views/modules/syslog/list'
	import storeup from '@/views/modules/storeup/list'
	import discussyiliaoqixie from '@/views/modules/discussyiliaoqixie/list'
	import popupremind from '@/views/modules/popupremind/list'
	import yonghu from '@/views/modules/yonghu/list'
	import chat from '@/views/modules/chat/list'
	import qixieleixing from '@/views/modules/qixieleixing/list'
	import config from '@/views/modules/config/list'
	import yijianfankui from '@/views/modules/yijianfankui/list'
	import newstype from '@/views/modules/newstype/list'


//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/news',
		name: '系统公告',
		component: news
	}
	,{
		path: '/yiliaoqixie',
		name: '医疗器械',
		component: yiliaoqixie
	}
	,{
		path: '/guihaixiaodu',
		name: '归还消毒',
		component: guihaixiaodu
	}
	,{
		path: '/zuyongyuding',
		name: '租用预订',
		component: zuyongyuding
	}
	,{
		path: '/syslog',
		name: '系统日志',
		component: syslog
	}
	,{
		path: '/storeup',
		name: '我的收藏',
		component: storeup
	}
	,{
		path: '/discussyiliaoqixie',
		name: '医疗器械评论',
		component: discussyiliaoqixie
	}
	,{
		path: '/popupremind',
		name: '弹窗提醒',
		component: popupremind
	}
	,{
		path: '/yonghu',
		name: '用户',
		component: yonghu
	}
	,{
		path: '/chat',
		name: '联系客服',
		component: chat
	}
	,{
		path: '/qixieleixing',
		name: '器械类型',
		component: qixieleixing
	}
	,{
		path: '/config',
		name: '轮播图管理',
		component: config
	}
	,{
		path: '/yijianfankui',
		name: '意见反馈',
		component: yijianfankui
	}
	,{
		path: '/newstype',
		name: '系统公告分类',
		component: newstype
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
