package lol.mz.lol.api.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import lol.mz.lol.api.entity.Aldea;
import lol.mz.lol.api.service.IAldeaService;

@RestController
@RequestMapping("/api/aldeas")
@CrossOrigin(origins = "*")
public class AldeaController {

    @Autowired
    private IAldeaService aldeaService;

    @GetMapping
    public List<Aldea> getAllAldeas() {
        return aldeaService.findAllAldeas();
    }

    @GetMapping("/{id}")
    public Optional<Aldea> getAldeaById(@PathVariable Long id) {
        return aldeaService.findAldeaById(id);
    }

    @PostMapping
    public Aldea createAldea(@RequestBody Aldea aldea) {
        return aldeaService.saveAldea(aldea);
    }

    @DeleteMapping("/{id}")
    public void deleteAldea(@PathVariable Long id) {
        aldeaService.deleteAldea(id);
    }

    @DeleteMapping
    public void deleteAldea(@RequestBody Aldea aldea) {
        aldeaService.deleteAldea(aldea);
    }

    @DeleteMapping("/all")
    public void deleteAllAldeas() {
        aldeaService.deleteAllAldeas();
    }
}
