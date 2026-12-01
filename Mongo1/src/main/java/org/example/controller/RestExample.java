package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.example.model.Adestrador;
import org.example.repository.AdestradorRepository;
import org.example.service.AdestradorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(RestExample.MAPPING)
public class RestExample {

    public static final String MAPPING = "/adestradors";

    @Autowired
    private AdestradorRepository adestradorRepository;

    @Autowired
    AdestradorService AdestradorService;

    @Operation(summary = "Método que saúda")
    @PostMapping("/saudo")
    public String saudo() {
        return "Boas! parece que isto, contra todo pronostico, funciona";
    }


    @Operation(summary = "Crear unha nova adestrador")
    @PostMapping("/adestrador")
    public Adestrador crearAdestrador(@RequestBody Adestrador adestrador) {
        return AdestradorService.upsert(adestrador);
    }


    @Operation(summary = "Obter todas as adestradors")
    @GetMapping("/adestradors")
    public List<Adestrador> obterAdestradors() {
        return AdestradorService.list();
    }

    @Operation(summary = "Obter adestrador por ID")
    @GetMapping("/adestrador/{id}")
    public ResponseEntity<Adestrador> obterAdestradorPorId(@PathVariable String id) {
        Optional<Adestrador> adestrador = AdestradorService.getById(id);
        return adestrador.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Actualizar unha Adestrador")
    @PutMapping("/adestrador/{id}")
    public ResponseEntity<Adestrador> actualizarAdestrador(@PathVariable String id, @RequestBody Adestrador adestradorDetails) {
        Optional<Adestrador> adestradorOptional = AdestradorService.getById(id);
        if (adestradorOptional.isPresent()) {
            Adestrador adestrador = adestradorOptional.get();
            Adestrador.setNome(adestradorDetails.getNome());
            Adestrador.setIdade(adestradorDetails.getIdade());
            Adestrador.setCidade(adestradorDetails.getCidade());
            Adestrador adestradorActualizada = AdestradorService.upsert(adestrador);
            return ResponseEntity.ok(adestradorActualizada);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Eliminar unha adestrador")
    @DeleteMapping("/adestrador/{id}")
    public ResponseEntity<Void> eliminarAdestrador(@PathVariable String id) {
        if (adestradorRepository.existsById(id)) {
            adestradorRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
