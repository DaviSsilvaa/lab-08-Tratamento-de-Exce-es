package com.figurinhas.figurinhasfutebol.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.text.Normalizer;
import java.util.HashSet;
import java.util.Set;

public class SelecaoCopa2022Validator implements ConstraintValidator<SelecaoCopa2022, String> {


    private static final Set<String> PERMITIDAS = new HashSet<>();

    static {

        add("Catar"); add("Qatar");
        add("Equador"); add("Ecuador");
        add("Senegal");
        add("Países Baixos"); add("Paises Baixos"); add("Holanda"); add("Netherlands");


        add("Inglaterra"); add("England");
        add("Irã"); add("Ira"); add("Iran");
        add("Estados Unidos"); add("EUA"); add("USA"); add("United States");
        add("País de Gales"); add("Pais de Gales"); add("Gales"); add("Wales");


        add("Argentina");
        add("Arábia Saudita"); add("Arabia Saudita"); add("Saudi Arabia");
        add("México"); add("Mexico");
        add("Polônia"); add("Polonia"); add("Poland");


        add("França"); add("Franca"); add("France");
        add("Austrália"); add("Australia");
        add("Dinamarca"); add("Denmark");
        add("Tunísia"); add("Tunisia");


        add("Espanha"); add("Spain");
        add("Costa Rica");
        add("Alemanha"); add("Germany");
        add("Japão"); add("Japao"); add("Japan");


        add("Bélgica"); add("Belgica"); add("Belgium");
        add("Canadá"); add("Canada");
        add("Marrocos"); add("Morocco");
        add("Croácia"); add("Croacia"); add("Croatia");

        add("Brasil"); add("Brazil");
        add("Sérvia"); add("Servia"); add("Serbia");
        add("Suíça"); add("Suica"); add("Switzerland");
        add("Camarões"); add("Camaroes"); add("Cameroon");


        add("Portugal");
        add("Gana"); add("Ghana");
        add("Uruguai"); add("Uruguay");
        add("Coreia do Sul"); add("Coréia do Sul"); add("República da Coreia"); add("South Korea");
    }

    private static void add(String nome) {
        PERMITIDAS.add(normalize(nome));
    }

    private static String normalize(String s) {
        if (s == null) return null;
        String n = Normalizer.normalize(s.trim().toLowerCase(), Normalizer.Form.NFD);
        return n.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {

        if (value == null || value.isBlank()) return true;
        return PERMITIDAS.contains(normalize(value));
    }
}
