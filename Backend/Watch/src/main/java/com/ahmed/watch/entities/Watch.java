package com.ahmed.watch.entities;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
@Entity
public class Watch {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long idwatch ;
	private String nomWatch ;
	private String desWatch ;
	private Double prixWatch ;
	private Date dateCreation ;
	private String emailwatch ;
	@ManyToOne
	@JsonIgnoreProperties("watches")
	private Model model ;

	@OneToMany(mappedBy = "watch", fetch = jakarta.persistence.FetchType.EAGER)
	private List<Image> images;
	
	
	
	
	
	public Watch() {
		super();
	
	}
	
	
	
	public Watch( String nomWatch, String desWatch, Double prixWatch, Date dateCreation, String emailwatch) {
		super();
	
		this.nomWatch = nomWatch;
		this.desWatch = desWatch;
		this.prixWatch = prixWatch;
		this.dateCreation = dateCreation;
		this.emailwatch = emailwatch;
	}



	public long getIdwatch() {
		return idwatch;
	}
	public void setIdwatch(long idwatch) {
		this.idwatch = idwatch;
	}
	public String getNomWatch() {
		return nomWatch;
	}
	public void setNomWatch(String nomWatch) {
		this.nomWatch = nomWatch;
	}
	public String getDesWatch() {
		return desWatch;
	}
	public void setDesWatch(String desWatch) {
		this.desWatch = desWatch;
	}
	public Double getPrixWatch() {
		return prixWatch;
	}
	public void setPrixWatch(Double prixWatch) {
		this.prixWatch = prixWatch;
	}
	public Date getDateCreation() {
		return dateCreation;
	}
	public void setDateCreation(Date dateCreation) {
		this.dateCreation = dateCreation;
	}
	public String getEmailwatch() {
		return emailwatch;
	}
	public void setEmailwatch(String emailwatch) {
		this.emailwatch = emailwatch;
	}



	@Override
	public String toString() {
		return "Watch [idwatch=" + idwatch + ", nomWatch=" + nomWatch + ", desWatch=" + desWatch + ", prixWatch=" + prixWatch
				+ ", dateCreation=" + dateCreation + ", emailwatch=" + emailwatch + "]";
	}



	public Model getModel() {
		return model;
	}

	public void setModel(Model model) {
		this.model = model;
	}

	public List<Image> getImages() {
		return images;
	}

	public void setImages(List<Image> images) {
		this.images = images;
	}
	
	
	
	

}



