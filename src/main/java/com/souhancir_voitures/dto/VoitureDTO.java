package com.souhancir_voitures.dto;

import java.util.Date;

import com.souhancir_voitures.entities.Marque;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VoitureDTO {
	private Long idVoiture;
	private String modele;
	private Date dateFabrication;
    private String couleur;
    private String typeCarburant;
    private String boiteVitesse;
    private double prixVoiture;
    private Marque marque;
    private String nomMar;
    
	public Long getIdVoiture() {
		return idVoiture;
	}
	public void setIdVoiture(Long idVoiture) {
		this.idVoiture = idVoiture;
	}
	public String getModele() {
		return modele;
	}
	public void setModele(String modele) {
		this.modele = modele;
	}
	public Date getDateFabrication() {
		return dateFabrication;
	}
	public void setDateFabrication(Date dateFabrication) {
		this.dateFabrication = dateFabrication;
	}
	public String getCouleur() {
		return couleur;
	}
	public void setCouleur(String couleur) {
		this.couleur = couleur;
	}
	public String getTypeCarburant() {
		return typeCarburant;
	}
	public void setTypeCarburant(String typeCarburant) {
		this.typeCarburant = typeCarburant;
	}
	public String getBoiteVitesse() {
		return boiteVitesse;
	}
	public void setBoiteVitesse(String boiteVitesse) {
		this.boiteVitesse = boiteVitesse;
	}
	public double getPrixVoiture() {
		return prixVoiture;
	}
	public void setPrixVoiture(double prixVoiture) {
		this.prixVoiture = prixVoiture;
	}
	public Marque getMarque() {
		return marque;
	}
	public void setMarque(Marque marque) {
		this.marque = marque;
	}
	public String getNomMar() {
		return nomMar;
	}
	public void setNomMar(String nomMar) {
		this.nomMar = nomMar;
	}
    
    

}
