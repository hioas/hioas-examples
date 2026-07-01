package com.hioas.example.crud.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(description = "账号用户响应")
public class GetAdminAccountUserEntityResponse {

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