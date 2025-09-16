package algovis.algovis.repositories;
import org.springframework.data.jpa.repository.JpaRepository;

import algovis.algovis.entities.Algorithm;


public interface AlgorithmRepository extends JpaRepository<Algorithm, Long> {
}