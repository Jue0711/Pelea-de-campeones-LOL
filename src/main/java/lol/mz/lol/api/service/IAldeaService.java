package lol.mz.lol.api.service;

import java.util.List;
import java.util.Optional;

import lol.mz.lol.api.entity.Aldea;

public interface IAldeaService {
    public List<Aldea> findAllAldeas(); 
    public Aldea saveAldea(Aldea aldea);
    public Optional<Aldea> findAldeaById(Long id);
    public void deleteAldea(Long id);
    public void deleteAldea(Aldea aldea);
    public void deleteAllAldeas();    
}
