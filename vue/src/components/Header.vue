<template>
  <div style="font-size: 12px;line-height: 60px;display: flex">
    <div style="flex: 1;font-size: 18px">
      <span :class="collapseBtnClass" style="cursor: pointer" @click="collapse"></span>

        <el-breadcrumb separator="/" style="display: inline-block;margin-left: 10px;color: black">
          <el-breadcrumb-item :to="'/'">首页</el-breadcrumb-item>
          <el-breadcrumb-item>{{currentPathName}}</el-breadcrumb-item>
        </el-breadcrumb>

    </div>

    <div style="position: relative;right: 50px;">
      <el-tag size="medium" type="danger" v-if="user.role === 'ROLE_ADMIN'">管理员</el-tag>
      <el-tag size="medium" type="" v-if="user.role === 'ROLE_DELIVERER'">送货人</el-tag>
      <el-tag size="medium" type="success" v-if="user.role === 'ROLE_RECEIVER'">收货人</el-tag>
    </div>



    <div style="position: relative;right: 35px;">
      {{ new Date().getFullYear() +'年' +(new Date().getMonth() + 1).toString().padStart(2,'0')+ '月' + new Date().getDate().toString().padStart(2,'0') + '日'}}
    </div>

    <div style="width: 40px;height: 40px;line-height: 40px;float: left; position: relative;top: 10px;right: 25px;border-radius: 50%;background-color: #1E90FF;
        font-size: 10px;color: #ffffff;text-align: center;cursor: pointer;box-shadow: 0 0 30px rgba(0,0,0,.2);" @click="sign">
      打卡
    </div>

    <div id="container"></div>

    <el-dropdown style="width: 150px; cursor: pointer">

      <div>

        <img :src="user.avatarUrl" style="width: 30px;border-radius: 50%;position: relative;top: 10px;right: 5px">
        <span>{{user.nickname}}<i class="el-icon-arrow-down" style="margin-left: 5px"></i></span>
      </div>

      <el-dropdown-menu slot="dropdown" style="width: 100px;text-align: center">

          <el-dropdown-item style="font-size: 14px;padding: 5px 0">
            <span style="text-decoration: none;" @click="changeRole" v-if="user.role !== 'ROLE_ADMIN'">切换身份</span>
          </el-dropdown-item>
        <el-dropdown-item style="font-size: 14px;padding: 5px 0">
          <span style="text-decoration: none;" @click="toPerson">个人信息</span>
        </el-dropdown-item>
        <el-dropdown-item style="font-size: 14px;padding: 5px 0">
          <span style="text-decoration: none;" @click="logout">退出</span>
        </el-dropdown-item>
      </el-dropdown-menu>
    </el-dropdown>
  </div>
</template>

<script>

export default {
  name: "Header",
  props:{
    collapseBtnClass:String,
    collapse:Function,
    user: Object
  },
  mounted() {

  },
  created() {
  },
  data(){
    return{

    }
  },
  methods:{
    sign(){
      const location = localStorage.getItem("location")
      const nickname = this.user.nickname
      this.request.post("/sign",{
        user:nickname,
        location:location
      }).then(res=>{
        if (res.code==='200'){
          this.$message.success("打卡成功")
        }else {
          this.$message.error(res.msg)
        }
      })
    },
    logout(){
      this.$router.push("/login")
      localStorage.removeItem("user")
      this.$message.success("退出成功")
    },
    toPerson(){
      this.$router.push("/person")
    },
    changeRole(){
      this.request.get("/role/change/"+this.user.id,{
      }).then(res=>{
        if (res.code='200'){
          this.$message.success("切换成功")
          localStorage.removeItem("user")
          this.$router.push("/login")
        }else {
          this.$message.error("切换失败")
        }

      })
    },
  },
  computed:{
    currentPathName(){
      return this.$store.state.currentPathName
    }
  },
  watch:{
    currentPathName(newVal,oldVal){
    }
  }
}
</script>

<style scoped>
.router-link-active {
  text-decoration: none;
  color: yellow;
}
a{
  text-decoration: none;
}
</style>