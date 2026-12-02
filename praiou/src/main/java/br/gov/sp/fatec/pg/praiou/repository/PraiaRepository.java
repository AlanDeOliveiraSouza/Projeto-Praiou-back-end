package br.gov.sp.fatec.pg.praiou.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.gov.sp.fatec.pg.praiou.database.MySQLConnection;
import br.gov.sp.fatec.pg.praiou.model.Praia;

public class PraiaRepository {

    public static List<Praia> pegarTodasPraias() throws Exception {
        // Coleta todas as praias do banco de dados

        String sql = "SELECT id_praia, nm_praia, sg_cidade, im_praia, vl_latitude, vl_longitude FROM praia";

        List<Praia> praias = new ArrayList<>();

        try(Connection conexao = MySQLConnection.conectar();
            PreparedStatement pstmt = conexao.prepareStatement(sql);) {

            ResultSet rs = pstmt.executeQuery();

            while(rs.next()) {
                // É declarada uma nova instância de praia
                Praia praia = new Praia();

                praia.setId(rs.getInt("id_praia"));
                praia.setNome(rs.getString("nm_praia"));
                praia.setSiglaCidade(rs.getString("sg_cidade"));
                praia.setImagem(rs.getString("im_praia"));
                praia.setLatitude(rs.getDouble("vl_latitude"));
                praia.setLongitude(rs.getDouble("vl_longitude"));

                praias.add(praia);
            }
            System.out.println("Praias encontradas com sucesso!");
        } catch(SQLException e) {
            System.out.println("Erro ao buscar praias: " + e.getMessage());
        }

        return praias;
    }

    public static List<Praia> pegarPraiasPorCidade(String siglaCidade) throws Exception {
        // Coleta todas as praias de uma cidade específica do banco de dados

        String sql = "SELECT id_praia, nm_praia, sg_cidade, im_praia, vl_latitude, vl_longitude FROM praia WHERE sg_cidade = ?";

        List<Praia> praias = new ArrayList<>();

        try(Connection conexao = MySQLConnection.conectar();
            PreparedStatement pstmt = conexao.prepareStatement(sql);) {

            pstmt.setString(1, siglaCidade);

            ResultSet rs = pstmt.executeQuery();

            while(rs.next()) {
                // É declarada uma nova instância de praia
                Praia praia = new Praia();

                praia.setId(rs.getInt("id_praia"));
                praia.setNome(rs.getString("nm_praia"));
                praia.setSiglaCidade(rs.getString("sg_cidade"));
                praia.setImagem(rs.getString("im_praia"));
                praia.setLatitude(rs.getDouble("vl_latitude"));
                praia.setLongitude(rs.getDouble("vl_longitude"));

                praias.add(praia);
            }
            System.out.println("Praias encontradas com sucesso!");
        } catch(SQLException e) {
            System.out.println("Erro ao buscar praias por cidade: " + e.getMessage());
        }

        return praias;
    }

    public static Praia pegarPraiaPorId(Integer id) throws Exception {
        // Coleta uma praia de acordo com seu id no banco de dados

        String sql = "SELECT nm_praia, sg_cidade, im_praia, vl_latitude, vl_longitude FROM praia WHERE id_praia = ?";

        Praia praia = new Praia();

        try(Connection conexao = MySQLConnection.conectar();
            PreparedStatement pstmt = conexao.prepareStatement(sql);) {

            pstmt.setInt(1, id);

            ResultSet rs = pstmt.executeQuery();

            if(rs.next()) {

                praia.setId(id);
                praia.setNome(rs.getString("nm_praia"));
                praia.setSiglaCidade(rs.getString("sg_cidade"));
                praia.setImagem(rs.getString("im_praia"));
                praia.setLatitude(rs.getDouble("vl_latitude"));
                praia.setLongitude(rs.getDouble("vl_longitude"));
            
            }
            System.out.println("Praia encontrada com sucesso!");
        } catch(SQLException e) {
            System.out.println("Erro ao buscar praia por id: " + e.getMessage());
        }

        return praia;
    }

}
