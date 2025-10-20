<template>
  <div>
    <el-card style="margin: 10px 0">
      <div style="padding-bottom: 20px; font-size: 24px;text-align: center">校园代取系统公告中心</div>
      <el-collapse accordion v-for="(item, index) in noticeRich">
        <el-collapse-item :name="index + ''">
          <template slot="title">
            <span style="font-size: 20px; color: #E6A23C">{{ item.name }}</span><i style="color: #E6A23C" class="header-icon el-icon-info"></i>
            <span style="margin-left: 20px">{{ item.time }}</span>
          </template>
          <div>
            <div style="padding: 10px 0"><el-image :src="item.img"></el-image></div>
            <div v-html="item.content"></div>
          </div>
        </el-collapse-item>
      </el-collapse>
    </el-card>
  </div>

</template>

<script>
export default {
  name: "NoticeCenter",
  data(){
    return {
      user:localStorage.getItem("user")? JSON.parse(localStorage.getItem("user")) : {},
      noticeRich: [],
    }
  },
  created() {
    this.getUser().then(res => {
      this.form = res
    })

    this.request.get("/notice/type/2").then(res => {
      this.noticeRich = res.data.splice(0, 5)
    })
  },

  methods:{
    async getUser() {
      return (await this.request.get("/user/username/" + this.user.username)).data
    },
    handleAvatarSuccess(res){
      console.log(res)
      this.form.avatarUrl= res
    }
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