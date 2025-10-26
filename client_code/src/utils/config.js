const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
			menuList:[
				{
					name: '摄影作品管理',
					icon: '${frontMenu.fontClass}',
					child:[
						{
							name:'摄影作品',
							url:'/index/sheyingzuopinList'
						},
					]
				},
				{
					name: '器材百科管理',
					icon: '${frontMenu.fontClass}',
					child:[
						{
							name:'器材百科',
							url:'/index/qicaibaikeList'
						},
					]
				},
				{
					name: '器材租赁管理',
					icon: '${frontMenu.fontClass}',
					child:[
						{
							name:'器材租赁',
							url:'/index/qicaizulinList'
						},
					]
				},
				{
					name: '租赁车',
					icon: '${frontMenu.fontClass}',
					child:[
						{
							name:'租赁车',
							url:'/index/zulincheList'
						},
					]
				},
				{
					name: '器材回收管理',
					icon: '${frontMenu.fontClass}',
					child:[
						{
							name:'器材回收',
							url:'/index/qicaihuishouList'
						},
					]
				},
			]
        }
    },
    getProjectName(){
        return {
            projectName: "摄影器材租赁回收系统"
        } 
    }
}
export default config
