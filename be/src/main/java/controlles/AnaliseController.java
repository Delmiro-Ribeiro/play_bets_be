package controlles;

import org.springframework.web.bind.annotation.*;

import model.Analise;
import services.AnaliseService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/analises")
public class AnaliseController {

    private final AnaliseService service;

    public AnaliseController(AnaliseService service) {
        this.service = service;
    }

    
    @PostMapping
    public Analise criar(@RequestBody Analise analise) {
        return service.salvar(analise);
    }

    
    @GetMapping
    public List<Analise> listarTodas() {
        return service.listarTodas();
    }

    
    @GetMapping("/{id}")
    public Optional<Analise> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
