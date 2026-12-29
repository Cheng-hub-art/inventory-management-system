package com.ychs.web.sale_return.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ychs.web.sale_return.entity.SaleReturn;
import com.ychs.web.sale_return.entity.SaleReturnParm;
import org.apache.ibatis.annotations.Param;

public interface SaleReturnMapper extends BaseMapper<SaleReturn> {
IPage<SaleReturn> getList(IPage<SaleReturn> page, @Param("parm") SaleReturnParm parm);
}