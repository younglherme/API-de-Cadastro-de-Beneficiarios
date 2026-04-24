package br.com.guisilva.beneficios.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.guisilva.beneficios.dtos.BeneficiarioRequestDTO;
import br.com.guisilva.beneficios.dtos.BeneficiarioResponseDTO;
import br.com.guisilva.beneficios.dtos.BeneficiarioUpdateDTO;
import br.com.guisilva.beneficios.dtos.DocumentoDTO;
import br.com.guisilva.beneficios.services.BeneficiarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/beneficiarios")
@RequiredArgsConstructor
public class BeneficiarioController {

	private final BeneficiarioService beneficiarioService;

	@PostMapping
    @Operation(summary = "Adicionar um beneficiário", description = "Adiciona um novo beneficiário ao sistema.")
    @ApiResponses(value = { @ApiResponse(responseCode = "201", description = "beneficiário criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos") })
	public ResponseEntity<BeneficiarioResponseDTO> cadastrar(@Valid @RequestBody BeneficiarioRequestDTO request) {
		BeneficiarioResponseDTO response = beneficiarioService.cadastrar(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping
    @Operation(summary = "Listar todos os beneficiário", description = "Retorna uma lista com todos os beneficiário cadastrados")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de beneficiário retornada com sucesso") })
	public ResponseEntity<List<BeneficiarioResponseDTO>> listarTodos() {
		return ResponseEntity.ok(beneficiarioService.listarTodos());
	}

	@GetMapping("/{id}/documentos")
    @Operation(summary = "Listar todos os Documentos", description = "Retorna uma lista com todos os Documentos cadastrados")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de Documentos retornada com sucesso") })
	public ResponseEntity<List<DocumentoDTO>> listarDocumentos(@PathVariable Long id) {
		return ResponseEntity.ok(beneficiarioService.listarDocumentos(id));
	}

	@PutMapping("/{id}")
    @Operation(summary = "Atualizar Beneficiario", description = "Atualiza os dados de um beneficiário existente no sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "beneficiário atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "404", description = "beneficiário não encontrado") })
	public ResponseEntity<BeneficiarioResponseDTO> atualizar(@PathVariable Long id,
															  @Valid @RequestBody BeneficiarioUpdateDTO request) {
		return ResponseEntity.ok(beneficiarioService.atualizar(id, request));
	}

	@DeleteMapping("/{id}")
    @Operation(summary = "Deletar um beneficiário", description = "deleta um beneficiário ao sistema.")
    @ApiResponses(value = { @ApiResponse(responseCode = "201", description = "beneficiário excluído com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos") })
	public ResponseEntity<Void> remover(@PathVariable Long id) {
		beneficiarioService.remover(id);
		return ResponseEntity.noContent().build();
	}
}