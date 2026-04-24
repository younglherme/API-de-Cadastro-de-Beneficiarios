package br.com.guisilva.beneficios.services;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.guisilva.beneficios.dtos.BeneficiarioRequestDTO;
import br.com.guisilva.beneficios.dtos.BeneficiarioResponseDTO;
import br.com.guisilva.beneficios.dtos.BeneficiarioUpdateDTO;
import br.com.guisilva.beneficios.dtos.DocumentoDTO;
import br.com.guisilva.beneficios.entitys.Beneficiario;
import br.com.guisilva.beneficios.entitys.Documento;
import br.com.guisilva.beneficios.exceptions.ResourceNotFoundException;
import br.com.guisilva.beneficios.repositorys.BeneficiarioRepository;
import br.com.guisilva.beneficios.repositorys.DocumentoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BeneficiarioService {

    private final BeneficiarioRepository beneficiarioRepository;
    private final DocumentoRepository documentoRepository;

    @Transactional
    public BeneficiarioResponseDTO cadastrar(BeneficiarioRequestDTO request) {

        Beneficiario beneficiario = new Beneficiario();
        beneficiario.setNome(request.getNome());
        beneficiario.setTelefone(request.getTelefone());

        if (request.getDataNascimento() != null) {
            beneficiario.setDataNascimento(request.getDataNascimento().toString());
        }


        Beneficiario salvo = beneficiarioRepository.save(beneficiario);

        if (request.getDocumentos() != null && !request.getDocumentos().isEmpty()) {
            List<Documento> documentos = request.getDocumentos().stream()
                    .map(docDTO -> {
                        Documento d = new Documento();
                        d.setCpf(docDTO.getCpf());
                        d.setBeneficiario(salvo);
                        return d;
                    })
                    .collect(Collectors.toList());

            documentoRepository.saveAll(documentos);
        }


        return toResponseDTO(salvo);
    }

    @Transactional(readOnly = true)
    public List<BeneficiarioResponseDTO> listarTodos() {
        return beneficiarioRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<DocumentoDTO> listarDocumentos(Long beneficiarioId) {
        buscarOuLancarExcecao(beneficiarioId);

        return documentoRepository.findByBeneficiarioId(beneficiarioId)
                .stream()
                .map(this::toDocumentoDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public BeneficiarioResponseDTO atualizar(Long id, BeneficiarioUpdateDTO update) {
        Beneficiario beneficiario = buscarOuLancarExcecao(id);

        beneficiario.setNome(update.getNome());
        beneficiario.setTelefone(update.getTelefone());
        if (update.getDataNascimento() != null) {
            beneficiario.setDataNascimento(update.getDataNascimento().toString());
        }

        Beneficiario atualizado = beneficiarioRepository.save(beneficiario);
        return toResponseDTO(atualizado);
    }

    @Transactional
    public void remover(Long id) {
        Beneficiario beneficiario = buscarOuLancarExcecao(id);
        beneficiarioRepository.delete(beneficiario);
    }

    private Beneficiario buscarOuLancarExcecao(Long id) {
        return beneficiarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Beneficiário não encontrado com ID: " + id));
    }

    private BeneficiarioResponseDTO toResponseDTO(Beneficiario beneficiario) {
        BeneficiarioResponseDTO response = new BeneficiarioResponseDTO();
        response.setId(beneficiario.getId());
        response.setNome(beneficiario.getNome());
        response.setTelefone(beneficiario.getTelefone());
        if (beneficiario.getDataNascimento() != null) {
            response.setDataNascimento(LocalDate.parse(beneficiario.getDataNascimento()));
        }


        List<Documento> documentos = documentoRepository.findByBeneficiarioId(beneficiario.getId());
        if (documentos != null && !documentos.isEmpty()) {
            response.setDocumentos(documentos.stream()
                    .map(this::toDocumentoDTO)
                    .collect(Collectors.toList()));
        }

        return response;
    }

    private DocumentoDTO toDocumentoDTO(Documento documento) {
        DocumentoDTO dto = new DocumentoDTO();
        dto.setId(documento.getId());
        dto.setCpf(documento.getCpf());
        return dto;
    }
}