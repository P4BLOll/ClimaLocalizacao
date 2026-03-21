package com.example.repository.adapter;

import com.example.entity.Localizacao;
import com.example.repository.orm.LocalizacaoOrmMongo;

public class LocalizacaoRepositoryAdapter {
    private LocalizacaoRepositoryAdapter(){}

    public static Localizacao castOrm(LocalizacaoOrmMongo orm){
        return new Localizacao(
                orm.id(),
                orm.latitude(),
                orm.longitude(),
                orm.timeZone(),
                orm.dataHora(),
                orm.temperaturaDia(),
                orm.uniTempDia(),
                orm.vento(),
                orm.uniVento()
        );
    }

    public static LocalizacaoOrmMongo castEntity(Localizacao entity){
        return new LocalizacaoOrmMongo(
                entity.id(),
                entity.latitude(),
                entity.longitude(),
                entity.timeZone(),
                entity.dataHora(),
                entity.temperaturaDia(),
                entity.uniTempDia(),
                entity.vento(),
                entity.uniVento()
        );
    }
}
