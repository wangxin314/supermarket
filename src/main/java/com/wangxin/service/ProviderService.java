package com.wangxin.service;

import com.wangxin.domain.Provider;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface ProviderService {
    List<Provider> getProvidersByUserCode(String proContact);

    Provider getProviderId(Integer id);

    int modify(Provider provider);

    int delete(Integer id);

    int provideradd(Provider provider);

    @Transactional
    int batchDelete(List<Integer> ids);
}
