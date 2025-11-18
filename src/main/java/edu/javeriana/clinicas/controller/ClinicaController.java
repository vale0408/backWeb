package edu.javeriana.clinicas.controller;

import edu.javeriana.clinicas.dto.ClinicaDTO;
import edu.javeriana.clinicas.service.ClinicaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clinicas")
@CrossOrigin(origins = "*")
public class ClinicaController {

    private final ClinicaService clinicaService;

    public ClinicaController(ClinicaService clinicaService) {
        this.clinicaService = clinicaService;
    }

    @GetMapping
    public ResponseEntity<List<ClinicaDTO>> listarTodas() {
        return ResponseEntity.ok(clinicaService.listarTodas());
    }

    @PostMapping
    public ResponseEntity<ClinicaDTO> crear(@RequestBody ClinicaDTO dto) {
        ClinicaDTO nueva = clinicaService.crearClinica(dto);
        return ResponseEntity.ok(nueva);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClinicaDTO> obtener(@PathVariable Long id) {
        ClinicaDTO clinica = clinicaService.obtenerPorId(id);
        return ResponseEntity.ok(clinica);
    }
}
