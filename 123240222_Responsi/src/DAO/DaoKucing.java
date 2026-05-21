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
       VALUES(?,?,?,?,?,?);";//
                try(PreparedStatement ps)=
                        connection.(prepareStatement(query)){
                    ps.setString(1,buku.getJudul()), query);
                }
    }
    
}
