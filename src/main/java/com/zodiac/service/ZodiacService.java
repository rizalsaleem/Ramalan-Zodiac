package com.zodiac.zodiac.service;

import com.zodiac.zodiac.entity.Zodiac;
import com.zodiac.zodiac.repository.ZodiacRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ZodiacService {
    private final ZodiacRepository zodiacRepository;

    public ZodiacService(ZodiacRepository zodiacRepository) {
        this.zodiacRepository = zodiacRepository;
    }

    public List<Zodiac> getAllZodiacs() {
        return zodiacRepository.findAll();
    }

    public Optional<Zodiac> getZodiacById(Long id) {
        return zodiacRepository.findById(id);
    }

    public Zodiac createZodiac(Zodiac zodiac) {
        return zodiacRepository.save(zodiac);
    }

    public Zodiac updateZodiac(Long id, Zodiac zodiac) {
        return zodiacRepository.findById(id)
                .map(z -> {
                    z.setName(zodiac.getName());
                    z.setBeritaBaik(zodiac.getBeritaBaik());
                    z.setBeritaBuruk(zodiac.getBeritaBuruk());
                    return zodiacRepository.save(z);
                }).orElseThrow(() -> new RuntimeException("Zodiac not found with id " + id));
    }

    public void deleteZodiac(Long id) {
        zodiacRepository.deleteById(id);
    }
}