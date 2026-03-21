package com.example.repository;

import com.example.entity.Localizacao;
import com.example.repository.adapter.LocalizacaoRepositoryAdapter;
import com.example.repository.mongo.LocalizacaoRepositoryWithMongo;
import com.example.repository.orm.LocalizacaoOrmMongo;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class LocalizacaoRepositoryImpl implements LocalizacaoRepository{

    private final LocalizacaoRepositoryWithMongo repository;

    public LocalizacaoRepositoryImpl(LocalizacaoRepositoryWithMongo repository){
        this.repository = repository;
    }

    @Override
    public Localizacao salve(Localizacao local){
        LocalizacaoOrmMongo orm = LocalizacaoRepositoryAdapter.castEntity(local);
        LocalizacaoOrmMongo ormSave = repository.save(orm);
        return LocalizacaoRepositoryAdapter.castOrm(ormSave);
    }

    @Override
    public Optional<Localizacao> buscar(String id) {
        Optional<LocalizacaoOrmMongo> orm = repository.findById(id);

        if(orm.isPresent()){
            Localizacao local = LocalizacaoRepositoryAdapter.castOrm(orm.get());
            return Optional.of(local);
        }
        return Optional.empty();
    }

    @Override
    public List<Localizacao> listar(){
        List<LocalizacaoOrmMongo> listaOrm = repository.findAll();
        return listaOrm.stream().map(LocalizacaoRepositoryAdapter::castOrm).toList();
    }

    @Override
    public void deletar(String id){
        repository.deleteById(id);
    }
}
