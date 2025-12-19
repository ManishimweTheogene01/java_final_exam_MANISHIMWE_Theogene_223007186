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

public class MedicalRecordPanel<JDateField> extends JPanel implements ActionListener{

	//Components
	JTextField idTxt=new JTextField();
	JTextField diagTxt=new JTextField();
	JTextField symptoTxt=new JTextField();
	JTextField treatTxt=new JTextField();
	JTextField caTxt=new JTextField();
	JTextField id1Txt=new JTextField();
	

	//Button
	JButton addBtn=new JButton("Add");
	JButton updateBtn=new JButton("Update");
	JButton deleteBtn=new JButton("Delete");
	JButton loadBtn=new JButton("Load M.Record");
	JButton selectBtn=new JButton("SELECT M.RECORCD ID BEFORE UPDATE OR DELETE M.RECORD");

	//Table
	JTable table;
	DefaultTableModel model;

	//Constructor
	public MedicalRecordPanel(){
		setLayout(null);
		String[] labels={"MedicalRecordID","Diagnosis","Symptoms","Treatment","CreatedAt","PatientID"};
		String [] cols={"MedicalRecordID","Diagnosis","Symptoms","Treatment","CreatedAt","PatientID"};
		model=new DefaultTableModel(labels,0);
		table=new JTable(model);
		JScrollPane sp=new JScrollPane(table);
		sp.setBounds(20,260,800,300);
		int y=2;
		y+=30;
		addField(" M.RecordID",idTxt,y);
		y+=30;
		addField("Diagnosis",diagTxt,y);
		y+=30;
		addField(" Symptoms",symptoTxt,y);
		y+=30;
		addField(" Treatment",treatTxt,y);
		y+=30;
		addField("PatientID",id1Txt,y);
		
		addButtosn();
		add(sp);

	}



	private void addButtosn() {
		addBtn.setBounds(300,20,150,30);
		updateBtn.setBounds(300,60,150,30);
		deleteBtn.setBounds(300,100,150,30);
		loadBtn.setBounds(300,150,150,30);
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
				sql = "INSERT INTO MedicalRecord(Diagnosis,Symptoms,Treatment,PatientID) VALUES(?,?,?,?)";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setString(1, diagTxt.getText());
				ps.setString(2, symptoTxt.getText());
				ps.setString(3, treatTxt.getText());
				ps.setInt(4, Integer.parseInt(id1Txt.getText())); // use ID field
				ps.executeUpdate();
				System.out.println("Inserted successfully!");
			}

			else if (e.getSource() == updateBtn) {
				sql = "UPDATE MedicalRecord SET Diagnosis=?,Symptoms=?,Treatment=?,PatientID=? WHERE MedicalRecordID=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setString(1, diagTxt.getText());
				ps.setString(2, symptoTxt.getText());
				ps.setString(3, treatTxt.getText());
				ps.setInt(4, Integer.parseInt(id1Txt.getText()));
				ps.setInt(5, Integer.parseInt(idTxt.getText()));//use ID field
				
				
				ps.executeUpdate();
				System.out.println("Updated successfully!");
			}

			else if (e.getSource() == deleteBtn) {
				sql = "DELETE FROM MedicalRecord WHERE MedicalRecordID=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setInt(1, Integer.parseInt(idTxt.getText())); // only ID needed
				ps.executeUpdate();
				System.out.println("Deleted successfully!");
			}

			else if (e.getSource() == loadBtn) {
				model.setRowCount(0);
				sql = "SELECT * FROM MedicalRecord";
				ResultSet rs = con.createStatement().executeQuery(sql);
				while (rs.next()) {
					model.addRow(new Object[]{
							rs.getInt("MedicalRecordID"),
							rs.getString("Diagnosis"),
							rs.getString("Symptoms"),
							rs.getString("Treatment"),
							rs.getTimestamp("CreatedAt"),
							rs.getInt("PatientID"),
						
					});
				}
			}

			else if (e.getSource() == selectBtn) {
				model.setRowCount(0);
				sql = "SELECT * FROM MedicalRecord WHERE MedicalRecordID=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setInt(1, Integer.parseInt(idTxt.getText())); // fix placeholder
				ResultSet rs = ps.executeQuery();
				while (rs.next()) {
					model.addRow(new Object[]{
							rs.getInt("MedicalRecordID"),
							rs.getString("Diagnosis"),
							rs.getString("Symptoms"),
							rs.getString("Treatment"),
							rs.getTimestamp("CreatedAt"),
							rs.getInt("PatientID"),
					});
				}
			}

		}catch(Exception ex){ex.printStackTrace();}

	}
}
