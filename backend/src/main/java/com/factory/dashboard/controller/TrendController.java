package com.factory.dashboard.controller;

import com.factory.dashboard.entity.TrendRecord;
import com.factory.dashboard.repository.TrendRecordRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trend")
@CrossOrigin
public class TrendController {

    private final TrendRecordRepository trends;

    public TrendController(TrendRecordRepository trends) {
        this.trends = trends;
    }

    @GetMapping("/{lotId}")
    public List<TrendRecord> getTrendByLot(@PathVariable String lotId) {
        return trends.findByLotIdOrderByTimeAsc(lotId);
    }
}
