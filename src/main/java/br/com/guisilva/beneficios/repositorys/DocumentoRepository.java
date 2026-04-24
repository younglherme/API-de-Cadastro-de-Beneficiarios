package br.com.guisilva.beneficios.repositorys;

import br.com.guisilva.beneficios.entitys.Documento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentoRepository extends JpaRepository<Documento, Long> {


        List<Documento> findByBeneficiarioId(Long beneficiarioId);

        void deleteByBeneficiarioId(Long beneficiarioId);
}
