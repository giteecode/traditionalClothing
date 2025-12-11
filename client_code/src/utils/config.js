const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
			menuList:[
				{
					name: '服饰',
					icon: 'icon-t-shirt--fill',
					child:[

						{
							name:'服饰信息',
							url:'/index/fushixinxiList'
						},
					]
				},
				{
					name: '社区讨论',
					icon: 'icon-common35',
					child:[

						{
							name:'社区讨论',
							url:'/index/forumList'
						},
					]
				},
				{
					name: '文化解说',
					icon: 'icon-common8',
					child:[

						{
							name:'文化解说',
							url:'/index/wenhuajieshuoList'
						},
					]
				},
			]
        }
    },
    getProjectName(){
        return {
            projectName: `基于SpringBoot的传统服饰文化体验平台的设计与实现`
        } 
    }
}
export default config
