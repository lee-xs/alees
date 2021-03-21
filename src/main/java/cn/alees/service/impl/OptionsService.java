package cn.alees.service.impl;

import cn.alees.entity.Options;
import cn.alees.mapper.OptionsMapper;
import cn.alees.service.IOptionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OptionsService implements IOptionsService {

    @Autowired
    private OptionsMapper optionsMapper;

    @Override
    public Options info() {
        return optionsMapper.selectById(new Options().getId());
    }
}
