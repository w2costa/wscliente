package com.knight.estoque;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        ListagemLivrosService listagemLivrosService = new ListagemLivrosService(
                Livro.class.getResource("/livros.wsdl"));

        ListagemLivros listagemLivros = listagemLivrosService.getListagemLivrosPort();

        List<Livro> livros = listagemLivros.listarLivrosPaginacao(0, 2);

        for (Livro livro : livros) {
            System.out.println("Nome do livro: " + livro.getNome());
            System.out.println("Editora do livro: " + livro.getEditora());
            System.out.println("---");
        }
    }
}