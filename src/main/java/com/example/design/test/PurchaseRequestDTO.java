package com.example.design.test;

import lombok.Data;
import java.util.List;

@Data
public class PurchaseRequestDTO {
    //编码，唯一
    private String code;
    //业务时间
    private Long bizDate;
    //申请人编码（以平台为准）
    private String principal;
    //申请人所属部门编码（以平台为准）
    private String department;
    //备注
    private String comment;
    //明细
    private List<DetailItem> details;

    @Data
    public static class DetailItem {
        //行键值（明细中唯一）
        private String lineKey;
        //物料（以平台为准）
        private String item;
        //主单位编码（以平台为准）
        private String tranUnit;
        //主单位数量
        private String tranQty;
        //辅助单位（以平台为准）
        private String suppleUnit;
        //辅助数量
        private String suppleQty;
        //使用部门编码（以平台为准）
        private String ext_Locat;
        //要求到货时间
        private String requiredDate;
        //备注
        private String remark;
    }
}
