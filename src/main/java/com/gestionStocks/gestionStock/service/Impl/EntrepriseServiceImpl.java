package com.gestionStocks.gestionStock.service.Impl;

import com.gestionStocks.gestionStock.dto.EntrepriseDto;
import com.gestionStocks.gestionStock.exception.EntityNotFoundException;
import com.gestionStocks.gestionStock.exception.ErrorCodes;
import com.gestionStocks.gestionStock.exception.InvalidEntityException;
import com.gestionStocks.gestionStock.model.Entreprise;
import com.gestionStocks.gestionStock.repository.EntrepriseRepository;
import com.gestionStocks.gestionStock.service.EntrepriseService;
import com.gestionStocks.gestionStock.validation.CategorieValidation;
import com.gestionStocks.gestionStock.validation.EntrepriseValidation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class EntrepriseServiceImpl implements EntrepriseService {

    private EntrepriseRepository entrepriseRepository;
    @Autowired
    public EntrepriseServiceImpl(EntrepriseRepository entrepriseRepository){
        this.entrepriseRepository = entrepriseRepository;
    }
    @Override
    public EntrepriseDto save(EntrepriseDto dto) {

        List<String> errors = EntrepriseValidation.validate(dto);
        if (!errors.isEmpty()){
            log.error("Entrepise is not valid{}",dto);
            throw new InvalidEntityException("Entreprise est invalid", ErrorCodes.ENTREPRISE_NOT_VALID ,errors);
        }
        Optional<Entreprise> entrepriseExistant = entrepriseRepository.findByEmailAndNom(dto.getEmail(), dto.getNom());
        if (entrepriseExistant.isPresent()&& !entrepriseExistant.get().getId().equals(dto.getId())){
            log.error("Entreprise already exists with same name {} and idEntreprise {}", dto.getNom(), dto.getEmail());
            throw new InvalidEntityException(
                    "Une Entreprise avec le même nom et de de même mail existe déjà ",
                    ErrorCodes.ENTREPRISE_ALREADY_IN_USE
            );
        }
        return EntrepriseDto.fromEntity(
                entrepriseRepository.save(EntrepriseDto.toEntity(dto))
        );
    }

    @Override
    public List<EntrepriseDto> findByAll() {
        return entrepriseRepository.findAll().stream().map(EntrepriseDto::fromEntity).collect(Collectors.toList());
    }

    @Override
    public EntrepriseDto findById(Integer id) {
        if (id == null){
            log.error("l'Id est null");
            throw new EntityNotFoundException("l'id est null");
        }
        return entrepriseRepository.findById(id).map(EntrepriseDto::fromEntity).orElseThrow(() -> new EntityNotFoundException("l'Entreprise est introuvable dans la BDD avec l'id "+id,ErrorCodes.ENTREPRISE_NOT_FOUND));
    }

    @Override
    public EntrepriseDto update(EntrepriseDto dto) {
        if (dto.getId() == null){
            log.error("l'Id est null");
            throw new EntityNotFoundException("l'id est null");
        }
        entrepriseRepository.findById(dto.getId()).orElseThrow(() -> new EntityNotFoundException("l'entreprise que vous voullez modifier est introuvable dans BDD "));
        return save(dto);

    }

    @Override
    public void delete(Integer id) {
        if (id == null){
            log.error("l'Id est null");
            throw new EntityNotFoundException("l'id est null");
        }
        entrepriseRepository.deleteById(id);
    }
}
