<template>
  <el-main>
    <!-- 搜索栏 -->
    <el-form :model="searchParm" :inline="true" size="default">
      <el-form-item>
        <el-input
            placeholder="请输入供应商名称"
            v-model="searchParm.supplierName"
        ></el-input>
      </el-form-item>
      <el-form-item>
        <el-input
            placeholder="请输入商品名称"
            v-model="searchParm.goodsName"
        ></el-input>
      </el-form-item>
      <el-form-item>
        <el-input
            placeholder="请输入商品编号"
            v-model="searchParm.goodsCode"
        ></el-input>
      </el-form-item>
      <el-form-item>
        <el-button icon="Search" @click="searchBtn">搜索</el-button>
        <el-button icon="Close" type="danger" plain @click="resetBtn"
        >重置</el-button
        >
        <el-button icon="Plus" type="primary" @click="addBtn">新增</el-button>
      </el-form-item>
    </el-form>
    <!-- 新增、编辑弹框 -->
    <SysDialog
        :title="dialog.title"
        :width="dialog.width"
        :height="dialog.height"
        :visible="dialog.visible"
        @on-close="onClose"
        @on-confirm="commit"
    >
      <template v-slot:content>
        <el-form
            :model="addModel"
            ref="addRef"
            :rules="rules"
            label-width="80px"
            :inline="false"
            size="normal"
        >
          <el-row>
            <el-col :span="12" :offset="0">
              <el-form-item label="商品名称:">
                <el-input v-model="addModel.goodsName"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="12" :offset="0">
              <el-form-item label="商品编号:">
                <el-input v-model="addModel.goodsCode"></el-input>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="12" :offset="0">
              <el-form-item label="供应商:">
                <el-input v-model="addModel.supplierId"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="12" :offset="0">
              <el-form-item label="产地:">
                <el-input v-model="addModel.place"></el-input>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="12" :offset="0">
              <el-form-item label="销售价格:">
                <el-input v-model="addModel.salePrice"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="12" :offset="0">
              <el-form-item label="库存数量:">
                <el-input v-model="addModel.stock"></el-input>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="12" :offset="0">
              <el-form-item label="库存预警:">
                <el-input v-model="addModel.stockWarn"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="12" :offset="0">
              <el-form-item label="规格:">
                <el-input v-model="addModel.speci"></el-input>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="12" :offset="0">
              <el-form-item prop="orderNum" label="序号:">
                <el-input v-model="addModel.orderNum"></el-input>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="12" :offset="0">
              <el-form-item prop="status" label="状态:">
                <el-radio-group v-model="addModel.status">
                  <el-radio :value="'0'">在售</el-radio>
                  <el-radio :value="'1'">停售</el-radio>
                </el-radio-group>
              </el-form-item>
            </el-col>
          </el-row>
          <el-form-item prop="image" label="商品图片:">
            <UploadImage
                @getImg="getImg"
                ref="uploadRef"
                :fileList="fileList"
                :oldUrl="oldUrl"
            ></UploadImage>
          </el-form-item>
        </el-form>
      </template>
    </SysDialog>
  </el-main>
</template>

<script setup lang="ts">
import { reactive,ref } from "vue";
import SysDialog from "@/components/SysDialog.vue";
import useDialog from "@/hooks/useDialog";
import UploadImage from "@/components/UploadImage.vue";
import { type FormInstance,type UploadUserFile } from "element-plus";
import { type NewType } from "@/type/BaseType.ts";
//图片上传ref属性
const uploadRef = ref();
//图片回显的数据
const fileList = ref<Array<UploadUserFile>>([]);
//图片默认的url
const oldUrl = ref<Array<{ url: string }>>([]);
const imgUrl = ref<Array<{ url: string }>>([]);
const addRef = ref<FormInstance>();


//弹框属性
const { dialog, onClose, onShow } = useDialog();
//搜索绑定对象
const searchParm = reactive({
  currentPage: 1,
  pageSize: 10,
  goodsName: "",
  supplierName: "",
  goodsCode: "",
  total: "",
});
//表单绑定对象
const addModel = reactive({
  goodsId: "",
  goodsName: "",
  supplierId: "",
  place: "",
  goodsDesc: "",
  salePrice: "",
  stock: "",
  stockWarn: "",
  image: "",
  speci: "",
  status: "",
  orderNum: "",
  goodsCode: "",
});
//表单验证规则
const rules = reactive({});
//搜索按钮
const searchBtn = () => {};
//重置按钮
const resetBtn = () => {};
//新增按钮
const addBtn = () => {
  dialog.title = "新增商品";
  dialog.height = 400;
  dialog.width = 800;
  onShow();
};
//图片上传返回
const getImg = (img: NewType) => {
  console.log(img);
  imgUrl.value = oldUrl.value.concat(img.newImgUrl);
  if (img.deleteUrl.length > 0) {
    //删除数据
    let newArr = imgUrl.value.filter(
        (x) => !img.deleteUrl.some((item) => x.url == item.url)
    );
    imgUrl.value = newArr;
  }
  let url = "";
  //图片地址转为逗号分隔的字符串  aa.png,bb.png,
  for (let k = 0; k < imgUrl.value.length; k++) {
    url = url + imgUrl.value[k].url + ",";
  }
  //去掉字符串最后一个逗号
  addModel.image = url.substring(0, url.lastIndexOf(","));
};
//新增提交
const commit = ()=>{

}
</script>

<style scoped></style>
