package com.zodiac.zodiac.repository;

import com.zodiac.zodiac.entity.Zodiac;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ZodiacRepository extends JpaRepository<Zodiac, Long> {
}