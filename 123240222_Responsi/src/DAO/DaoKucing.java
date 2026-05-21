/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import Connection.Connector;
import Model.Kucing;
import Model.KucingDaoInterface;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.metadata.IIOMetadataFormat;
/**
 *
 * @author Lab Informatika
 */
public class DaoKucing implements KucingDaoInterface{
    private final Connection connection;
    public DaoKucing(){
        this.connection = Connector.getConnection();
    }
    @Override
    
    public void insert (Kucing kucing) {
        String query = "INSERT INTO kucing (Nama_Pemilik,Nama_Kucing,Nomor_Telepon,Lama_Penitipan,Biaya)
       VALUES(?,?,?,?,?,);";//
                try(PreparedStatement ps=
                        connection.prepareStatement(query)){
                    ps.setString(1,Nama_Pemilik.get.nama());
                    ps.setString(2, Nama_Kuciing.get.nama());
                     ps.setString(3, Nomor_Telepon.get.nomor());
                      ps.setString(4, Lama_Penitipan.get.nama());
                       ps.setString(5, Biaya.get.Biaya());
                       ps.executeUpdate();
                }catch(SQLException e){
                    System.err.println("Gagal Update:" + e.getMessage());
                }
    }
    @Override
    public void delete(String Nama_Pemilik){
    String  uery = "DELETE FROM kucing WHERE Nama_Pemilik=?;";
    try(PreparedStatement(query)){
    ps.setString(1,Nama_Pemilik);
    ps.executeUpdate();
    }catch(SQLException e){
        System.err.println("Gagal Delete:" + e.getMessage());
    }
    }
@Override
public List <Kucing> getAllBuku(){
    list<Kucing>list=new ArrayList<>();
    String query = "SELECT * FROM kucing;";
    try (Statement st = connection.createStatement();ResultSetrs = list.executeQuery(query)){
    while(Boolean.parseBoolean(next))
}
}
}
