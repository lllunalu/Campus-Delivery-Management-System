import Vue from 'vue'
import App from './App.vue'
import router from './router'
import store from './store'
import ElementUI from 'element-ui';
import 'element-ui/lib/theme-chalk/index.css';
import './assets/global.css'
import request from "@/utils/request";
import VueParticles from 'vue-particles'
Vue.config.productionTip = false

//main.js全局注册富文本编辑器
import mavonEditor from 'mavon-editor'
import 'mavon-editor/dist/css/index.css'
//use
Vue.use(mavonEditor)
Vue.use(VueParticles)
import BaiduMap from 'vue-baidu-map'
Vue.use(BaiduMap, {
  // ak: "PBXo09Ax45uEOH7rwDg90ZhUznPE2kA3"
  ak: "DmyCNxfGGWe9FtB9QFWgXKRXQ3eCQO3C"
})


Vue.use(ElementUI,{size:"small"});

Vue.prototype.request=request

new Vue({
  router,
  store,
  render: h => h(App)
}).$mount('#app')
