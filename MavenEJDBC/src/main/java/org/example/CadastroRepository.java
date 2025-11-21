package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CadastroRepository {

    private Connection conexao;
    public CadastroRepository() {
        this.conexao = FabricaConexao.getConexao();
    }

    public void salvar(Cadastro cadastro){

        String insertSQL = "INSERT INTO public.tab_cadastro (nome,idade) VALUES(?,?);";

        try {
            PreparedStatement smt = conexao.prepareStatement(insertSQL);

            smt.setString(1, cadastro.getNome());
            smt.setInt(2, cadastro.getIdade());
            smt.execute();

            System.out.println("Cadastro realizado com sucesso!");

        }catch (Exception e){
            e.printStackTrace();
        }

    }
    public void alterar(Cadastro cadastro){

        String updateSQL = "UPDATE public.tab_cadastro SET nome = ?, idade = ? WHERE id = ?;";

        try {

            PreparedStatement smt = conexao.prepareStatement(updateSQL);

            smt.setString(1, cadastro.getNome());
            smt.setInt(2, cadastro.getIdade());
            smt.setInt(3, cadastro.getId());

            smt.execute();

            System.out.println("Cadastro alterado com sucesso");

        }catch (Exception e){
            e.printStackTrace();
        }

    }
    public void excluir(Cadastro cadastro){

        String deleteSQL = "DELETE FROM public.tab_cadastro WHERE id = ?;";

        try {
            PreparedStatement smt = conexao.prepareStatement(deleteSQL);

            smt.setInt(1, cadastro.getId());

            smt.execute();

            System.out.println("Cadastro excluido com sucesso!");

        }catch (Exception e){
            e.printStackTrace();
        }

    }
    public List<Cadastro> listar(){

        List<Cadastro> cadastro = new ArrayList<>();

        String  selectAllSQL =  "SELECT id,nome,idade FROM public.tab_cadastro;";

        try{

            PreparedStatement smt = conexao.prepareStatement(selectAllSQL);
            ResultSet result = smt.executeQuery();
            while (result.next()) {

                int id = result.getInt("id");
                String column1 = result.getString("nome");
                int idade = result.getInt("idade");

                cadastro.add(new Cadastro(id, column1, idade));

            }

        }catch (Exception e){
            e.printStackTrace();
        }

        return cadastro;

    }
    public Cadastro buscar(int id){

        Cadastro cadastro = null;

        String getSQL = "SELECT id,nome,idade FROM public.tab_cadastro WHERE id = ?;";

        try {

            PreparedStatement smt = conexao.prepareStatement(getSQL);
            smt.setInt(1,id);


            ResultSet result = smt.executeQuery();

            if (result.next()) {

                cadastro = new Cadastro(result.getInt("id"),result.getString("nome"),result.getInt("idade"));

            }


        }catch (Exception e){
            e.printStackTrace();
        }

        return cadastro;

    }

}
