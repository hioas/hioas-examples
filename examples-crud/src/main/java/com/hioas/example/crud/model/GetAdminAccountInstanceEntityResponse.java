package com.hioas.example.crud.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(description = "账号响应")
public class GetAdminAccountInstanceEntityResponse {

    @Schema(description = "账号实例ID")
    private Long accountInstanceId;

    @Schema(description = "昵称")
    private String nickname;

    @Schema(description = "密码")
    private String password;

    @Schema(description = "手机号")
    private String phoneNum;

    @Schema(description = "头像")
    private String avatar;

    @Schema(description = "推荐码")
    private String referralsNo;

    @Schema(description = "来源(来源渠道推广时标记用)")
    private String source;

    @Schema(description = "区域编码(+86，+11...)")
    private String zoneNo;

    @Schema(description = "状态[0:正常,1:锁定,2:...]")
    private Integer state;

    @Schema(description = "账号类型[超管,子账号,主账号]")
    private Integer accountType;

    @Schema(description = "版本号")
    private Integer revision;

    @Schema(description = "应用id")
    private String appId;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;

    @Schema(description = "删除时间")
    private LocalDateTime deleteTime;

    @Schema(description = "创建者ID")
    private Long createId;

    @Schema(description = "更新者ID")
    private Long updateId;

}