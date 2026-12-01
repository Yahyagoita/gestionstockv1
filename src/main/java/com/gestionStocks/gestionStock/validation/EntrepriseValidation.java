
package com.gestionStocks.gestionStock.validation;

import com.gestionStocks.gestionStock.dto.EntrepriseDto;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class EntrepriseValidation {

    public static List<String> validate(EntrepriseDto dto) {

        List<String> errors = new ArrayList<>();

        if (dto == null) {
            errors.add("Veuillez renseigner les informations de l'entreprise.");
            return errors;
        }

        if (!StringUtils.hasText(dto.getNom())) {
            errors.add("Veuillez renseigner le nom de l'entreprise.");
        }

        if (!StringUtils.hasText(dto.getEmail())) {
            errors.add("Veuillez renseigner le mail de l'entreprise.");
        }

        if (!StringUtils.hasText(dto.getTel())) {
            errors.add("Veuillez renseigner le numéro de téléphone de l'entreprise.");
        }

        return errors;
    }
}
