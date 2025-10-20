<template>
  <div style="color: #666">
    <div style="margin: 20px 0; ">
      <el-button type="primary" @click="$router.push('/OrdersCenter')" size="small" style="margin-left: 0px">返回</el-button>
      <el-button type="primary" @click="handleCollect(orders.id)" size="small" style="margin-left: 10px">收藏</el-button>
      <div class="pd-10" style="font-size: 20px; color: #3F5EFB; cursor: pointer">{{ orders.name }}
          <span style="margin-left: 20px;color: #2ecc71">订单状态:{{orders.state}}</span>
        <span style="color: red;margin-left: 30px">总价:{{ orders.price }}￥</span>
        <el-button class="ml-5" type="danger" @click="ordersOperate" size="small" style="margin-left: 30px" v-if="user.role==='ROLE_DELIVERER' && orders.state==='待接单'">接单</el-button>
      </div>
      <div style="font-size: 14px; margin-top: 10px">
        <i class="el-icon-user-solid"></i> <span>订单发布人:{{ orders.publishUserName }}</span>
        <i class="el-icon-time" style="margin-left: 20px"></i> <span>订单发布时间:  {{ orders.time }}</span>
        <i class="el-icon-user-solid" style="margin-left: 50px"></i> <span>订单接收人:{{ orders.receiveUserName }}</span>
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

    <div style="margin: 30px 0">
      <div style="margin: 10px 0">
        <div style="border-bottom: 1px solid orangered; padding: 10px 0; font-size: 20px">评论</div>
        <div style="padding: 10px 0" class="a">
          <el-input size="small" type="textarea" v-model="commentForm.content"></el-input>
        </div>
        <div class="pd-10" style="text-align: right">
          <el-button type="primary" size="small" @click="save">评论</el-button>
        </div>
      </div>

      <!--      评论列表-->
      <div>
        <div v-for="item in comments" :key="item.id" style="border-bottom: 1px solid #ccc; padding: 10px 0; ">
          <div style="display: flex">
            <div style="width: 100px; text-align: center">
              <el-image :src="item.avatarUrl" style="width: 50px; height: 50px; border-radius: 50%"></el-image>
            </div> <!--  头像-->
            <div style="flex: 1; font-size: 14px; padding: 5px 0; line-height: 25px">
              <b>{{ item.nickname }}：</b>
              <span>{{ item.content }}</span>

              <div style="display: flex; line-height: 20px; margin-top: 5px">
                <div style="width: 200px;">
                  <i class="el-icon-time"></i><span style="margin-left: 5px">{{ item.time }}</span>
                </div>
                <div style="text-align: right; flex: 1">
                  <el-button style="margin-left: 5px" type="text" @click="handleYeah(item.id,item.yeahUser)">点赞</el-button>
                  <el-button style="margin-left: 5px" type="text" @click="handleReply(item.id)">回复</el-button>
                  <el-button type="text" style="color: red" @click="del(item.id)" v-if="user.id === item.userId">删除</el-button>
                  <el-button type="text" style="color: red" @click="del(item.id)" v-else-if="user.role==='ROLE_ADMIN'">删除</el-button>
                </div>
              </div>
            </div>   <!--  内容-->
          </div>

          <div v-if="item.children.length"  style="padding-left: 200px;">
            <div v-for="subItem in item.children" :key="subItem.id"  style="background-color: #f0f0f0; padding: 5px 20px">
              <!--          回复列表-->
              <div style="font-size: 14px; padding: 5px 0; line-height: 25px">
                <div>
                  <b style="color: #3a8ee6" v-if="subItem.pnickname">@{{ subItem.pnickname }}</b>
                </div>
                <div style="padding-left: 5px">
                  <b>{{ subItem.nickname }}：</b>
                  <span>{{ subItem.content }}</span>
                </div>

                <div style="display: flex; line-height: 20px; margin-top: 5px; padding-left: 5px">
                  <div style="width: 200px;">
                    <i class="el-icon-time"></i><span style="margin-left: 5px">{{ subItem.time }}</span>
                  </div>
                  <div style="text-align: right; flex: 1">
                    <el-button style="margin-left: 5px" type="text" @click="handleReply(subItem.id)">回复</el-button>
                    <el-button type="text" style="color: red" @click="del(subItem.id)" v-if="user.id === subItem.userId">删除</el-button>
                  </div>
                </div>
              </div>   <!--  内容-->
            </div>

          </div>


        </div>
      </div>
    </div>


    <el-dialog title="回复" :visible.sync="dialogFormVisible" width="50%" >
      <el-form label-width="80px" size="small">
        <el-form-item label="回复内容">
          <el-input type="textarea" v-model="commentForm.contentReply" autocomplete="off"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false" size="small">取 消</el-button>
        <el-button type="primary" @click="save"  size="small">确 定</el-button>
      </div>
    </el-dialog>

  </div>
