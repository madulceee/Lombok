package com.aprendendoLombok.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.aprendendoLombok.entity.ItemExecucao;
import com.aprendendoLombok.repository.ItemExecucaoRepository;

@Service
public class ItemExecucaoService {

    private final ItemExecucaoRepository itemExecucaoRepository;

    public ItemExecucaoService(ItemExecucaoRepository itemExecucaoRepository) {
        this.itemExecucaoRepository = itemExecucaoRepository;
    }

    public List<ItemExecucao> buscarTodos() {
        return itemExecucaoRepository.findAll();
    }

    public ItemExecucao buscarPorId(Long id) {
        Optional<ItemExecucao> item = itemExecucaoRepository.findById(id);
        return item.orElse(null);
    }

    public ItemExecucao salvar(ItemExecucao itemExecucao) {
        return itemExecucaoRepository.save(itemExecucao);
    }

    public ItemExecucao alterarItemExecucao(Long id, ItemExecucao alterarIE) {
    	Optional<ItemExecucao> existeItemExecucao = itemExecucaoRepository.findById(id);
    	if(existeItemExecucao.isPresent()) {
    		ItemExecucao itemExecucao = existeItemExecucao.get();
    		BeanUtils.copyProperties(alterarIE, itemExecucao, "id");
    		return itemExecucaoRepository.save(itemExecucao);
    	}
    	return null;
    }

    public Boolean deletar(Long id) {
        Optional<ItemExecucao> item = itemExecucaoRepository.findById(id);

        if (item.isPresent()) {
            itemExecucaoRepository.deleteById(id);
            return true;
        }

        return false;
    }
}
