package com.ychs.web.purchase_apply.entity;

import lombok.Data;

@Data
public class ApplyParm {
    private Integer applyId;
    //区分同意还是拒绝：0 ：同意 1：拒绝
    private String type;
    //原因备注
    private String reason;
    private String approveUser;
}