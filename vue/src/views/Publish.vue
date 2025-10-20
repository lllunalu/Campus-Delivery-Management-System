<template>
<div>

  <div style="margin: 10px 0">
    <el-input style="width: 500px" placeholder="请输入昵称进行搜索" suffix-icon="el-icon-search" v-model="nickname" ></el-input>
    <el-button class="ml-5" type="primary" @click="load">搜索</el-button>
    <el-button class="ml-5" type="warning" @click="reset">重置</el-button>
  </div>

  <div style="margin:10px 0">
    <el-button type="primary" @click="handleAdd">新增<i class="el-icon-circle-plus-outline"></i></el-button>
    <el-button type="danger" @click="delBatch()">批量删除<i class="el-icon-remove-outline"></i></el-button>
    <el-button type="danger" @click="$router.push('/publishExcellent')">发货人推荐<i class="el-icon-remove-outline"></i></el-button>
  </div>

  <el-table :data="tableData" border stripe @selection-change="handleSelectionChange">
    <el-table-column
        type="selection"
        width="55">
    </el-table-column>
    <el-table-column prop="id" label="ID" width="140">
    </el-table-column>
    <el-table-column prop="username" label="用户名" width="140">
    </el-table-column>
    <!-- <el-table-column prop="role" label="角色">
      <template slot-scope="scope">
        <el-tag type="danger" v-if="scope.row.role === 'ROLE_ADMIN'">管理员</el-tag>
        <el-tag type="" v-if="scope.row.role === 'ROLE_DELIVERER'">送货人</el-tag>
        <el-tag type="success" v-if="scope.row.role === 'ROLE_RECEIVER'">收货人</el-tag>
      </template>
    </el-table-column> -->
    <el-table-column prop="nickname" label="昵称" width="120">
    </el-table-column>
    <el-table-column prop="email" label="邮箱" width="120">
    </el-table-column>
    <el-table-column prop="phone" label="电话" width="120">
    </el-table-column>
    <el-table-column prop="address" label="地址">
    </el-table-column>
    <el-table-column label="操作">
      <template slot-scope="scope">
        <el-button type="success" @click="$router.push('/publishDetail?id=' + scope.row.id)">数据详情<i class="el-icon-edit"></i></el-button>
        <el-button type="success" @click="handleEdit(scope.row)">编辑<i class="el-icon-edit"></i></el-button>
        <el-button type="success" @click="handleMemb(scope.row)">升级会员<i class="el-icon-edit"></i></el-button>
        <el-popconfirm
            confirm-button-text='确定'
            cancel-button-text='我再想想'
            icon="el-icon-info"
            icon-color="red"
            title="你确定要删除吗？"
            @confirm="del(scope.row.id)"
        >
          <el-button slot="reference" type="danger" style="margin-left: 10px">删除<i class="el-icon-remove-outline"></i></el-button>
        </el-popconfirm>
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
      <div v-if="memb='true'">
        <el-form-item label="是否会员">
          <el-input v-model="form.memb" autocomplete="off"></el-input>
        </el-form-item>
        <el-form-item label="会员优惠">
          <el-input v-model="form.discount" autocomplete="off"></el-input>
        </el-form-item>
        <el-form-item label="会员红包">
          <el-input v-model="form.red" autocomplete="off"></el-input>
        </el-form-item>
      </div>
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
  name: "Receive",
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
      type:'ROLE_RECEIVER',
      memb: false,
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

    handleMemb(row){
      this.form=row
      this.dialogFormVisible=true
      this.memb=true
    },
    // 搜索
    load(){
      this.request.get("/user/pageType",{
        params:{
          pageNum:this.pageNum,
          pageSize:this.pageSize,
          nickname:this.nickname,
          type:this.type
        }
      }).then(res=>{
        this.tableData=res.data.records
        this.total=res.data.total
      })
      this.request.get("/role").then(res=>{
        this.roles=res.data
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
        this.request.post("/user/updateDeliverer",this.form).then(res=>{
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
        this.request.post("/user/addDeliverer",this.form).then(res=>{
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