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
      <div style="margin: 10px 0; text-align: center; font-size: 24px"><b>选择验证方式</b></div>
      <el-form>

        <el-form-item style="margin: 80px 0; text-align: center">
          <div style="margin-top: 10px">
            <el-button type="warning" size="middle" @click="$router.push('/checkQuestion?username='+username)">通过密保问题修改</el-button>
          </div>
          <div style="margin-top: 80px;margin-right: 50px">
            <el-button style="margin-left: 50px" type="primary" size="middle"  @click="$router.push('/checkEmail?username='+username)">通过邮箱验证修改</el-button>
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

export default {
  name: "Forget",
  components: {
    SIdentify
  },
  data() {
    return {
      username:this.$route.query.username
    }
  },
  created() {
  },
  mounted() {

  },
  methods: {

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