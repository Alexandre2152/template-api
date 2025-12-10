package br.com.techlead.tl_contrato.repository;

import br.com.techlead.tl_contrato.entity.Role;
import br.com.techlead.tl_contrato.entity.enums.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleName name);
}
