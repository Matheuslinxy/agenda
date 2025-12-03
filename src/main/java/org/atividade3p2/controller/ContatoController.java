package org.atividade3p2.controller;

import org.atividade3p2.database.Database;
import org.atividade3p2.model.Contato;

import java.util.ArrayList;

public class ContatoController {

    public void adicionarContato(String nome, String telefone, String email) {
        Contato c = new Contato(0, nome, telefone, email);
        Database.adicionarContato(c);
    }

    public ArrayList<Contato> listarContatos() {
        return Database.getContatos();
    }

    public boolean editarContato(int id, String nome, String telefone, String email) {
        return Database.editarContato(id, nome, telefone, email);
    }

    public boolean excluirContato(int id) {
        return Database.excluirContato(id);
    }

    public Contato buscarPorId(int id) {
        return Database.buscarPorId(id);
    }
}


