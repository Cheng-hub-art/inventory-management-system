package com.ychs.web.supplier.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ychs.utils.ResultUtils;
import com.ychs.utils.ResultVo;
import com.ychs.web.supplier.entity.SelectVo;
import com.ychs.web.supplier.entity.Supplier;
import com.ychs.web.supplier.entity.SupplierParm;
import com.ychs.web.supplier.service.SupplierService;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@RequestMapping("api/supplier")
@RestController
public class SupplierController {
    @Autowired
    private SupplierService supplierService;

    /**
     * 新增供应商
     * @param supplier
     * @return
     */
    @PreAuthorize("hasAuthority('sys:supplier:add')")
    @PostMapping
    public ResultVo add(@RequestBody Supplier supplier){
        supplier.setCreateTime(new Date());
        if (supplierService.save(supplier)) {
            return ResultUtils.success("新增成功！");
        }else {
            return ResultUtils.error("新增失败！");
        }
    }

    /**
     * 修改供应商
     * @param supplier
     * @return
     */
    @PreAuthorize("hasAuthority('sys:supplier:edit')")
    @PutMapping
    public ResultVo edit(@RequestBody Supplier supplier){
        if (supplierService.updateById(supplier)) {
            return ResultUtils.success("修改成功！");
        }else {
            return ResultUtils.error("修改失败！");
        }
    }

    /**
     * 删除供应商
     * @param supplierId
     * @return
     */
    @PreAuthorize("hasAuthority('sys:supplier:delete')")
    @DeleteMapping("/{supplierId}")
    public ResultVo remove(@PathVariable("supplierId") Long supplierId){
        boolean flag = supplierService.removeById(supplierId);
        if (flag) {
            return ResultUtils.success("删除成功");
        }else {
            return ResultUtils.error("删除失败");
        }
    }

    @GetMapping("/getList")
    public ResultVo getList(SupplierParm parm){
        //构造分页对象
        IPage<Supplier> page = new Page<>(parm.getCurrentPage(), parm.getPageSize());
        //构造查询条件
        QueryWrapper<Supplier> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().like(StringUtils.isNotEmpty(parm.getSupplierName()), Supplier::getSupplierName, parm.getSupplierName())
                .like(StringUtils.isNotEmpty(parm.getLinkUser()), Supplier::getLinkUser, parm.getLinkUser())
                        .like(StringUtils.isNotEmpty(parm.getLinkPhone()), Supplier::getLinkPhone, parm.getLinkPhone());
        queryWrapper.lambda().orderByDesc(Supplier::getCreateTime);
        //list分页查询，调用的是page；不分页，调用的是list
        IPage<Supplier> list = supplierService.page(page, queryWrapper);
        return ResultUtils.success("查询成功", list);


    }
    //供应商下拉数据
    @GetMapping("/selectList")
    public ResultVo selectList(){
        List<Supplier> list = supplierService.list();
        //返回的值
        List<SelectVo> selectItems = new ArrayList<>();
        Optional.ofNullable(list).orElse(new ArrayList<>())
                .forEach(item ->{
                    SelectVo vo = new SelectVo();
                    vo.setLabel(item.getSupplierName());
                    vo.setValue(item.getSupplierId());
                    selectItems.add(vo);
                });
        return  ResultUtils.success("查询成功",selectItems);
    }
}
