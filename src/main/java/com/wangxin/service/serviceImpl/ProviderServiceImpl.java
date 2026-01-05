package com.wangxin.service.serviceImpl;

import com.wangxin.dao.ProviderMapper;
import com.wangxin.domain.Provider;
import com.wangxin.service.ProviderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProviderServiceImpl implements ProviderService {
    @Autowired
    private ProviderMapper providerMapper;
    @Override
    public List<Provider> getProvidersByUserCode(String proContact) {
        return providerMapper.getProvidersByUserCode(proContact);
    }
    @Override
    public Provider getProviderId(Integer id) {
        return providerMapper.getProviderId(id);
    }
    @Override
    public int modify(Provider provider) {
        return providerMapper.modify(provider);
    }
    @Override
    public int delete(Integer id) {
        return providerMapper.delete(id);
    }
    @Override
    public int provideradd(Provider provider) {
        return  providerMapper.provideradd(provider);
    }
    @Transactional
    @Override
    public int batchDelete(List<Integer> ids) {
        return providerMapper.batchDelete(ids);
    }
}
