package com.hioas.example.crud.entity;

import com.hioas.framework.crud.CrudEntity;
import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import com.mybatisflex.core.keygen.KeyGenerators;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@Table(value = "account_instance", comment = "用户账号")
public class AccountInstanceEntity extends CrudEntity<AccountInstanceEntity> {

    @Id(keyType = KeyType.Generator, value = KeyGenerators.snowFlakeId)
    @Column(value = "account_instance_id", comment = "账号实例ID")
    private Long accountInstanceId;

    @Column(value = "nickname", comment = "昵称")
    private String nickname;

    @Column(value = "password", comment = "密码")
    private String password;

    @Column(value = "phone_num", comment = "手机号")
    private String phoneNum;

    @Column(value = "avatar", comment = "头像")
    private String avatar;

    @Column(value = "referrals_no", comment = "推荐码")
    private String referralsNo;

    @Column(value = "source", comment = "来源(来源渠道推广时标记用)")
    private String source;

    @Column(value = "zone_no", comment = "区域编码(+86，+11...)")
    private String zoneNo;

    @Column(value = "state", comment = "状态[0:正常,1:锁定,2:...]")
    private Integer state;

    @Column(value = "account_type", comment = "账号类型[超管,子账号,主账号]")
    private Integer accountType;

    @Column(value = "revision", comment = "版本号")
    private Integer revision;

    @Column(value = "app_id", comment = "应用id")
    private String appId;

    @Column(value = "create_time", comment = "时间戳", onInsertValue = "now()")
    private LocalDateTime createTime;

    @Column(value = "update_time", comment = "更新时间", onUpdateValue = "now()")
    private LocalDateTime updateTime;

    @Column(value = "delete_time", comment = "删除时间", onUpdateValue = "now()")
    private LocalDateTime deleteTime;

    @Column(value = "create_id", comment = "创建者ID")
    private Long createId;

    @Column(value = "update_id", comment = "更新者ID")
    private Long updateId;

}