package services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import model.Analise;
import repository.AnaliseRepository;

@Service
public class AnaliseService {

    private final AnaliseRepository repository;

    public AnaliseService(AnaliseRepository repository) {
        this.repository = repository;
    }


    public Analise salvar(Analise analise) {
        return repository.save(analise);
    }


    public List<Analise> listarTodas() {
        return repository.findAll();
    }

   
    public Optional<Analise> buscarPorId(Long id) {
        return repository.findById(id);
    }

    
    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
