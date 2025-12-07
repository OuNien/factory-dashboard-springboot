package com.factory.dashboard.repository;

import com.factory.dashboard.entity.DefectRecord;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface DefectRecordRepository extends MongoRepository<DefectRecord, String> {

    List<DefectRecord> findByLotId(String lotId);
}
