package com.gestionStocks.gestionStock.service.Impl;

import com.gestionStocks.gestionStock.dto.ClientDto;
import com.gestionStocks.gestionStock.dto.DetteDto;
import com.gestionStocks.gestionStock.exception.EntityNotFoundException;
import com.gestionStocks.gestionStock.exception.ErrorCodes;
import com.gestionStocks.gestionStock.exception.InvalidEntityException;
import com.gestionStocks.gestionStock.model.Client;
import com.gestionStocks.gestionStock.model.Ventes;
import com.gestionStocks.gestionStock.repository.ClientRepository;
import com.gestionStocks.gestionStock.service.ClientService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ClientServiceImpl implements ClientService {
    private final ClientRepository clientRepository;

    @Autowired
    public ClientServiceImpl(ClientRepository clientRepository){
        this.clientRepository = clientRepository;
    }
    @Override
    public ClientDto save(ClientDto dto) {
        Optional<Client> client = clientRepository.findByTelClientAndIdEntreprise(dto.getTelClient(), dto.getIdEntreprise());
        if(client.isPresent() && !client.get().getId().equals(dto.getId())) {
            log.error("Categorie already exists with same name {} and idEntreprise {}", dto.getTelClient(), dto.getIdEntreprise());
            throw new InvalidEntityException(
                    "Une catégorie avec le même nom existe déjà dans cette entreprise",
                    ErrorCodes.CLIENT_ALREADY_IN_USE);
        }
        return ClientDto.fromEntity(
                clientRepository.save(ClientDto.toEntity(dto))
        );
    }

    @Override
    public ClientDto update(ClientDto dto) {
        if (dto.getId() == null){
            log.error("id is null");
        }
        clientRepository.findById(dto.getId()).orElseThrow(() ->
                new EntityNotFoundException("client que vous voulez modifier est introuvable dans la BDD")
        );
        return save(dto);
    }

    @Override
    public List<ClientDto> findByEntre(Integer id)
    {
        return clientRepository.findByIdEntreprise(id)
                .stream()
                .map(ClientDto::fromEntity)
                .collect(Collectors.toList()
                );
    }
    @Override
    public void delete(Integer id) {
        if (id == null){
            log.error("id is null");
        }
        clientRepository.deleteById(id);

    }
}
