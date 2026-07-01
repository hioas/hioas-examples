package com.hioas.example.crud.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "更新账号用户请求")
public class PutAdminAccountUserEntityRequest {

    @Schema(description = "账号用户ID")
    private Long accountUserId;

    @Schema(description = "账号实例ID")
    private Long accountInstanceId;

    @Schema(description = "用户ID")
    private Long userInstanceId;

    @Schema(description = "版本号")
    private Integer revision;

    @Schema(description = "应用id")
    private String appId;

}