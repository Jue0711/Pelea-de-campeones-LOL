package lol.mz.lol.api.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import lol.mz.lol.api.entity.Poder;
import lol.mz.lol.api.service.IPoderService;

@RestController
@RequestMapping("/api/poderes")
@CrossOrigin(origins = "*")
public class PoderController {

    @Autowired
    private IPoderService poderService;

    @GetMapping
    public List<Poder> getAllPoderes() {
        return poderService.findAllPoderes();
    }

    @GetMapping("/{id}")
    public Optional<Poder> getPoderById(@PathVariable Long id) {
        return poderService.findPoderById(id);
    }

    @PostMapping
    public Poder createPoder(@RequestBody Poder poder) {
        return poderService.savePoder(poder);
    }

    @DeleteMapping("/{id}")
    public void deletePoder(@PathVariable Long id) {
        poderService.deletePoder(id);
    }

    @DeleteMapping
    public void deletePoder(@RequestBody Poder poder) {
        poderService.deletePoder(poder);
    }

    @DeleteMapping("/all")
    public void deleteAllPoderes() {
        poderService.deleteAllPoderes();
    }
}
