package lol.mz.lol.api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lol.mz.lol.api.entity.Poder;
import lol.mz.lol.repository.PoderRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PoderService implements IPoderService {

    @Autowired
    private PoderRepository poderRepository;

    @Override
    public List<Poder> findAllPoderes() {
        return poderRepository.findAll();
    }

    @Override
    public Poder savePoder(Poder poder) {
        return poderRepository.save(poder);
    }

    @Override
    public Optional<Poder> findPoderById(Long id) {
        return poderRepository.findById(id);
    }

    @Override
    public void deletePoder(Long id) {
        poderRepository.deleteById(id);
    }

    @Override
    public void deletePoder(Poder poder) {
        poderRepository.delete(poder);
    }

    @Override
    public void deleteAllPoderes() {
        poderRepository.deleteAll();
    }

}
