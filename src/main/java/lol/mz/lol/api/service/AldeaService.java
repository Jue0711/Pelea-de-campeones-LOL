package lol.mz.lol.api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lol.mz.lol.api.entity.Aldea;
import lol.mz.lol.repository.AldeaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AldeaService implements IAldeaService {

    @Autowired
    private AldeaRepository aldeaRepository;

    @Override
    public List<Aldea> findAllAldeas() {
        return aldeaRepository.findAll();
    }

    @Override
    public Aldea saveAldea(Aldea aldea) {
        return aldeaRepository.save(aldea);
    }

    @Override
    public Optional<Aldea> findAldeaById(Long id) {
        return aldeaRepository.findById(id);
    }

    @Override
    public void deleteAldea(Long id) {
        aldeaRepository.deleteById(id);
    }

    @Override
    public void deleteAldea(Aldea aldea) {
        aldeaRepository.delete(aldea);
    }

    @Override
    public void deleteAllAldeas() {
        aldeaRepository.deleteAll();
    }

}

