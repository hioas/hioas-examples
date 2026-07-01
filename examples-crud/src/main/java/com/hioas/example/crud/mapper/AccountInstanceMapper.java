package com.hioas.example.crud.mapper;

import com.hioas.example.crud.entity.AccountInstanceEntity;
import com.hioas.framework.crud.CrudMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AccountInstanceMapper extends CrudMapper<AccountInstanceEntity> {
}