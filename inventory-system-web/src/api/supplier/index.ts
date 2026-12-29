import http from "@/http/index.ts";
//供应商数据类型
export type Supplier = {
  supplierId: string,
  supplierName: string,
  address: string,
  linkUser: string,
  linkPhone: string,
  email: string,
  postalCode: string,
  status: string,
}
//列表查询参数
export type ListParm = {
  currentPage:number,
  pageSize:number,
  supplierName:string,
  linkUser:string,
  linkPhone:string,
  total:number
}
//新增
export const addApi = (parm:Supplier) => {
  return http.post("/api/supplier",parm)
}
//编辑
export const editApi = (parm:Supplier) => {
  return http.put("/api/supplier",parm)
}
//删除
export const deleteApi = (supplierId: string) => {
  return http.delete(`/api/supplier/${supplierId}`)
}
//列表查询
export const getListApi = (parm:ListParm)=>{
  return http.get("/api/supplier/getList",parm)
}
