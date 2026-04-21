package br.com.guisilva.beneficios.repositorys;

import br.com.guisilva.beneficios.entitys.Beneficiario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiarioRepository extends JpaRepository<Beneficiario, Long> {
}
