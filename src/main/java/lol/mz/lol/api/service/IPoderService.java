package lol.mz.lol.api.service;

import java.util.List;
import java.util.Optional;

import lol.mz.lol.api.entity.Poder;

public interface IPoderService {
    public List<Poder> findAllPoderes();
    public Poder savePoder(Poder poder);
    public Optional<Poder> findPoderById(Long id);
    public void deletePoder(Long id);
    public void deletePoder(Poder poder);
    public void deleteAllPoderes();
}
