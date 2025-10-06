package lol.mz.lol.api.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import lol.mz.lol.api.entity.Pj;
import lol.mz.lol.api.service.IPjService;

@RestController
@RequestMapping("/api/pjs")
@CrossOrigin(origins = "*")
public class PjController {

    @Autowired
    private IPjService pjService;

    @GetMapping
    public List<Pj> getAllPjs() {
        return pjService.findAllPj();
    }

    @GetMapping("/{id}")
    public Optional<Pj> getPjById(@PathVariable Long id) {
        return pjService.findPjById(id);
    }

    @PostMapping
    public Pj createPj(@RequestBody Pj pj) {
        return pjService.savePj(pj);
    }

    @DeleteMapping("/{id}")
    public void deletePj(@PathVariable Long id) {
        pjService.deletePj(id);
    }

    @DeleteMapping
    public void deletePj(@RequestBody Pj pj) {
        pjService.deletePj(pj);
    }

    @DeleteMapping("/all")
    public void deleteAllPjs() {
        pjService.deleteAllPj();
    }
}
