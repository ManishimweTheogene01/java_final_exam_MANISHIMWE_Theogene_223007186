package com.form;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.JTextComponent;

import com.util.DB;

public class PrescriptionPanel<JDateField> extends JPanel implements ActionListener{

	//Components
	JTextField idTxt=new JTextField();
	JTextField mnTxt=new JTextField();
	JTextField dsTxt=new JTextField();
	JTextField drTxt=new JTextField();
	JTextField caTxt=new JTextField();
	JTextField appidTxt=new JTextField();
	JTextField medidTxt=new JTextField();
	

	//Button
	JButton addBtn=new JButton("Add");
	JButton updateBtn=new JButton("Update");
	JButton deleteBtn=new JButton("Delete");
	JButton loadBtn=new JButton("Load Prescription");
	JButton selectBtn=new JButton("SELECT PRESCRIPTION ID BEFORE UPDATE OR DELETE");

	//Table
	JTable table;
	DefaultTableModel model;

	//Constructor
	public PrescriptionPanel(){
		setLayout(null);
		String[] labels={" PrescriptionID","MedicationName"," Dosage","Duration","CreatedAt"," AppointmentID","MedicalRecordID"};
		String [] cols={" PrescriptionID","MedicationName"," Dosage","Duration","CreatedAt"," AppointmentID","MedicalRecordID"};
		model=new DefaultTableModel(labels,0);
		table=new JTable(model);
		JScrollPane sp=new JScrollPane(table);
		sp.setBounds(20,250,800,300);
		int y=-10;
		y+=30;
		addField("PrescriptionID",idTxt,y);
		y+=30;
		addField("M.Name",mnTxt,y);
		y+=30;
		addField("Dosage",dsTxt,y);
		y+=30;
		addField("Duration",drTxt,y);
		y+=30;
		addField("Appoint.ID",appidTxt,y);
		y+=30;
		addField("M.RecordID",medidTxt,y);

		addButtosn();
		add(sp);

	}



	private void addButtosn() {
		addBtn.setBounds(300,30,150,30);
		updateBtn.setBounds(300,70,150,30);
		deleteBtn.setBounds(300,110,150,30);
		loadBtn.setBounds(300,160,150,30);
		selectBtn.setBounds(20,210,430,30);

		add(addBtn);
		add(updateBtn);
		add(deleteBtn);
		add(loadBtn);
		add(selectBtn);

		addBtn.addActionListener(this);
		updateBtn.addActionListener(this);
		deleteBtn.addActionListener(this);
		loadBtn.addActionListener(this);
		selectBtn.addActionListener(this);

		/** JLabel l=new JLabel(lbl);
		l.setBounds(20,y,80,25);
		txt.setBounds(100,y,150,25);
		add(l);
		add(txt); **/

	}
	private void addField(String lbl,JComponent txt, int y){
		JLabel l=new JLabel(lbl);
		l.setBounds(20,y,80,25);
		txt.setBounds(100,y,150,25);
		add(l);
		add(txt);

	}



	//@Override
	public void actionPerformed(ActionEvent e) {
		try (Connection con = DB.getConnection()) {
			String sql = null;

			if (e.getSource() == addBtn) {
				sql = "INSERT INTO Prescription(MedicationName,Dosage,Duration,CreatedAt,AppointmentID,MedicalRecordID) VALUES(?,?,?,?,?,?)";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setString(1, mnTxt.getText());
				ps.setString(2, dsTxt.getText());
				ps.setString(3, drTxt.getText());
				ps.setInt(4, Integer.parseInt(appidTxt.getText()));
				ps.setInt(5, Integer.parseInt(medidTxt.getText()));

				ps.executeUpdate();
				System.out.println("Inserted successfully!");
			}

			else if (e.getSource() == updateBtn) {
				sql = "UPDATE Prescription SET MedicationName=?,Dosage=?,Duration=?,AppointmentID=?,AppointmentID=?,MedicalRecordID=? WHERE PrescriptionID=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setString(1, mnTxt.getText());
				ps.setString(2, dsTxt.getText());
				ps.setString(3, drTxt.getText());
				ps.setInt(4, Integer.parseInt(appidTxt.getText()));
				ps.setInt(5, Integer.parseInt(medidTxt.getText()));
				ps.setInt(6, Integer.parseInt(idTxt.getText())); // use ID field
				
				ps.executeUpdate();
				System.out.println("Updated successfully!");
			}

			else if (e.getSource() == deleteBtn) {
				sql = "DELETE FROM Prescription WHERE PrescriptionID=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setInt(1, Integer.parseInt(idTxt.getText())); // only ID needed
				ps.executeUpdate();
				System.out.println("Deleted successfully!");
			}

			else if (e.getSource() == loadBtn) {
				model.setRowCount(0);
				sql = "SELECT * FROM Prescription";
				ResultSet rs = con.createStatement().executeQuery(sql);
				while (rs.next()) {
					model.addRow(new Object[]{
							rs.getInt("PrescriptionID "),
							rs.getString("MedicationName"),
							rs.getString("Dosage"),
							rs.getString("Duration"),
							rs.getTimestamp("CreatedAt"),
							rs.getInt("AppointmentID"),
							rs.getInt("MedicalRecordID"),
	
					});
				}
			}

			else if (e.getSource() == selectBtn) {
				model.setRowCount(0);
				sql = "SELECT * FROM Prescription WHERE PrescriptionID=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setInt(1, Integer.parseInt(idTxt.getText())); // fix placeholder
				ResultSet rs = ps.executeQuery();
				while (rs.next()) {
					model.addRow(new Object[]{
							rs.getInt("PrescriptionID "),
							rs.getString("MedicationName"),
							rs.getString("Dosage"),
							rs.getString("Duration"),
							rs.getTimestamp("CreatedAt"),
							rs.getInt("AppointmentID"),
							rs.getInt("MedicalRecordID"),
	
					});
				}
			}

		}catch(Exception ex){ex.printStackTrace();}

	}
}
