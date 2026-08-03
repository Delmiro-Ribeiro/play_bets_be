package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import model.Analise;

@Repository
public interface AnaliseRepository extends JpaRepository<Analise, Long> {
   
}