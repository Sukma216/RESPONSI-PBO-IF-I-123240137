
package Controller;

import model.InterfaceModel;
import model.Karyawan;
import model.KaryawanModel;
import view.ViewData;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;
        
public class KaryawanController {
    private final InterfaceModel model;
    private final view. View.Karyawan;
    private int selectedId = -1;
    
    public KaryawanController(ViewData view) {
        this.model = (InterfaceModel) new KaryawanModel();
        this.view = view ;
        initListeners();
        loadTable();
    }
    private void initListeners() {
        
    }

    public KaryawanController(ViewData view) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
