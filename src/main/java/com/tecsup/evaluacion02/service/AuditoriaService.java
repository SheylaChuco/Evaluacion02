package com.tecsup.evaluacion02.service;
import com.tecsup.evaluacion02.model.AuditoriaLog;
import com.tecsup.evaluacion02.repository.AuditoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuditoriaService {
    @Autowired
    private AuditoriaRepository repo;

    public void registrar(String accion, String metodo, String usuario) {
        AuditoriaLog log = new AuditoriaLog(accion, metodo, usuario);
        repo.save(log);
    }
}
