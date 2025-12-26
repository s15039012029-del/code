const base = {
    get() {
        return {
            url : "http://localhost:8080/springboot44f24/",
            name: "springboot44f24",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springboot44f24/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "基于Spring Boot的自习室座位管理系统"
        } 
    }
}
export default base
