package org.atividade3p2.database;

import org.atividade3p2.model.Contato;
import java.util.ArrayList;

    public class Database {


        private static ArrayList<Contato> contatos = new ArrayList<>();


        private static int proximoId = 1;


        public static void adicionarContato(Contato c) {
            c.setId(proximoId++);
            contatos.add(c);
        }


        public static ArrayList<Contato> getContatos() {
            return contatos;
        }


        public static Contato buscarPorId(int id) {
            for (Contato c : contatos) {
                if (c.getId() == id) {
                    return c;
                }
            }
            return null;
        }


        public static boolean editarContato(int id, String novoNome, String novoTelefone, String novoEmail) {
            Contato c = buscarPorId(id);

            if (c != null) {
                c.setNome(novoNome);
                c.setTelefone(novoTelefone);
                c.setEmail(novoEmail);
                return true;
            }

            return false;
        }


        public static boolean excluirContato(int id) {
            Contato c = buscarPorId(id);

            if (c != null) {
                contatos.remove(c);
                return true;
            }

            return false;
        }
    }


