package cn.aleestar.service.impl;

import cn.aleestar.entity.Options;
import cn.aleestar.mapper.OptionsMapper;
import cn.aleestar.service.IOptionsService;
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
