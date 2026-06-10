package com.lm2a.entornos.data;

import com.lm2a.entornos.entities.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TareaRepository extends JpaRepository<Tarea, Long> { }