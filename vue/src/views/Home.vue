<template>
  <div class="home" :style="{'background-image':  
      'url(' + this.defaultImg + ')'}">

    <div class="two">
      <div class="three" v-for="(item, index) in items" :key="index" ref="three"></div>
    </div>

  </div>
</template>


<script>

export default {
  name: "Home",
  data(){
    return{
      items: 800,
      distance: 800,
      activeNames: ['0'],
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {},
      notice: [],
      noticeRich: [],
      defaultImg:'http://localhost:8081/file/b76e48fca1d443028dd0c2c023377ec3.jpg',
    }
  },
  created() {
    if (this.user.id==null){
      this.$router.push("/login")
    };
    this.load()
  },
  mounted() {
    const starArr = this.$refs.three
    starArr.forEach(item => {
      const speed = 0.2 + (Math.random() * 1)
      const thisDistance = this.distance + (Math.random() * 360)
      item.style.transformOrigin = `0 0 ${thisDistance}px`
      item.style.transform = `translate3d(0, 0, -${thisDistance}px) rotateY(${(Math.random() * 360)}deg) rotateX(${(Math.random() * -50)}deg) scale(${speed})`
    })
  },
  methods:{
    // 搜索
    load(){
      this.request.get("/title/one").then(res=>{
        this.defaultImg=res.data
        console.info("load-content:"+res.data)
        console.info("load-this.defaultImg:"+this.defaultImg)
        
      })
      this.request.get("/role").then(res=>{
        this.roles=res.data
      })
    },
  }

  }
</script>

<style scoped>
.background_style {
  width: 100%;
  height: 130%;
  position: fixed;
  background-size: 80% 80%;
  background-repeat: no-repeat;
}

* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

.home {
  margin-left: 30px;
  width: 90%;
  height: 110%;
  position: fixed;
  background-size: 90% 80%;
  background-repeat: no-repeat;

  /*background: radial-gradient(260% 67% at bottom center, #80DEEA 10%, #CE93D8 40%, #00838F 65%, #263238 130%);*/
  /*background-image: url("../assets/img_5.jpg");*/


  overflow: hidden;
}

.two {
  position: absolute;
  left: 50%;
  transform-style: preserve-3d;
  /* transition: perspective(500 deg);*/
  perspective-origin: 50% 100%;
  -webkit-perspective-origin: 50% 100%;
  -moz-perspective-origin: 50% 100%;
  animation: xinkon 90s linear infinite;
  bottom: -100px;
}

.three {
  width: 2px;
  height: 2px;
  background: #FFF9C4;
  position: absolute;
  top: 0;
  left: 0;
  backface-visibility: hidden;
  -webkit-backface-visibility: hidden;
  -moz-backface-visibility: hidden;
  -ms-backface-visibility: hidden;
}


@keyframes xinkon {
  0% {
    transform: perspective(400px) rotateZ(20deg) rotateX(-40deg) rotateY(0);
  }
  100% {
    transform: perspective(400px) rotateZ(20deg) rotateX(-40deg) rotateY(-360deg);
  }
}
</style>