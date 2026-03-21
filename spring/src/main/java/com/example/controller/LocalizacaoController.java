package com.example.controller;

import com.example.controller.adapter.LocalizacaoControllerAdapter;
import com.example.controller.dto.request.LocalizacaoRequest;
import com.example.controller.dto.response.LocalizacaoResponse;
import com.example.entity.Localizacao;
import com.example.integration.LocalizacaoIntegration;
import com.example.repository.LocalizacaoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LocalizacaoController{

    public final LocalizacaoIntegration localIntegration;
    public final LocalizacaoRepository localRepository;

    public LocalizacaoController(LocalizacaoRepository localRepository, LocalizacaoIntegration localIntegration){
        this.localRepository = localRepository;
        this.localIntegration = localIntegration;
    }

    @PostMapping("/local/consultar")
    public LocalizacaoResponse salvar(@RequestBody LocalizacaoRequest request){
        Localizacao local = localIntegration.tempoLocal(request.latitude(), request.longitude());
        Localizacao localSalvo = localRepository.salve(local);
        return LocalizacaoControllerAdapter.castResponse(localSalvo);
    }

    @GetMapping("/local/{id}")
    public LocalizacaoResponse buscar(@PathVariable String id){
        Localizacao local = localRepository.buscar(id).orElseThrow(() -> new RuntimeException("Local não encontrado"));
        return LocalizacaoControllerAdapter.castResponse(local);
    }

    @GetMapping("/locais")
    public List<LocalizacaoResponse> Listar(){
        List<Localizacao> locais = localRepository.listar();
        return locais.stream().map(LocalizacaoControllerAdapter::castResponse).toList();
    }

    @DeleteMapping("/local/deletar/{id}")
    public void deletar(@PathVariable String id){
        Localizacao local = localRepository.buscar(id).orElseThrow(() -> new RuntimeException("Local não encontrado"));
        localRepository.deletar(id);
    }

}
