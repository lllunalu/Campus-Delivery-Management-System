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
      <div style="margin: 10px 0; text-align: center; font-size: 24px"><b>根据邮箱验证码修改密码</b></div>
      <el-form :model="user" ref="loginForm">
        <el-form-item prop="code" style="margin-top: 50px">
          <el-input size="medium" style="margin: 10px 0" placeholder="请输入验证码(4位数字)" prefix-icon="el-icon-user"
                    v-model="user.code"></el-input>
        </el-form-item>

        <el-form-item style="margin: 10px 0; text-align: center">

          <div style="margin-right: 50px;margin-top: 50px">

            <el-button style="margin-left: 50px" type="warning" size="middle" autocomplete="off" @click="getCode">获取邮箱验证码</el-button>
          </div>

          <div style="margin-right: 50px;margin-top: 50px">

            <el-button style="margin-left: 50px" type="primary" size="middle" autocomplete="off" @click="check">确认</el-button>
          </div>


          <div style="margin-top: 50px">
            <el-button type='text' class="textbtn" @click="$router.push('/login')">回到登录</el-button>
          </div>

        </el-form-item>
      </el-form>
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
      username:this.$route.query.username,
      user: {
        code: '',
        password: '',
        email: '',
      },
      identifyCodes: '1234567890abcdefjhijklinopqrsduvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ',
      identifyCode: '',
    }
  },
  created() {
    this.user.username=this.username
    this.request.get("/user/forget/question/"+this.username).then(res => {
      this.user.email=res.data.email
    })
  },
  mounted() {
    // 验证码初始化
    this.identifyCode = ''
    this.makeCode(this.identifyCodes, 4)
  },
  methods: {
    getCode(){
      this.request.get("/user/forget/email/"+this.username).then(res=>{
          if (res.code==='200'){
            this.$message.success("验证码发送成功，请确认")
          }else {
            this.$message.error(res.msg)
          }
      })
    },
    check(){
      this.user.username=this.username
      this.request.post('/user/forget/emailCheck',this.user).then(res=>{
        if (res.code==='200'){
          this.$message.success("验证成功")
          this.$router.push("/changePassword?username="+this.username)
        }else {
          this.$message.error("输入的邮箱验证码不正确")
        }
      })
    },
    // 生成随机数
    randomNum(min, max) {
      return Math.floor(Math.random() * (max - min) + min)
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