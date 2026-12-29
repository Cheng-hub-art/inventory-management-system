package com.ychs.web.sale_return.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ychs.web.sale_return.entity.ReturnApplyParm;
import com.ychs.web.sale_return.entity.SaleReturn;
import com.ychs.web.sale_return.entity.SaleReturnParm;

/**
 * <p>
 * 服务类
 * </p>
 *
 */
public interface SaleReturnService extends IService<SaleReturn> {
    IPage<SaleReturn> getList(SaleReturnParm parm);
    //退货审批
    void applyOrder(ReturnApplyParm parm);
}