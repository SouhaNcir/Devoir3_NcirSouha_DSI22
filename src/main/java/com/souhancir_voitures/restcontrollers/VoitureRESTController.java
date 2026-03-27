package com.souhancir_voitures.restcontrollers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.souhancir_voitures.dto.VoitureDTO;
import com.souhancir_voitures.entities.Voiture;
import com.souhancir_voitures.service.VoitureService;

@RestController
@RequestMapping("/api") // L'URL de base est juste "/api"
@CrossOrigin
public class VoitureRESTController {
	
	@Autowired
	VoitureService voitureService;
	
	@RequestMapping(method = RequestMethod.GET)
	public List<VoitureDTO> getAllVoitures() {
		return voitureService.getAllVoitures();
	} 	
	
	@RequestMapping(value="/{id}", method = RequestMethod.GET)
	public VoitureDTO getVoitureById(@PathVariable("id") Long id) { // J'ai renommé getProduit en getVoiture	
		return voitureService.getVoiture(id);
    }
	
	@RequestMapping(method = RequestMethod.POST)
	public VoitureDTO createVoiture(@RequestBody VoitureDTO voitureDTO) {
		return voitureService.saveVoiture(voitureDTO);
	}
	
	@RequestMapping(method = RequestMethod.PUT)
	public VoitureDTO updateVoiture(@RequestBody VoitureDTO voitureDTO) {
		return voitureService.updateVoiture(voitureDTO);
	}
	
	@RequestMapping(value="/{id}", method = RequestMethod.DELETE)
	public void deleteVoiture(@PathVariable("id") Long id) {
		voitureService.deleteVoitureById(id);
	}
	
	// CORRECTION ICI : Remplacement de idCat par idMar pour que ça corresponde
	@RequestMapping(value="/prodscat/{idMar}", method = RequestMethod.GET)
	public List<Voiture> getVoituresByMarId(@PathVariable("idMar") Long idMar) {
		return voitureService.findByMarqueIdMar(idMar);
	}
}	