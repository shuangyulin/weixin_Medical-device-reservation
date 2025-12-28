const base = {
    get() {
        return {
            url : "http://localhost:8080/springboot053btbe2/",
            name: "springboot053btbe2",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springboot053btbe2/front/h5/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "医疗器械预定小程序"
        } 
    }
}
export default base
