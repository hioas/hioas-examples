package com.hioas.example.crud.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "获取账号实例列表")
@Data
public class GetAdminAccountInstanceListRequest {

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


}
