<template>
  <div>
    <el-card style="margin: 10px 0">
      <div style="padding-bottom: 20px; font-size: 24px;text-align: center">欢迎使用校园代取系统！</div>

      <div style="margin: 10px 0">
        <div style="padding: 10px 0; border-bottom: 1px dashed #ccc">
          <div class="pd-10" style="font-size: 20px; color: red; cursor: pointer">
            系统名称:
          </div>
          <div class="pd-10" style="font-size: 15px; color: black; cursor: pointer">
            {{ this.tableData.name }}
          </div>
          <div class="pd-10" style="font-size: 20px; color: red; cursor: pointer">
            系统简介:
          </div>
          <div class="pd-10" style="font-size: 15px; color: black; cursor: pointer">
            {{ this.tableData.introduction }}
          </div>
          <div class="pd-10" style="font-size: 20px; color: green; cursor: pointer">
            我们实现该系统目标:
          </div>
          <div class="pd-10" style="font-size: 15px; color: black; cursor: pointer">
            {{ this.tableData.target }}
          </div>
          <div class="pd-10" style="font-size: 20px; color: green; cursor: pointer">
            系统使用说明:
          </div>
          <div class="pd-10" style="font-size: 15px; color: black; cursor: pointer">
            {{ this.tableData.signify }}
          </div>
          <div class="pd-10" style="font-size: 20px; color: #E6A23C; cursor: pointer">
            系统详情:
          </div>
           <el-card style="font-size: 15px; color: black; cursor: pointer">
              <div v-html="content"></div>
            </el-card>
          <div class="pd-10" style="font-size: 20px; color: #3F5EFB; cursor: pointer">
            系统维护人姓名:
          </div>
          <div class="pd-10" style="font-size: 15px; color: black; cursor: pointer">
            {{ this.tableData.maintainName }}
          </div>
          <div class="pd-10" style="font-size: 20px; color: #3F5EFB; cursor: pointer">
            系统维护人电话:
          </div>
          <div class="pd-10" style="font-size: 15px; color: black; cursor: pointer">
            {{ this.tableData.maintainPhone }}
          </div>

        </div>
      </div>

    </el-card>
  </div>

</template>

<script>
import E from "wangeditor"
let editor;
export default {
  name: "IntroduceCenter",
  data(){
    return {
      user:localStorage.getItem("user")? JSON.parse(localStorage.getItem("user")) : {},
      noticeRich: [],
      tableData: {},
      total: 0,
      content: '',
      dialogFormVisible1: true,
    }
  },
  created() {
    this.load()
  },

  methods:{
    async getUser() {
      return (await this.request.get("/user/username/" + this.user.username)).data
    },
    handleAvatarSuccess(res){
      console.log(res)
      this.form.avatarUrl= res
    },
    load() {
      console.log("load:")
      this.request.get("/introduce/show").then(res => {
        console.log("res.data:"+res.data)
        console.log("res.data.name:"+res.data.name)
        this.tableData = res.data
        this.content = this.tableData.content
      })
    },
  }
}
</script>

<style scoped>
.avatar-uploader {
  text-align: center;
  padding-bottom: 10px;
}
.avatar-uploader .el-upload {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
}
.avatar-uploader .el-upload:hover {
  border-color: #409EFF;
}
.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 138px;
  height: 138px;
  line-height: 138px;
  text-align: center;
}
.avatar {
  width: 138px;
  height: 138px;
  display: block;
}
</style>