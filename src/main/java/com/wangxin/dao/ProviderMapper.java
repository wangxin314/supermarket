package com.wangxin.dao;

import com.wangxin.domain.Provider;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ProviderMapper {
    List<Provider> getProvidersByUserCode(String proContact);
    Provider getProviderId(Integer id);
    int modify(Provider provider);
    int delete(Integer id);
    int provideradd(Provider provider);

    int batchDelete(List<Integer> ids);
}
