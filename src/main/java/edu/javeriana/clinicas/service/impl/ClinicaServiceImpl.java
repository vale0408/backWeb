package edu.javeriana.clinicas.service.impl;

import edu.javeriana.clinicas.dto.ClinicaDTO;
import edu.javeriana.clinicas.model.Clinica;
import edu.javeriana.clinicas.repository.ClinicaRepository;
import edu.javeriana.clinicas.service.ClinicaService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClinicaServiceImpl implements ClinicaService {

    private final ClinicaRepository clinicaRepository;
    private final ModelMapper modelMapper;
    public ClinicaServiceImpl(ClinicaRepository clinicaRepository, ModelMapper modelMapper) {
        this.clinicaRepository = clinicaRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<ClinicaDTO> listarTodas() {
        return clinicaRepository.findAll()
                .stream()
                .map(c -> modelMapper.map(c, ClinicaDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public ClinicaDTO crearClinica(ClinicaDTO dto) {
        Clinica entidad = modelMapper.map(dto, Clinica.class);
        Clinica guardada = clinicaRepository.save(entidad);
        return modelMapper.map(guardada, ClinicaDTO.class);
    }

    @Override
    public ClinicaDTO obtenerPorId(Long id) {
        Clinica entidad = clinicaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Clínica no encontrada"));
        return modelMapper.map(entidad, ClinicaDTO.class);
    }

    @Override
    public ClinicaDTO actualizarClinica(Long id, ClinicaDTO dto) {
        Clinica entidad = clinicaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Clínica no encontrada"));

        entidad.setNombre(dto.getNombre());
        entidad.setDireccion(dto.getDireccion());
        entidad.setTelefono(dto.getTelefono());

        Clinica actualizada = clinicaRepository.save(entidad);
        return modelMapper.map(actualizada, ClinicaDTO.class);
    }

    @Override
    public void eliminarClinica(Long id) {
        clinicaRepository.deleteById(id);
    }
}
