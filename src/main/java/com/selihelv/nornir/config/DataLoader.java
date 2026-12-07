package com.selihelv.nornir.config;

import com.selihelv.nornir.enums.PositionEnum;
import com.selihelv.nornir.model.Rune;
import com.selihelv.nornir.model.RunePositionMeaning;
import com.selihelv.nornir.repository.RunePositionMeaningRepository;
import com.selihelv.nornir.repository.RuneRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * Carga las runas y sus significados por posición al arrancar la app,
 * solo si las tablas están vacías.
 */
@Component
public class DataLoader implements CommandLineRunner {

    private static final String RUNES_FILE = "data/runes.json";
    private static final String POSITION_MEANINGS_FILE = "data/rune-position-meanings.json";

    private final RuneRepository runeRepository;
    private final RunePositionMeaningRepository positionMeaningRepository;
    private final ObjectMapper objectMapper;

    public DataLoader(RuneRepository runeRepository,
                      RunePositionMeaningRepository positionMeaningRepository,
                      ObjectMapper objectMapper) {
        this.runeRepository = runeRepository;
        this.positionMeaningRepository = positionMeaningRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) throws Exception {
        loadRunes();
        loadPositionMeanings();
    }

    private void loadRunes() throws IOException {
        if (runeRepository.count() > 0) {
            return;
        }
        List<Rune> runes = readJson(RUNES_FILE, new TypeReference<List<Rune>>() {});
        runeRepository.saveAll(runes);
    }

    private void loadPositionMeanings() throws IOException {
        if (positionMeaningRepository.count() > 0) {
            return;
        }
        List<PositionMeaningSeed> seeds =
                readJson(POSITION_MEANINGS_FILE, new TypeReference<List<PositionMeaningSeed>>() {});

        List<RunePositionMeaning> meanings = seeds.stream()
                .map(seed -> {
                    Rune rune = runeRepository.findByNameIgnoreCase(seed.rune())
                            .orElseThrow(() -> new IllegalStateException(
                                    "Rune not found in database: " + seed.rune()));
                    return new RunePositionMeaning(null, rune, seed.position(), seed.upright(), seed.reversed());
                })
                .toList();

        positionMeaningRepository.saveAll(meanings);
    }

    private <T> T readJson(String path, TypeReference<T> type) throws IOException {
        try (InputStream is = new ClassPathResource(path).getInputStream()) {
            return objectMapper.readValue(is, type);
        }
    }

    /** Una fila de rune-position-meanings.json; "rune" es el nombre de la runa. */
    public record PositionMeaningSeed(String rune, PositionEnum position, String upright, String reversed) {
    }
}
