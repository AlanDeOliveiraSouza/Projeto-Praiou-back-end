package br.gov.sp.fatec.pg.praiou.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import br.gov.sp.fatec.pg.praiou.database.MySQLConnection;
import br.gov.sp.fatec.pg.praiou.model.Atleta;

public class AtletaRepository {

    public static Atleta pegarAtletaPorId(Integer id) throws Exception {
        // Pega os dados de um atleta do banco de dados pelo id
	System.out.println("OK");
        String sql = "SELECT * FROM usuario WHERE id_usuario = ?";

        Atleta atleta = new Atleta();

        try(Connection conexao = MySQLConnection.conectar(); PreparedStatement pstmt = conexao.prepareStatement(sql);) {
            pstmt.setInt(1, id);

            ResultSet rs = pstmt.executeQuery();

            if(rs.next()) {
                atleta.setId(rs.getInt("id_usuario"));
                atleta.setNome(rs.getString("nm_usuario"));
                atleta.setEmail(rs.getString("nm_email_usuario"));
                if(rs.getString("dt_nascimento") == null) { atleta.setDataNascimento(null);}
                else { atleta.setDataNascimento(LocalDate.parse(rs.getString("dt_nascimento"))); } // Converte data do banco para LocalDate
                atleta.setFotoPerfil(rs.getString("im_perfil"));
                atleta.setBio(rs.getString("ds_bio"));
                atleta.setPontuacao(rs.getInt("vl_pontuacao"));
                atleta.setStatusAdministrador(false);
                atleta.setToken(rs.getString("cd_token"));

            }
        } catch(SQLException e) {

            System.out.println("Erro ao coletar usuário do banco: " + e.getMessage());
        }

        return atleta;
    }

    public static Atleta pegarAtletaPorEmail(String email) throws Exception {
        // Pega os dados de um atleta do banco de dados pelo id

        String sql = "SELECT * FROM usuario WHERE nm_email_usuario = ?";

        Atleta atleta = new Atleta();

        try(Connection conexao = MySQLConnection.conectar(); PreparedStatement pstmt = conexao.prepareStatement(sql);) {
            pstmt.setString(1, email);

            ResultSet rs = pstmt.executeQuery();

            if(rs.next()) {
                atleta.setId(rs.getInt("id_usuario"));
                atleta.setNome(rs.getString("nm_usuario"));
                atleta.setEmail(rs.getString("nm_email_usuario"));
                if(rs.getString("dt_nascimento") == null) { atleta.setDataNascimento(null);}
                else { atleta.setDataNascimento(LocalDate.parse(rs.getString("dt_nascimento"))); } // Converte data do banco para LocalDate
                atleta.setFotoPerfil(rs.getString("im_perfil"));
                atleta.setBio(rs.getString("ds_bio"));
                atleta.setPontuacao(rs.getInt("vl_pontuacao"));
                atleta.setStatusAdministrador(false);
                atleta.setToken(rs.getString("cd_token"));
            }
        } catch(SQLException e) {
            System.out.println("Erro ao buscar atleta do banco: " + e.getMessage());
        }

        return atleta;
    }

    public static Atleta pegarPerfilPorToken(String token) throws Exception {
        // Pega o perfil de um atleta do banco de dados a partir do token
        
        String sql = "SELECT * FROM usuario WHERE cd_token = ?";
        Atleta atleta = new Atleta();
        
        try(Connection conexao = MySQLConnection.conectar(); PreparedStatement pstmt = conexao.prepareStatement(sql);) {
            pstmt.setString(1, token);
            
            ResultSet rs = pstmt.executeQuery();
            if(rs.next()) {
                atleta.setId(rs.getInt("id_usuario"));
                atleta.setNome(rs.getString("nm_usuario"));
                atleta.setEmail(rs.getString("nm_email_usuario"));
                if(rs.getString("dt_nascimento") == null) { atleta.setDataNascimento(null);}
                else { atleta.setDataNascimento(LocalDate.parse(rs.getString("dt_nascimento"))); } // Converte data do banco para LocalDate                atleta.setFotoPerfil(rs.getString("im_perfil"));
                atleta.setBio(rs.getString("ds_bio"));
                atleta.setPontuacao(rs.getInt("vl_pontuacao"));
                atleta.setStatusAdministrador(false);
            }
        } catch(SQLException e) {
            e.printStackTrace();
            System.out.println("Erro ao buscar atleta: " + e.getMessage());
        }
        
        return atleta;
    }

    public static List<Atleta> pegarClassificacao() throws Exception {
        String sql = "SELECT id_usuario, nm_usuario, vl_pontuacao, im_perfil FROM usuario ORDER BY vl_pontuacao DESC";

        List<Atleta> atletas = new ArrayList<>();

        try(Connection conexao = MySQLConnection.conectar(); PreparedStatement pstmt = conexao.prepareStatement(sql);) {
            ResultSet rs = pstmt.executeQuery();

            while(rs.next()) {
                Atleta a = new Atleta();

                a.setId(rs.getInt("id_usuario"));
                a.setNome(rs.getString("nm_usuario"));
                a.setPontuacao(rs.getInt("vl_pontuacao"));
                a.setFotoPerfil(rs.getString("im_perfil"));

                atletas.add(a);
            }
        } catch(SQLException e) {
            System.out.println("Erro ao coletar classificação: " + e.getMessage());
        }

        return atletas;
    }

    public static void alterarBio(String token, String bio) throws Exception {
        String sql = "UPDATE usuario SET ds_bio = ? WHERE cd_token = ?";

        try(Connection conexao = MySQLConnection.conectar(); PreparedStatement pstmt = conexao.prepareStatement(sql);) {
            pstmt.setString(1, bio);
            pstmt.setString(2, token);

            pstmt.executeUpdate();
        } catch(SQLException e) {
            System.out.println("Erro ao alterar bio: " + e.getMessage());
        }
    }

    public static void alterarFotoPerfil(String token, String fotoPerfil) throws Exception {
        String sql = "UPDATE usuario SET im_perfil = ? WHERE cd_token = ?";

        try(Connection conexao = MySQLConnection.conectar(); PreparedStatement pstmt = conexao.prepareStatement(sql);) {
            pstmt.setString(1, fotoPerfil);
            pstmt.setString(2, token);

            pstmt.executeUpdate();
        } catch(SQLException e) {
            System.out.println("Erro ao alterar imagem: " + e.getMessage());
        }
    }

}
