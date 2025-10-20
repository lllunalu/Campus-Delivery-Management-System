<template>

    <el-container style="min-height: 100vh;">

      <el-aside :width="sideWidth + 'px'" style="background-color: rgb(238, 241, 246);box-shadow: 2px 0 6px rgb(0 21 41 / 35%)">
        <Aside :isCollapse="isCollapse"/>
      </el-aside>

      <el-container>

        <el-header style="border-bottom:1px solid #ccc;width: 100%;">
        <Header :collapse-btn-class="collapseBtnClass" :collapse="collapse" :user="user"/>
        </el-header>

        <el-main>
          <router-view @refreshUser="getUser"/>
        </el-main>

      </el-container>

    </el-container>

</template>

<script>

import Aside from "@/components/Aside";
import Header from "@/components/Header";

export default {
  name: 'HomeView',
  components: {
    Header,
    Aside
  },
  data() {
    return {
      collapseBtnClass: 'el-icon-s-fold',
      isCollapse: false,
      sideWidth: 200,
      user: {}
    }
  },
  comments: {
  Aside,
  Header
  },
  created() {
    //一开始拿后台最新的数据
    this.getUser()
  },
  methods:{
    collapse(){
      this.isCollapse=!this.isCollapse
      if (this.isCollapse){
        this.sideWidth = 64
        this.collapseBtnClass = 'el-icon-s-unfold'
      }else {
        this.sideWidth=200
        this.collapseBtnClass = 'el-icon-s-fold'
      }
    },
    getUser(){
      let user = localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : ""
      //从后台获取User数据
      if (user) {
        // 从后台获取User数据
        this.request.get("/user/username/" + user.username).then(res => {
          // 重新赋值后台的最新User数据
          this.user = res.data
        })
      }
    },
  }
}
</script>


<style>
.el-header {
  background-color: #B3C0D1;
  color: #333;
  line-height: 60px;
}

.el-aside {
  color: #333;
}
</style>