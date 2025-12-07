package com.factory.dashboard.controller;

import com.factory.dashboard.entity.DefectRecord;
import com.factory.dashboard.repository.DefectRecordRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/defects")
@CrossOrigin
public class DefectController {

    private final DefectRecordRepository defects;

    public DefectController(DefectRecordRepository defects) {
        this.defects = defects;
    }

    @GetMapping("/{lotId}")
    public List<DefectRecord> getByLot(@PathVariable String lotId) {
        return defects.findByLotId(lotId);
    }

    @PostMapping
    public DefectRecord create(@RequestBody DefectRecord d) {
        return defects.save(d);
    }
}
