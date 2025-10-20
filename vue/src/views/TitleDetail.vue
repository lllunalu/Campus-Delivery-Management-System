<template>
  <div style="color: #666">
    <div style="margin: 20px 0; ">
      <el-button  @click="$router.push('/Title')" type="primary" size="small" style="margin-left: 0px">返回</el-button>
      <div style="font-size: 14px; margin-top: 10px" @click="$router.push('/TitleDetail?id=' + item.id)">
        <i class="el-icon-user-solid"></i> <span>背景名称:{{ orders.nam }}</span>
      </div>
      <div style="font-size: 14px; margin-top: 10px">
        <i class="el-icon-user-solid"></i> <span>是否使用:{{ orders.usr }}</span>
      </div>
    </div>

    <div style="margin: 20px 0">
      <mavon-editor
          class="md"
          :value="orders.content"
          :subfield="false"
          :defaultOpen="'preview'"
          :toolbarsFlag="false"
          :editable="false"
          :scrollStyle="true"
          :ishljs="true"
      />
    </div>

  </div>
</template>

<script>

export default {
  name: "TitleDetail",
  data() {
    return {
      orders: {},
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {},
      comments: [],
      commentForm: {},
      id: this.$route.query.id,
      dialogFormVisible: false
    }
  },
  created() {
    this.load()
  },
  methods: {
    ordersOperate(){
      this.request.get("/title/operate/"+this.id).then(res=>{
        if (res.code==='200'){
          this.$message.success("操作成功")
          this.load()
        }else {
          this.$message.error(res.msg)
        }
      })
    },
    load() {
      console.info("load-id:"+this.id)
      this.request.get("/title/" + this.id).then(res => {
        this.orders = res.data
        console.info("tload-content:"+this.orders.content)
      })
    },
    
  }
}
</script>

<style scoped>

</style>
