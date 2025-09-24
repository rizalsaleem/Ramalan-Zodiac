package com.zodiac.zodiac.controller;

import com.zodiac.zodiac.entity.Zodiac;
import com.zodiac.zodiac.repository.ZodiacRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/zodiacs")
public class ZodiacController {

    private final ZodiacRepository zodiacRepository;

    public ZodiacController(ZodiacRepository zodiacRepository) {
        this.zodiacRepository = zodiacRepository;
    }

    // GET all
    @GetMapping
    public List<Zodiac> getAll() {
        return zodiacRepository.findAll();
    }

    // GET by ID
    @GetMapping("/{id}")
    public Zodiac getById(@PathVariable Long id) {
        return zodiacRepository.findById(id).orElse(null);
    }

    // POST create
    @PostMapping
    public Zodiac create(@RequestBody Zodiac zodiac) {
        return zodiacRepository.save(zodiac);
    }

    // PUT update
    @PutMapping("/{id}")
    public Zodiac update(@PathVariable Long id, @RequestBody Zodiac zodiac) {
        zodiac.setId(id);
        return zodiacRepository.save(zodiac);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        zodiacRepository.deleteById(id);
    }
}