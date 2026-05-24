package com.tecsup.evaluacion02.repository;

import com.tecsup.evaluacion02.model.AuditoriaLog;
import lombok.extern.java.Log;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AuditoriaRepository extends JpaRepository<AuditoriaLog, Log> {
}
