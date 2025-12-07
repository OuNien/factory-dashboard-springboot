package com.factory.dashboard.controller;

import com.factory.dashboard.entity.Lot;
import com.factory.dashboard.repository.LotRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lots")
@CrossOrigin
public class LotController {

    private final LotRepository lots;

    public LotController(LotRepository lots) {
        this.lots = lots;
    }

    @GetMapping
    public List<Lot> listLots() {
        return lots.findAll();
    }

    @PostMapping
    public Lot createLot(@RequestBody Lot lot) {
        return lots.save(lot);
    }
}
