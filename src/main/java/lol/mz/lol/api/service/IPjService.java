package lol.mz.lol.api.service;

import java.util.List;
import java.util.Optional;

import lol.mz.lol.api.entity.Pj;

public interface IPjService {
	public List<Pj> findAllPj();
	public Pj savePj(Pj pj);
	public Optional<Pj> findPjById(Long id);
	public void deletePj(Long id);
	public void deletePj(Pj pj);
	public void deleteAllPj();

}
