package com.ahmed.watch.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ahmed.watch.entities.Model;
import com.ahmed.watch.entities.Watch;

public interface WatchRepository extends JpaRepository<Watch,Long> {
	
	 List<Watch> findByNomWatch(String nom);
	 List<Watch> findByNomWatchContains(String nom);
	 @Query("select T from Watch T where T.nomWatch like %?1 and T.prixWatch > ?2")
	 List<Watch> findByNomPrix (String nom, Double prix);
	 @Query("SELECT t FROM Watch t WHERE t.model=?1")
	 List<Watch> findByModel(Model model);
	 List<Watch> findByModelIdMod(Long id);
	 List<Watch> findByOrderByNomWatchAsc();
	 @Query("select T from Watch T order by T.nomWatch ASC, T.prixWatch DESC")
	 List<Watch> trierWatchNomsPrix ();

}
