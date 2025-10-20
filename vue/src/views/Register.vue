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
    </vue-particles><!--粒子背景-->
    <div style="margin: 15px auto; background-color: gainsboro; width: 500px; height: 690px; padding:10px 100px; border-radius: 10px">
      <div style="margin-bottom: 30px; text-align: center; font-size: 24px"><b>注 册</b></div>
      <!--Form 组件提供了表单验证的功能，只需要通过 rules 属性传入约定的验证规则，并将 Form-Item 的 prop 属性设置为需校验的字段名即可-->
      <el-form :model="registerModel" :rules="registerRules" ref="registerForm"><!--model指定表单使用的数据,rules 属性设置校验规则,ref 属性涉及Dom 元素的获取-->
        <el-form-item prop="username"><!--prop 属性绑定校验规则-->
          <el-input size="medium" placeholder="请输入学号" prefix-icon="el-icon-user" v-model="registerModel.username"></el-input>
        </el-form-item>
        <el-form-item prop="password">
          <el-input size="medium" placeholder="请输入密码" prefix-icon="el-icon-lock" show-password
                    v-model="registerModel.password"></el-input>
        </el-form-item>
        <el-form-item prop="rpassword">
          <el-input size="medium" placeholder="请确认密码" prefix-icon="el-icon-lock" show-password
                    v-model="registerModel.rpassword"></el-input>
        </el-form-item>
        <el-form-item prop="nickname">
          <el-input size="medium" placeholder="请输入用户名" prefix-icon="el-icon-price-tag"
                    v-model="registerModel.nickname"></el-input>
        </el-form-item>
        <el-form-item prop="phone">
          <el-input size="medium" placeholder="请输入手机号" prefix-icon="el-icon-phone-outline"
                    v-model="registerModel.phone"></el-input>
        </el-form-item>
        <el-form-item prop="email">
          <el-input size="medium" placeholder="请输入邮箱" prefix-icon="el-icon-position"
                    v-model="registerModel.email"></el-input>
        </el-form-item>
        <el-form-item>
          <el-radio v-model="registerModel.gender" label="男" style="margin:0 70px">男</el-radio>
          <el-radio v-model="registerModel.gender" label="女">女</el-radio>
        </el-form-item>
        <el-form-item prop="verifycode">
          <el-input v-model="registerModel.verifycode" placeholder="请输入验证码"
                    style="margin: 0 20px;width: 250px"></el-input>
        </el-form-item>
        <el-form-item><!--验证码生成-->
          <div class="identifybox">
            <div @click="refreshCode">
              <s-identify :identifyCode="identifyCode"></s-identify>
            </div>
            <el-button @click="refreshCode" type='text' class="textbtn">看不清，换一张</el-button>
          </div>
        </el-form-item>
        <el-form-item style="margin: 0px 0; text-align: center">
          <el-button type="warning" size="middle" autocomplete="off" @click="$router.push('/login')">返回登录</el-button>
          <el-button style="margin-left: 50px" type="primary" size="middle" autocomplete="off" @click="register">确定注册
          </el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script>
import SIdentify from "@/components/Identify";//引入图形验证码组件

export default {
  name: "Register",
  components: {
    SIdentify
  },//注册图形验证码组件
  data() {
    // 自定义验证规则：验证码验证规则
    const validateVerifycode = (rule, value, callback) => {
      if (value === '') {
        callback(new Error('请输入验证码'))
      } else if (value !== this.identifyCode) {
        console.log('validateVerifycode:', value)
        callback(new Error('验证码不正确'))
      } else {
        callback()
      }
    }
    return {
      registerModel: {
        username: '',
        nickname: '',
        password: '',
        rpassowrd: '',
        phone: '',
        email: '',
        verifycode: '',
        gender: '男',
      },//初始化表单界面
      identifyCodes: '1234567890abcdefjhijklinopqrsduvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ',//验证码随机数范围
      identifyCode: '',//验证码初始值
      registerRules: {//注册规则
        username: [{required: true, message: '请输入学号', trigger: 'blur'},
          {min: 3, max: 11, message: '长度为在3到11个字符', trigger: 'blur'}],
        password: [{required: true, message: '请输入密码', trigger: 'blur'},
          {min: 3, max: 8, message: '长度在3到8个字符', trigger: 'blur'}],
        rpassword: [{required: true, message: '请确认密码', trigger: 'blur'},
          {min: 3, max: 8, message: '长度在3到8个字符', trigger: 'blur'}],
        nickname: [{required: true, message: '请输入昵称', trigger: 'blur'}],
        phone: [{required: true, message: '请输入手机号', trigger: 'blur'},
          {min: 11, max: 11, message: '长度为 11 个字符', trigger: 'blur'}],
        email: [{required: true, message: '请输入邮箱', trigger: 'blur'}],
        verifycode: [{required: true, trigger: 'blur', validator: validateVerifycode},]
      }
    }
  },
  created() {
  },
  mounted() {
    // 刷新界面则产生随机验证码
    this.identifyCode = ''
    this.makeCode(this.identifyCodes, 4)
  },
  methods: {
    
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
      this.registerModel.verifycode=this.identifyCode
    },
    // 生成随机整数
    randomNum(min, max) {
      return Math.floor(Math.random() * (max - min) + min)
    },
    // 注册
    register() {
      this.$refs['registerForm'].validate((valid) => {
        if (valid) {  // 表单校验合法
          if (this.registerModel.upwd !== this.registerModel.ucpwd) {
            this.$message.error("两次输入的密码不一致")
            return false
          } else {
            this.request.post("/user/register", this.registerModel).then(res => {
              if (res.code === '200') {
                this.$message.success("注册成功")
                this.$router.push("/login")
              } else {
                this.$message.error(res.msg)
              }
            })
          }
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
  margin-top: 10px;
  margin-left: 20px;
  margin-right: 20px;
}

.particle_style {
  width: 100%;
  height: 100%;
  position: fixed;
  /*background: #3E3E3E;*/
}
</style>