package com.dcm.shriram.tbt.repository;

import com.dcm.shriram.tbt.entity.TbtHeader;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TbtRepository extends JpaRepository<TbtHeader, Long> {
}