/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KaryawanModel implements InterfaceModel{
    // CREATE 
    public void tambahKaryawan(Karyawan evaluasi) throws Exception{
        String sql = "INSEERT INTO film (nama, divisi, nilai_target, nilai_disiplin, nilai_inovasi, nilai_akhir, status,"
                + " VALUES (?, ?, ?, ?))";
        try (Connection conn =  DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)){
            
            ps.setString(1, evaluasi.getnamaKaryawan());
            ps.setString(2, evaluasi.getAsalDivisi());
            ps.setDouble(3, evaluasi.getTarget());
            ps.setDouble(4, evaluasi.getInovasi());
            ps.setDouble(5, evaluasi.getKedisiplinan());
            ps.setDouble(6, evaluasi.hitungNilaiAkhir());
            ps.executeUpdate();
            
        }
    }
    
    // READ
    public List<Karyawan> getAllKaryawans() throws Exception{
        List<Karyawan> list = new ArrayList<>();
        String sql = "SELECT * FROM evaluasi";
        try (Connection conn =  DatabaseConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql)){
            while (rs.next()) {
                Karyawan k = new Karyawan();
                k.setId(rs.getInt("id"));
                k.setNama(rs.getString("nama"));
                k.setAsal(rs.getString("divisi"));
                k.setTarget(rs.getDouble("nilai_target"));
                k.setKedisiplinan(rs.getDouble("nilai_disiplin"));
                k.setInovasi(rs.getDouble("nilai_inovasi"));
                k.setNilaiAkhir(rs.getDouble("nilai_akhir"));
                k.setStatus(rs.getString("status"));
        
                
            }
        }  
        return null;
    }
}
