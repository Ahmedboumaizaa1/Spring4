package com.ahmed.watch.service;

import java.util.List;



import com.ahmed.watch.entities.Model;
import com.ahmed.watch.entities.Watch;

public interface WatchService {
	Watch saveWatch(Watch T);
	Watch updateWatch(Watch T);
	void deleteWatch(Watch T);
	void deleteWatchById(long id);
	Watch getWatch(long id);
	 List<Watch> findByNomPrix (String nom, Double prix);
	 List<Watch> findByModel(Model model);
	 List<Watch>getAllWatch();
	 List<Watch> findByModelIdMod(Long id);
	 List<Watch> findByOrderByNomWatchAsc();
	 List<Watch> trierWatchNomsPrix ();
	
	 List<Watch> findByNomWatch(String nom);
	 List<Watch> findByNomWatchContains(String nom);
	 


}
