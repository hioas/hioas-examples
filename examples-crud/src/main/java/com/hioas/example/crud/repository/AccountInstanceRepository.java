package com.hioas.example.crud.repository;

import com.hioas.example.crud.entity.AccountInstanceEntity;
import com.hioas.example.crud.mapper.AccountInstanceMapper;
import com.hioas.framework.crud.CrudDao;
import com.hioas.framework.crud.CrudDaoImpl;
import com.mybatisflex.core.service.IService;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class AccountInstanceRepository extends CrudDaoImpl<AccountInstanceMapper, AccountInstanceEntity> implements CrudDao<AccountInstanceEntity> {


}