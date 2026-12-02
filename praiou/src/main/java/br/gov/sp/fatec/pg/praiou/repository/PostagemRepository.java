package br.gov.sp.fatec.pg.praiou.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import br.gov.sp.fatec.pg.praiou.database.MySQLConnection;
import br.gov.sp.fatec.pg.praiou.model.Postagem;

public class PostagemRepository {

    public static void criarPostagem(int idUsuario, String texto, String imagem) throws Exception {
        String sql = "INSERT INTO postagem (id_usuario, ds_postagem, im_postagem) VALUES (?, ?, ?);";

        try (Connection conexao = MySQLConnection.conectar();
            PreparedStatement pstmt = conexao.prepareStatement(sql)) {

            pstmt.setInt(1, idUsuario);
            pstmt.setString(2, texto);

            if (imagem != null && !imagem.isBlank()) {
                pstmt.setString(3, imagem);
            } else {
                pstmt.setNull(3, 0);
            }

            pstmt.executeUpdate();
            System.out.println("Postagem criada com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao criar postagem: " + e.getMessage());
            throw e;
        }
    }

    public static List<Postagem> pegarTodasPostagens() throws Exception {
        // Coleta todos as postagens do banco de dados
        String sql = "SELECT * FROM postagem";

        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        List<Postagem> postagens = new ArrayList<>();

        try(Connection conexao = MySQLConnection.conectar(); PreparedStatement pstmt = conexao.prepareStatement(sql);) {
            ResultSet rs = pstmt.executeQuery();

            while(rs.next()) {
                Postagem post = new Postagem();
                post.setId(rs.getInt("id_postagem"));
                post.setIdUsuario(rs.getInt("id_usuario"));
                post.setTexto(rs.getString("ds_postagem"));
                post.setData(Timestamp.valueOf(LocalDateTime.parse(rs.getString("dt_postagem"), formatador)));
                if(rs.getString("im_postagem") != null) {
                    post.setImagem(rs.getString("im_postagem"));
                }

                postagens.add(post);
            }
            System.out.println("Postagens encontradas com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao buscar postagens: " + e.getMessage());
        }
        return postagens;
    }

    public static List<Postagem> pegarPostagensPorToken(String token) throws Exception {
        // Coleta todas as postagens do usuário logado
        String sql = "SELECT * FROM postagem p JOIN usuario u WHERE p.id_usuario = u.id_usuario AND u.cd_token = ?";

        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        List<Postagem> postagens = new ArrayList<>();

        try(Connection conexao = MySQLConnection.conectar(); PreparedStatement pstmt = conexao.prepareStatement(sql);) {
            pstmt.setString(1, token);
            
            ResultSet rs = pstmt.executeQuery();

            while(rs.next()) {
                Postagem post = new Postagem();
                post.setId(rs.getInt("id_postagem"));
                post.setIdUsuario(rs.getInt("id_usuario"));
                post.setTexto(rs.getString("ds_postagem"));
                post.setData(Timestamp.valueOf(LocalDateTime.parse(rs.getString("dt_postagem"), formatador)));
                if(rs.getString("im_postagem") != null) {
                    post.setImagem(rs.getString("im_postagem"));
                }

                postagens.add(post);
            }
            System.out.println("Postagens encontradas com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao buscar postagens: " + e.getMessage());
        }
        return postagens;
    }

}