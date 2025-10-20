<template>
  <div class="wrapper">
    <vue-particles
        class="particle_style"
        color="#DAA520"
        :particleOpacity="0.7"
        :particlesNumber="100"
        shapeType="circle"
        :particleSize="4"
        linesColor="#8DD1FE"
        :linesWidth="1"
        :lineLinked="true"
        :lineOpacity="0.4"
        :linesDistance="150"
        :moveSpeed="3"
        :hoverEffect="true"
        hoverMode="grab"
        :clickEffect="true"
        clickMode="push"
        position:absolute
    >
    </vue-particles>

    <div
        style="margin: 100px auto; background-color: gainsboro; width: 420px; height: 500px; padding:20px 60px; border-radius: 10px">
      <div style="margin: 10px 0; text-align: center; font-size: 24px"><b>找回密码</b></div>
      <el-form :model="user" :rules="loginRules" ref="loginForm">
        <el-form-item prop="username" style="margin-top: 50px">
          <el-input size="medium" style="margin: 10px 0" placeholder="请输入学号" prefix-icon="el-icon-user"
                    v-model="user.username"></el-input>
        </el-form-item>

        <el-form-item style="margin: 10px 0; text-align: center">

          <div style="margin-right: 50px;margin-top: 50px">
            <el-button style="margin-left: 50px" type="primary" size="middle" autocomplete="off" @click="forget">确认</el-button>
          </div>


          <div style="margin-top: 150px">
            <el-button type='text' class="textbtn" @click="$router.push('/login')">回到登录</el-button>
          </div>

        </el-form-item>
      </el-form>
      <baidu-map @ready="handler"></baidu-map>
    </div>
  </div>
</template>

<script>
import SIdentify from "@/components/Identify";
import {setRoutes} from "@/router";

export default {
  name: "Login",
  components: {
    SIdentify
  },
  data() {
    // 自定义验证规则：验证码验证规则
    const validateVerifycode = (rule, value, callback) => {
      if (value === '') {
        callback(new Error('请输入验证码'))
      } else if (value !== this.identifyCode) {
        callback(new Error('验证码不正确'))
      } else {
        callback()
      }
    }
    return {
      user: {
        username: '',
        password: '',
        verifycode: '',
      },
      identifyCodes: '1234567890abcdefjhijklinopqrsduvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ',
      identifyCode: '',
      loginRules: {
        username: [{required: true, message: '请输入学号', trigger: 'blur'},
          {min: 3, max: 11, message: '长度在3到11个字符', trigger: 'blur'}],
        password: [{required: true, message: '请输入密码', trigger: 'blur'},
          {min: 3, max: 8, message: '长度在3到8个字符', trigger: 'blur'}],
        verifycode: [{required: true, trigger: 'blur', validator: validateVerifycode},]
      }
    }
  },
  created() {


  },
  mounted() {
    // 验证码初始化
    this.identifyCode = ''
    this.makeCode(this.identifyCodes, 4)
  },
  methods: {
    //百度地图初始化
    handler({ BMap, map }) {
      const that = this;
      var geolocation = new BMap.Geolocation();
      geolocation.getCurrentPosition(function(r) {
        if (this.getStatus() == BMAP_STATUS_SUCCESS) {
          localStorage.setItem("location",r.address.province+r.address.city)
        } else {
          alert("failed" + this.getStatus());
        }
      });
    },
    
    // 切换验证码
    refreshCode() {
      this.identifyCode = ''
      this.makeCode(this.identifyCodes, 4)
    },
    // 生成四位随机验证码
    makeCode(o, l) {
      for (let i = 0; i < l; i++) {
        this.identifyCode += this.identifyCodes[this.randomNum(0, this.identifyCodes.length)]
      }
      //补全验证码
      this.user.verifycode=this.identifyCode
    },
    // 生成随机数
    randomNum(min, max) {
      return Math.floor(Math.random() * (max - min) + min)
    },
    // 找回密码
    forget(){
      this.request.get("/user/username/"+this.user.username).then(res=>{
        if (res.code==='200'){
          this.$router.push("/check?username="+this.user.username)
        }
        else {
          this.$message.error("此用户名不存在")
        }
      })
    }
  }
}
</script>

<style>
.wrapper {
  height: 100vh;
  /*background-image: linear-gradient(to bottom, #096555, #ffffff);*/
  background-image: url("~@/assets/img_1.png");
  overflow: hidden;
}

.identifybox {
  display: flex;
  justify-content: space-between;
  margin: 10px 20px;
}

.particle_style {
  width: 100%;
  height: 100%;
  position: fixed;
  /*background: #3E3E3E;*/
}
</style>