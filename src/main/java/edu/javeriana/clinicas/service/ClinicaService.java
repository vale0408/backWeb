package edu.javeriana.clinicas.service;

import edu.javeriana.clinicas.dto.ClinicaDTO;
import java.util.List;

public interface ClinicaService {

    List<ClinicaDTO> listarTodas();

    ClinicaDTO crearClinica(ClinicaDTO dto);

    ClinicaDTO obtenerPorId(Long id);

    ClinicaDTO actualizarClinica(Long id, ClinicaDTO dto);

    void eliminarClinica(Long id);
}
