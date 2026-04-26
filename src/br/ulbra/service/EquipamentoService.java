package br.ulbra.service;

import br.ulbra.dao.EquipamentoDAO;
import br.ulbra.model.Equipamento;

import java.util.List;

public class EquipamentoService {

    private EquipamentoDAO dao;

    public EquipamentoService(EquipamentoDAO dao) {
        this.dao = dao;
    }

    public void cadastrar(Equipamento equipamento) {
        if (dao.existeTag(equipamento.getTag_patrimonio())) {
            throw new RuntimeException("Já existe um equipamento com essa tag");
        }
        if (equipamento.getSala() == null || equipamento.getSala().isEmpty()) {
            throw new RuntimeException("Sala é obrigatorio");
        }

        if (equipamento.getTag_patrimonio() == null || equipamento.getTag_patrimonio().isEmpty()) {
            throw new RuntimeException("Equipamento tag é obrigatorio");
        }
        dao.salvar(equipamento);
    }

    public List<Equipamento> listar() {
        return dao.listar();
    }

    public void atualizar(Equipamento equipamento) {

        if (equipamento.getId_equipamento() <= 0) {
            throw new RuntimeException("ID obrigatório para atualizar");
        }

        if (equipamento.getTag_patrimonio() == null || equipamento.getTag_patrimonio().isEmpty()) {
            throw new RuntimeException("Tag de patrimonio é obrigatório");
        }
        if (equipamento.getSala() == null || equipamento.getSala().isEmpty()) {
            throw new RuntimeException("Sala é obrigatorio !!!");
        }

        dao.atualizar(equipamento);
    }

    public void deletar(int id_equipamento) {
        dao.deletar(id_equipamento);
    }

    public Equipamento buscar(int id_equipamento) {
        return dao.buscarPorId(id_equipamento);
    }

}
