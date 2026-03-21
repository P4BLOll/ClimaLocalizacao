package com.example.repository.mongo;

import com.example.repository.orm.LocalizacaoOrmMongo;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface LocalizacaoRepositoryWithMongo extends MongoRepository<LocalizacaoOrmMongo, String > {

}