</template>

<script>

export default {
  name: "OrdersCenterDetail",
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
    this.loadComment()
  },
  methods: {
    ordersOperate(){
      this.request.get("/orders/operate/"+this.id).then(res=>{
        if (res.code==='200'){
          this.$message.success("操作成功")
          this.load()
        }else {
          this.$message.error(res.msg)
        }
      })
    },
    load() {
      this.request.get("/orders/" + this.id).then(res => {
        this.orders = res.data
        console.info("this.orders:"+this.orders)
      })
    },
    loadComment() {
      this.request.get("/comment/tree/" + this.id).then(res => {
        this.comments = res.data
        console.log("this.comments:"+this.comments)
      })
    },
    save() {
      if (!this.user.id) {
        this.$message.warning("请登录后操作")
        return
      }
      // console.info("this.user:"+this.user.id)
      // console.info("this.user:"+this.user.username)
      // console.info("this.user:"+this.user.nickname)
      // this.commentForm.id = this.user.id
      this.commentForm.userId = this.user.id
      this.commentForm.userName = this.user.username
      this.commentForm.userNick = this.user.nickname
      this.commentForm.ordersId = this.id
      if (this.commentForm.contentReply) {
        this.commentForm.content = this.commentForm.contentReply
      }
      this.request.post("/comment", this.commentForm).then(res => {
        if (res.code === '200') {
          this.$message.success("评论成功")
          this.commentForm = {}  // 初始化评论对象内容
          this.loadComment()
          this.dialogFormVisible = false
        } else {
          this.$message.error(res.msg)
        }
      })
    },
    del(id) {
      this.request.delete("/comment/" + id).then(res => {
        if (res.code === '200') {
          this.$message.success("删除成功")
          this.loadComment()
        } else {
          this.$message.error("删除失败")
        }
      })
    },
    handleReply(pid) {
      this.commentForm = { pid: pid }
      this.dialogFormVisible = true
    },
    handleYeah(id,yeahUser) {
      // console.log("item.yeahUser:"+yeahUser);
      // console.log("item.id:"+id);
      
      if(yeahUser.includes(this.user.id)){
        this.$message.error("已点赞，无需多次点赞")
      }else{
        this.request.post("/comment/yeah", id).then(res => {
          if (res.code === '200') {
            this.$message.success("点赞成功")
            this.commentForm = {}  // 初始化评论对象内容
            this.loadComment()
          } else {
            this.$message.error(res.msg)
          }
        })
      }
    },
    handleCollect(id) {
      console.log("item.id:"+id);
        this.request.post("/orders/collect", id).then(res => {
          if (res.code === '200') {
            this.$message.success("收藏成功")
            this.commentForm = {}  // 初始化评论对象内容
            this.loadComment()
          } else {
            this.$message.error(res.msg)
          }
        })
      
    },

  }
}
</script>

<style scoped>

</style>
