package com.example.presensiapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/presensi")
@CrossOrigin(origins = "*")
public class PresensiController {

    @Autowired
    private PresensiRepository repository;

    @Autowired
    private GeoService geoService;



    @GetMapping("/history/{nim}")
    public Page<Presensi> getHistory(
            @PathVariable String nim,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return repository.findByNimMhs(nim, pageable);
    }

    @PostMapping
    public Presensi savePresensi(@RequestBody Presensi presensi) {
        return repository.save(presensi);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Presensi> updatePresensi(
            @PathVariable Long id,
            @RequestBody Presensi detail
    ) {
        return repository.findById(id)
                .map(presensi -> {
                    presensi.setStatus(detail.getStatus());
                    presensi.setJamPresensi(detail.getJamPresensi());
                    return ResponseEntity.ok(repository.save(presensi));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/locate")
    public String checkLocation(
            @RequestBody Map<String, Object> request
    ) {

        double lat =
                Double.parseDouble(
                        request.get("lat").toString()
                );

        double lng =
                Double.parseDouble(
                        request.get("lng").toString()
                );

        boolean inside =
                geoService.isInside(lat, lng);

        return inside
                ? "IN AREA"
                : "OUT AREA";
    }
}