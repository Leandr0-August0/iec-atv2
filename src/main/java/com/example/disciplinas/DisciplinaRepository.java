package com.example.disciplinas;

import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class DisciplinaRepository {
    private final ConcurrentHashMap<Long, Disciplina> map = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong(0);

    public DisciplinaRepository() {
        // Inicializa com duas disciplinas do curso DSM
        save(new Disciplina(null, "Programação Orientada a Objetos", "DSM"));
        save(new Disciplina(null, "Engenharia de Software", "DSM"));
    }

    public List<Disciplina> findAll() {
        return new ArrayList<>(map.values());
    }

    public Optional<Disciplina> findById(Long id) {
        return Optional.ofNullable(map.get(id));
    }

    public Disciplina save(Disciplina d) {
        if (d.getId() == null) {
            d.setId(counter.incrementAndGet());
        }
        map.put(d.getId(), d);
        return d;
    }
}
