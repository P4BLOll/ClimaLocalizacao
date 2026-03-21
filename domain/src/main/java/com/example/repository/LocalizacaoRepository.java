package com.example.repository;

import com.example.entity.Localizacao;

import java.util.List;
import java.util.Optional;

public interface LocalizacaoRepository {
    Localizacao salve(Localizacao local);
    Optional<Localizacao> buscar(String id);
    List<Localizacao> listar();
    void deletar(String id);
}
