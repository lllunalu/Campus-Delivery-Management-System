<template>
<div>
  <div style="margin: 10px 0">
      <div style="padding: 10px 0; border-bottom: 1px dashed #ccc">
        <div class="pd-10" style="font-size: 20px; color: red; cursor: pointer">
        优秀发货人推荐，以点赞次数排名，用户可进行联系！
        </div>
      </div>
    </div>

  <div style="margin: 10px 0">
    <el-button class="ml-5" type="primary" @click="$router.push('/publish')">返回</el-button>
  </div>

  <!-- <div style="margin:10px 0">
    <el-button type="primary" @click="handleAdd">新增<i class="el-icon-circle-plus-outline"></i></el-button>
    <el-button type="danger" @click="delBatch()">批量删除<i class="el-icon-remove-outline"></i></el-button>
  </div> -->

  <el-table :data="tableData" border stripe @selection-change="handleSelectionChange">
    <el-table-column
        type="selection"
        width="55">
    </el-table-column>
    <el-table-column prop="id" label="ID" width="140">
    </el-table-column>
    <el-table-column prop="username" label="用户名" width="140">
    </el-table-column>
    <el-table-column prop="nickname" label="昵称" width="120">
    </el-table-column>
    <el-table-column prop="email" label="邮箱" width="120">
    </el-table-column>
    <el-table-column prop="phone" label="电话" width="120">
    </el-table-column>
    <el-table-column prop="publish" label="接单次数" width="120">
    </el-table-column>
    <el-table-column prop="complaint" label="被投诉次数">
    </el-table-column>
    <el-table-column prop="yeah" label="被点赞次数">
    </el-table-column>
    <el-table-column label="操作">
      <template slot-scope="scope">
        <el-button type="success" @click="$router.push('/publishOrders?id=' + scope.row.id)">所有订单<i class="el-icon-edit"></i></el-button>
      </template>
    </el-table-column>
  </el-table>
  <div style="padding: 10px 0">
    <el-pagination
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        :current-page="pageNum"
        :page-sizes="[5, 10, 15, 20]"
        :page-size="pageSize"
        layout="total, sizes, prev, pager, next, jumper"
        :total="this.total">
    </el-pagination>
  </div>

  <el-dialog title="用户信息" :visible.sync="dialogFormVisible" width="30%">
    <el-form label-width="100px">
      <el-form-item label="用户名">
        <el-input v-model="form.username" autocomplete="off"></el-input>
      </el-form-item>
      <!-- <el-form-item label="角色">
        <el-select clearable v-model="form.role" placeholder="请选择角色" style="width: 80%">
          <el-option v-for="item in roles" :key="item.name" :label="item.name" :value="item.sign"></el-option>
        </el-select>
      </el-form-item> -->
      <el-form-item label="昵称">
        <el-input v-model="form.nickname" autocomplete="off"></el-input>
      </el-form-item>
      <el-form-item label="邮箱">
        <el-input v-model="form.email" autocomplete="off"></el-input>
      </el-form-item>
      <el-form-item label="电话">
        <el-input v-model="form.phone" autocomplete="off"></el-input>
      </el-form-item>
      <el-form-item label="地址">
        <el-input v-model="form.address" autocomplete="off"></el-input>
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button @click="dialogFormVisible = false">取 消</el-button>
      <el-button type="primary" @click="save">确 定</el-button>
    </div>
  </el-dialog>

</div>
</template>

<script>
export default {
  name: "PublishExcellent",
  data(){
    return{
      pageSize: 5,
      pageNum: 1,
      total: 0,
      tableData: [],
      username: "",
      nickname: "",
      dialogFormVisible: false,
      form: {
        id:''
      },
      multipleSelection: [],
      roles:[],
      vis: false,
      stuVis: false,
      id: this.$route.query.id,
      type:'ROLE_RECEIVER'
    }
  },
  created() {
    //请求分页查询数据
    this.load()
  },
  methods:{
    handleSizeChange(pageSize){
      this.pageSize=pageSize
      this.load()
    },
    handleCurrentChange(pageNum){
      this.pageNum=pageNum
      this.load()
    },
    handleAdd(){
      this.dialogFormVisible=true
      this.form={}
    },
    handleEdit(row){
      this.form=row
      this.dialogFormVisible=true
    },
    // 搜索
    load(){
      this.request.get("/user/pageExcellent",{
        params:{
          pageNum:this.pageNum,
          pageSize:this.pageSize,
          type:this.type
        }
      }).then(res => {
        this.tableData = res.data.records
        this.total = res.data.total
        console.info("this.total:"+this.total)
      })
    },
    // 重置
    reset(){
      this.username=""
      this.load()
    },
    // 删除
    del(id){
      this.request.delete("/user/"+id).then(res=>{
        if (res.data){
          this.$message.success("删除成功")
          this.dialogFormVisible = false
          this.load()
        }else {
          this.$message.success("删除失败")
        }
      })
    },
    // 选择
    handleSelectionChange(val){
      this.multipleSelection = val
    },
    // 批量删除
    delBatch(){
      let ids = this.multipleSelection.map(v=>v.id)
      this.request.post("/user/del/batch",ids).then(res=>{
        if (res.data){
          this.$message.success("批量删除成功")
          this.dialogFormVisible = false
          this.load()
        }else {
          this.$message.success("批量删除失败")
        }
      })
    },
    // 保存
    save(){
      console.log("this.form.id:"+this.form.id)
      if (this.form.id){
        this.request.post("/user/updateReceive",this.form).then(res=>{
          console.log("save-post")
          if (res.data){
            this.$message.success("编辑成功")
            this.dialogFormVisible = false
            this.load()
          }else {
            this.$message.success("编辑失败")
          }
        })
      }else {
        this.request.post("/user/addReceive",this.form).then(res=>{
          console.log("save-put")
          if (res.data){
            this.$message.success("保存成功")
            this.dialogFormVisible = false
            this.load()
          }else {
            this.$message.success("保存失败")
          }
        })
      }
    },
  }
}
</script>

<style scoped>

</style>