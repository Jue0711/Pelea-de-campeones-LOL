package lol.mz.lol.api.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lol.mz.lol.api.entity.Pj;
import lol.mz.lol.repository.PjRepository;
import java.util.List;
import java.util.Optional;

@Service
public class PjService implements IPjService {

    @Autowired
    private PjRepository pjRepository;

    @Override
    public List<Pj> findAllPj() {
        return pjRepository.findAll();
    }

    @Override
    public Pj savePj(Pj pj) {
        return pjRepository.save(pj);
    }

    @Override
    public Optional<Pj> findPjById(Long id) {
        return pjRepository.findById(id);
    }

    @Override
    public void deletePj(Long id) {
        pjRepository.deleteById(id);
    }

    @Override
    public void deletePj(Pj pj) {
        pjRepository.delete(pj);
    }

    @Override
    public void deleteAllPj() {
        pjRepository.deleteAll();
    }
}
