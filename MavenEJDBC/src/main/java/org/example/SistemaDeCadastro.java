package org.example;

public class SistemaDeCadastro {

    static void main(String[] args) {

        FabricaConexao.conectar();

        CadastroRepository repositorio = new CadastroRepository();

        Cadastro pessoa =repositorio.buscar(4);

        System.out.println(pessoa.getNome() + " " + pessoa.getIdade());

    }

}
