package com.example.repository.orm;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(value = "localizacao")
public record LocalizacaoOrmMongo(
        @Id String id,
        Double latitude,
        Double longitude,
        String timeZone,
        String dataHora,
        Double temperaturaDia,
        String uniTempDia,
        Double vento,
        String uniVento
) {

}
