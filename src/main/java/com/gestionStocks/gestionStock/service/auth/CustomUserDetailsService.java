/*package com.gestionStocks.gestionStock.service.auth;

import com.gestionStocks.gestionStock.exception.EntityNotFoundException;
import com.gestionStocks.gestionStock.exception.ErrorCodes;
import com.gestionStocks.gestionStock.model.Utilisateur;
import com.gestionStocks.gestionStock.repository.UtilisateurRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private UtilisateurRepository utilisateurRepository;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Utilisateur utilisateur  = utilisateurRepository.findByEmail(email).orElseThrow(() ->
                new EntityNotFoundException("Utilisateur non trouver", ErrorCodes.UTILISATEUR_NOT_FOUND)
        );
        return new User(
                utilisateur.getEmail(),
                utilisateur.getMotPasse(),
                utilisateur.getRoles()
                        .stream()
                        .map(role -> new SimpleGrantedAuthority(role.getNomRole()))
                        .toList()
        );
    }
}*/
