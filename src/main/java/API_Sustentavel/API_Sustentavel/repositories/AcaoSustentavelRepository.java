package API_Sustentavel.API_Sustentavel.repositories;


import API_Sustentavel.API_Sustentavel.entities.AcaoSustentavel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AcaoSustentavelRepository extends JpaRepository<AcaoSustentavel, Long> {
}
