package com.form;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.util.DB;

public class PatientPanel extends JPanel implements ActionListener{

	//Components
	JTextField idTxt=new JTextField();
	JTextField unameTxt=new JTextField();
	JTextField emailTxt=new JTextField();
	JTextField fnameTxt=new JTextField();
	JTextField CreatedAtTxt=new JTextField();
	

	//Button
	JButton addBtn=new JButton("Add");
	JButton updateBtn=new JButton("Update");
	JButton deleteBtn=new JButton("Delete");
	JButton loadBtn=new JButton("Load Patient");
	JButton selectBtn=new JButton("SELECT PATIENT ID BEFORE UPDATE OR DELETE PATIENT");

	//Table
	JTable table;
	DefaultTableModel model;

	//Constructor
	public PatientPanel(){
		setLayout(null);
		String[] labels={"PatientID","Username","Email","FullName","Date and Time"};
		String [] cols={"PatientID","Username","Email","FullName","CreatedAt"};
		model=new DefaultTableModel(labels,0);
		table=new JTable(model);
		JScrollPane sp=new JScrollPane(table);
		sp.setBounds(20,250,800,300);
		int y=5;
		y+=30;
		addField("PatientID",idTxt,y);
		y+=30;
		addField("Username",unameTxt,y);
		y+=30;
		addField("Email",emailTxt,y);
		y+=30;
		addField("FullName",fnameTxt,y);
		
		

		addButtosn();
		add(sp);

	}



	private void addButtosn() {
		addBtn.setBounds(300,20,150,30);
		updateBtn.setBounds(300,60,150,30);
		deleteBtn.setBounds(300,100,150,30);
		loadBtn.setBounds(300,140,150,30);
		selectBtn.setBounds(20,180,430,30);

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
				sql = "INSERT INTO Patient(Username,Email,FullName) VALUES(?,?,?)";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setString(1, unameTxt.getText());
				ps.setString(2, emailTxt.getText());
				ps.setString(3, fnameTxt.getText());
				
				ps.executeUpdate();
				System.out.println("User inserted successfully!");
			}

			else if (e.getSource() == updateBtn) {
				sql = "UPDATE patient SET Username=?, FullName=?, Email=? WHERE PatientID=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setString(1, unameTxt.getText());
				ps.setString(2, fnameTxt.getText());
				ps.setString(3, emailTxt.getText());
				ps.setInt(4, Integer.parseInt(idTxt.getText())); // use ID field
				ps.executeUpdate();
				System.out.println("patient updated successfully!");
			}

			else if (e.getSource() == deleteBtn) {
				sql = "DELETE FROM patient WHERE PatientID=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setInt(1, Integer.parseInt(idTxt.getText())); // only ID needed
				ps.executeUpdate();
				System.out.println("Patient deleted successfully!");
			}

			else if (e.getSource() == loadBtn) {
				model.setRowCount(0);
				sql = "SELECT * FROM Patient";
				ResultSet rs = con.createStatement().executeQuery(sql);
				while (rs.next()) {
					model.addRow(new Object[]{
							rs.getInt("PatientID"),
							rs.getString("Username"),
							rs.getString("Email"),
							rs.getString("FullName"),
							rs.getTimestamp("CreatedAt")
					});
				}
			}

			else if (e.getSource() == selectBtn) {
				model.setRowCount(0);
				sql = "SELECT * FROM Patient WHERE PatientID=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setInt(1, Integer.parseInt(idTxt.getText())); // fix placeholder
				ResultSet rs = ps.executeQuery();
				while (rs.next()) {
					model.addRow(new Object[]{
							rs.getInt("PatientID"),
							rs.getString("Username"),
							rs.getString("Email"),
							rs.getString("FullName"),
							rs.getTimestamp("CreatedAt")
					});
				}
			}

		}catch(Exception ex){ex.printStackTrace();}

	}
}
