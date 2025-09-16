package algovis.algovis.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import algovis.algovis.entities.Algorithm;
import algovis.algovis.repositories.AlgorithmRepository;


@RestController
@RequestMapping("/algorithms")
public class AlgorithmController {

    @Autowired
    private AlgorithmRepository algorithmRepository;

    @GetMapping
    public List<Algorithm> getAllAlgorithms() {
        return algorithmRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public Algorithm getAlgorithmById(@PathVariable Long id) {
        Optional<Algorithm> algorithm = algorithmRepository.findById(id);
        return algorithm.orElse(null);
    }

    @PostMapping
    public Algorithm createAlgorithm(@RequestBody Algorithm algorithm) {
        return algorithmRepository.save(algorithm);
    }

    @PutMapping("/{id}")
    public Algorithm updateAlgorithm(@PathVariable Long id, @RequestBody Algorithm updateAlgorithm) {
        Optional<Algorithm> algorithm = algorithmRepository.findById(id);
        if (algorithm.isPresent()) {
            Algorithm existingAlgorithm = algorithm.get();
            existingAlgorithm.setName(updateAlgorithm.getName());
            updateAlgorithm.setDescription(updateAlgorithm.getDescription());
            updateAlgorithm.setCode(updateAlgorithm.getCode());
            updateAlgorithm.setComplexity(updateAlgorithm.getComplexity());
            return algorithmRepository.save(existingAlgorithm);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteAlgorithm(@PathVariable Long id) {
        algorithmRepository.deleteById(id);
    }
    

}
