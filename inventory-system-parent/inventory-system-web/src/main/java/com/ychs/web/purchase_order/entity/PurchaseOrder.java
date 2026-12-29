package com.ychs.web.purchase_order.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 
 * </p>
 *
 * @author zhangyucheng
 * @since 2026-08-10
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("purchase_order")
@Schema(name = "PurchaseOrder", description = "$!{table.comment}")
public class PurchaseOrder extends Model<PurchaseOrder> {

    @Schema(description = "主键")
    @TableId(value = "order_id", type = IdType.AUTO)
    private Integer orderId;

    @Schema(description = "采购申请id")
    @TableField("apply_id")
    private Integer applyId;

    @Schema(description = "供应商id")
    @TableField("supplier_id")
    private Integer supplierId;

    @Schema(description = "商品id")
    @TableField("goods_id")
    private Integer goodsId;

    @Schema(description = "采购价格")
    @TableField("purchase_price")
    private BigDecimal purchasePrice;

    @Schema(description = "采购数量")
    @TableField("purchase_count")
    private Integer purchaseCount;

    @Schema(description = "生成时间")
    @TableField("create_time")
    private Date createTime;

    @Schema(description = "状态 0：未入库 1：已入库")
    @TableField("status")
    private String status;

    @Schema(description = "批号")
    @TableField("batch_num")
    private String batchNum;

    @Schema(description = "入库验货人")
    @TableField("purchase_user")
    private String purchaseUser;
    //供应商名称
    @TableField(exist = false)
    private String supplierName;
    //商品名称
    @TableField(exist = false)
    private String goodsName;

    @Override
    public Serializable pkVal() {
        return this.orderId;
    }
}
