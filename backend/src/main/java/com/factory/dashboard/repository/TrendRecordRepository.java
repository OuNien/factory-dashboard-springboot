package com.factory.dashboard.repository;

import com.factory.dashboard.entity.TrendRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrendRecordRepository extends JpaRepository<TrendRecord, Long> {

    List<TrendRecord> findByLotIdOrderByTimeAsc(String lotId);
}
