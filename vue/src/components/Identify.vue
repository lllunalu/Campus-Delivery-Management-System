<template><!--使用canvas来生成图形验证码-->
  <div class="s-canvas">
    <canvas id="s-canvas" :width="contentWidth" :height="contentHeight"></canvas>
  </div>
</template>
<script>
export default{
  name: 'SIdentify',
  props: {//接收父组件传递过来的参数
    identifyCode: {//默认注册码
      type: String,
      default: '1234'
    },
    fontSizeMin: {//字体最小值
      type: Number,
      default: 20
    },
    fontSizeMax: {//字体最大值
      type: Number,
      default: 35
    },
    backgroundColorMin: {// 验证码图片背景色最小值
      type: Number,
      default: 180
    },
    backgroundColorMax: {// 验证码图片背景色最大值
      type: Number,
      default: 240
    },
    colorMin: {//字体颜色最小值
      type: Number,
      default: 50
    },
    colorMax: {//字体颜色最大值
      type: Number,
      default: 160
    },
    lineColorMin: {// 背景干扰线颜色最小值
      type: Number,
      default: 40
    },
    lineColorMax: {// 背景干扰线颜色最大值
      type: Number,
      default: 180
    },
    dotColorMin: {// 背景干扰点颜色最小值
      type: Number,
      default: 0
    },
    dotColorMax: {// 背景干扰点颜色最大值
      type: Number,
      default: 255
    },
    contentWidth: {// 容器宽度
      type: Number,
      default: 112
    },
    contentHeight: {// 容器高度
      type: Number,
      default: 38
    }
  },
  methods: {//监听方法
    // 生成一个随机数
    randomNum (min, max) {
      return Math.floor(Math.random() * (max - min) + min)
    },
    // 生成一个随机的颜色
    randomColor (min, max) {
      let r = this.randomNum(min, max)
      let g = this.randomNum(min, max)
      let b = this.randomNum(min, max)
      return 'rgb(' + r + ',' + g + ',' + b + ')'
    },
    drawPic () {//绘制图片
      let canvas = document.getElementById('s-canvas')//得到canvas
      let ctx = canvas.getContext('2d')//得到canvas上下文环境
      ctx.textBaseline = 'bottom'//设置或返回在绘制文本时使用的当前文本基线
      // 绘制背景
      ctx.fillStyle = this.randomColor(this.backgroundColorMin, this.backgroundColorMax)
      ctx.fillRect(0, 0, this.contentWidth, this.contentHeight)
      // 绘制文字及干扰点线
      for (let i = 0; i < this.identifyCode.length; i++) {
        this.drawText(ctx, this.identifyCode[i], i)
      }
      this.drawLine(ctx)
      this.drawDot(ctx)
    },
    drawText (ctx, txt, i) {//绘制文本
      ctx.fillStyle = this.randomColor(this.colorMin, this.colorMax)// 随机生成字体颜色
      ctx.font = this.randomNum(this.fontSizeMin, this.fontSizeMax) + 'px SimHei'// 随机生成字体大小
      let x = (i + 1) * (this.contentWidth / (this.identifyCode.length + 1))
      let y = this.randomNum(this.fontSizeMax, this.contentHeight - 5)
      var deg = this.randomNum(-45, 45)
      // 修改坐标原点和旋转角度
      ctx.translate(x, y)
      ctx.rotate(deg * Math.PI / 180)
      ctx.fillText(txt, 0, 0)
      // 恢复坐标原点和旋转角度
      ctx.rotate(-deg * Math.PI / 180)
      ctx.translate(-x, -y)
    },
    drawLine (ctx) {// 绘制干扰线
      for (let i = 0; i < 3; i++) {
        ctx.strokeStyle = this.randomColor(this.lineColorMin, this.lineColorMax)//随机生成绘图颜色
        ctx.beginPath()//清除原来的痕迹
        ctx.moveTo(this.randomNum(0, this.contentWidth), this.randomNum(0, this.contentHeight))//从一个点开始绘图
        ctx.lineTo(this.randomNum(0, this.contentWidth), this.randomNum(0, this.contentHeight))//绘图终点
        ctx.stroke()//绘制
      }
    },
    drawDot (ctx) {// 绘制干扰点
      for (let i = 0; i < 30; i++) {
        ctx.fillStyle = this.randomColor(0, 255)
        ctx.beginPath()
        ctx.arc(this.randomNum(0, this.contentWidth), this.randomNum(0, this.contentHeight), 1, 0, 2 * Math.PI)
        ctx.fill()
      }
    }
  },
  watch: {//监听值变化
    identifyCode () {
      this.drawPic()
    }
  },
  mounted () { //页面初始化
    this.drawPic()
  }
}
</script>