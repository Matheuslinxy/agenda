package org.atividade3p2.dao;

import org.atividade3p2.model.Contato;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class ContatoDAO {

    private static final String ARQUIVO = "contatos.csv";


    public void salvarContato(Contato contato) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO, true))) {
            writer.write(contato.getId() + "," + contato.getNome() + "," +
                    contato.getTelefone() + "," + contato.getEmail());
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public List<Contato> listarContatos() {
        List<Contato> contatos = new ArrayList<>();

        try {
            List<String> linhas = Files.readAllLines(Paths.get(ARQUIVO));

            for (String linha : linhas) {


                if (linha.trim().isEmpty()) continue;

                String[] campos = linha.split(",");


                if (campos.length < 4) continue;

                int id = Integer.parseInt(campos[0]);
                String nome = campos[1];
                String telefone = campos[2];
                String email = campos[3];

                contatos.add(new Contato(id, nome, telefone, email));
            }

        } catch (IOException e) {
            System.out.println("Arquivo não encontrado, será criado ao salvar um contato.");
        }

        return contatos;
    }


    public void atualizarContato(Contato contatoAtualizado) {
        List<Contato> contatos = listarContatos();
        List<Contato> novosContatos = new ArrayList<>();

        for (Contato c : contatos) {
            if (c.getId() == contatoAtualizado.getId()) {
                novosContatos.add(contatoAtualizado);
            } else {
                novosContatos.add(c);
            }
        }

        salvarListaCompleta(novosContatos);
    }


    public void excluirContato(int id) {
        List<Contato> contatos = listarContatos();
        List<Contato> novosContatos = new ArrayList<>();

        for (Contato c : contatos) {
            if (c.getId() != id) {
                novosContatos.add(c);
            }
        }

        salvarListaCompleta(novosContatos);
    }


    private void salvarListaCompleta(List<Contato> contatos) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO))) {
            for (Contato c : contatos) {
                writer.write(c.getId() + "," + c.getNome() + "," +
                        c.getTelefone() + "," + c.getEmail());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public int gerarNovoId() {
        List<Contato> contatos = listarContatos();
        if (contatos.isEmpty()) return 1;

        return contatos.get(contatos.size() - 1).getId() + 1;
    }
}
