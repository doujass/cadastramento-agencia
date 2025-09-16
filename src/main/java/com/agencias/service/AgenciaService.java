package com.agencias.service;

import com.agencias.model.Agencia;
import com.agencias.repository.AgenciaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.text.DecimalFormat;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class AgenciaService {

    private static final Logger log = LoggerFactory.getLogger(AgenciaService.class);
    private final AgenciaRepository repo;
    private final DecimalFormat df = new DecimalFormat("#.##");

    public AgenciaService(AgenciaRepository repo) {
        this.repo = repo;
    }

    public Agencia save(double posX, double posY) {
        log.info("Salvando agência com coordenadas posX={}, posY={}", posX, posY);
        Agencia a = new Agencia(posX, posY);
        Agencia saved = repo.save(a);
        log.debug("Agência salva com ID={} | Dados: {}", saved.getId(), saved);
        return saved;
    }

    public Map<String, String> calcularDistanciasOrdenadas(double userX, double userY) {
        log.info("Calculando distâncias do usuário nas coordenadas (X={}, Y={})", userX, userY);

        List<Agencia> todas = repo.findAll();
        if (todas.isEmpty()) {
            log.warn("Nenhuma agência cadastrada encontrada.");
        } else {
            log.debug("Foram encontradas {} agências para cálculo de distância", todas.size());
        }

        List<Map.Entry<Agencia, Double>> lista = todas.stream()
                .map(a -> {
                    double d = distancia(userX, userY, a.getPosX(), a.getPosY());
                    log.trace("Distância calculada entre usuário (X={}, Y={}) e AGENCIA_{} (X={}, Y={}) = {}",
                            userX, userY, a.getId(), a.getPosX(), a.getPosY(), d);
                    return Map.entry(a, d);
                })
                .sorted(Comparator.comparingDouble(Map.Entry::getValue))
                .toList();

        LinkedHashMap<String, String> resp = new LinkedHashMap<>();
        for (Map.Entry<Agencia, Double> e : lista) {
            String chave = "AGENCIA_" + e.getKey().getId();
            String valor = "distancia = " + df.format(e.getValue());
            resp.put(chave, valor);
        }

        log.info("Cálculo de distâncias finalizado. Resultado ordenado: {}", resp);
        return resp;
    }

    private double distancia(double x1, double y1, double x2, double y2) {
        double dx = x1 - x2;
        double dy = y1 - y2;
        double dist = Math.sqrt(dx * dx + dy * dy);
        log.trace("Fórmula aplicada: sqrt(({}-{})² + ({}-{})²) = {}", x1, x2, y1, y2, dist);
        return dist;
    }
}
