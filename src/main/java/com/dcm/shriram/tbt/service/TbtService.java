package com.dcm.shriram.tbt.service;

import com.dcm.shriram.tbt.entity.TbtHeader;
import com.dcm.shriram.tbt.repository.TbtRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TbtService {
    @Autowired
    private TbtRepository tbtRepository;

    public TbtHeader saveTbtForm(TbtHeader tbtHeader) {
        return tbtRepository.save(tbtHeader);
    }
}