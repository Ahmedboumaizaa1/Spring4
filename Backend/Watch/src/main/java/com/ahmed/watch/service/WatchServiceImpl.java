package com.ahmed.watch.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ahmed.watch.entities.Model;
import com.ahmed.watch.entities.Watch;
import com.ahmed.watch.repos.WatchRepository;
@Service
public class WatchServiceImpl implements WatchService{
	@Autowired
	WatchRepository watchRepository ;
	public Watch saveWatch(Watch T) {
		return watchRepository.save(T);
	}

	@Override
	public Watch updateWatch(Watch T) {
		// Load existing watch to preserve images - don't overwrite them
		Watch existing = watchRepository.findById(T.getIdwatch()).orElse(null);
		if (existing != null) {
			T.setImages(existing.getImages());
		}
		return watchRepository.save(T);
	}

	@Override
	public void deleteWatch(Watch T) {
		watchRepository.delete(T);
		
	}

	@Override
	public void deleteWatchById(long id) {
		watchRepository.deleteById(id);
	}

	@Override
	public Watch getWatch(long id) {
		return watchRepository.findById(id).get();
	}

	@Override
	public List<Watch> getAllWatch() {
	
		return watchRepository.findAll();
	}

	@Override
	public List<Watch> findByNomPrix(String nom, Double prix) {
		return watchRepository.findByNomPrix(nom, prix);
	}

	

	@Override
	public List<Watch> findByModelIdMod(Long id) {
		// TODO Auto-generated method stub
		return watchRepository.findByModelIdMod(id);
	}

	@Override
	public List<Watch> findByOrderByNomWatchAsc() {
		// TODO Auto-generated method stub
		return watchRepository.findByOrderByNomWatchAsc();
	}

	@Override
	public List<Watch> trierWatchNomsPrix() {
		// TODO Auto-generated method stub
		return watchRepository.trierWatchNomsPrix();
	}

	@Override
	public List<Watch> findByNomWatch(String nom) {
		// TODO Auto-generated method stub
		return watchRepository.findByNomWatch(nom);
	}

	@Override
	public List<Watch> findByNomWatchContains(String nom) {
		// TODO Auto-generated method stub
		return watchRepository.findByNomWatchContains(nom);
	}
	@Override
	public List<Watch> findByModel(Model model){
		return watchRepository.findByModel(model);
		
	}

	
}







