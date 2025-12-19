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

public class DoctorPanel<JDateField> extends JPanel implements ActionListener{

	//Components
	JTextField idTxt=new JTextField();
	JTextField nameTxt=new JTextField();
	JTextField identTxt=new JTextField();
	JTextField statTxt=new JTextField();
	JTextField locTxt=new JTextField();
	JTextField contactTxt=new JTextField();
	JTextField datTxt=new JTextField();
	

	//Button
	JButton addBtn=new JButton("Add");
	JButton updateBtn=new JButton("Update");
	JButton deleteBtn=new JButton("Delete");
	JButton loadBtn=new JButton("Load Doctor");
	JButton selectBtn=new JButton("SELECT DOCTOR ID BEFORE UPDATE OR DELETE DOCTOR");

	//Table
	JTable table;
	DefaultTableModel model;

	//Constructor
	public DoctorPanel(){
		setLayout(null);
		String[] labels={"DoctorID","Name","Identifier","Status","Location","Contact","Assigned Date"};
		String [] cols={"DoctorID","Name","Identifier","Status","Location","Contact","AssignedSince"};
		model=new DefaultTableModel(labels,0);
		table=new JTable(model);
		JScrollPane sp=new JScrollPane(table);
		sp.setBounds(20,300,800,300);
		int y=-10;
		y+=30;
		addField("DoctorID",idTxt,y);
		y+=30;
		addField("Name",nameTxt,y);
		y+=30;
		addField("Identifier",identTxt,y);
		y+=30;
		addField("Status",statTxt,y);
		y+=30;
		addField("Location",locTxt,y);
		y+=30;
		addField("Contact",contactTxt,y);
		y+=30;
		addField("Assign Date",datTxt,y);
		
		

		addButtosn();
		add(sp);

	}



	private void addButtosn() {
		addBtn.setBounds(300,40,150,30);
		updateBtn.setBounds(300,80,150,30);
		deleteBtn.setBounds(300,120,150,30);
		loadBtn.setBounds(300,170,150,30);
		selectBtn.setBounds(20,250,430,30);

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
				sql = "INSERT INTO Doctor(Name,Identifier,Status,Location,Contact,AssignedSince) VALUES(?,?,?,?,?,?)";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setString(1, nameTxt.getText());
				ps.setString(2, identTxt.getText());
				ps.setString(3, statTxt.getText());
				ps.setString(4, locTxt.getText());
				ps.setString(5, contactTxt.getText());
				ps.setString(6, datTxt.getText());
				
				ps.executeUpdate();
				System.out.println("Inserted successfully!");
			}

			else if (e.getSource() == updateBtn) {
				sql = "UPDATE Doctor SET Name=?,Identifier=?,Status=?,Location=?,Contact=?,AssignedSince=? WHERE DoctorID=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setString(1, nameTxt.getText());
				ps.setString(2, identTxt.getText());
				ps.setString(3, statTxt.getText());
				ps.setString(4, locTxt.getText());
				ps.setString(5, contactTxt.getText());
				ps.setString(6, datTxt.getText());
				ps.setInt(7, Integer.parseInt(idTxt.getText())); // use ID field
				ps.executeUpdate();
				System.out.println("Updated successfully!");
			}

			else if (e.getSource() == deleteBtn) {
				sql = "DELETE FROM Doctor WHERE DoctorID=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setInt(1, Integer.parseInt(idTxt.getText())); // only ID needed
				ps.executeUpdate();
				System.out.println("Deleted successfully!");
			}

			else if (e.getSource() == loadBtn) {
				model.setRowCount(0);
				sql = "SELECT * FROM Doctor";
				ResultSet rs = con.createStatement().executeQuery(sql);
				while (rs.next()) {
					model.addRow(new Object[]{
							rs.getInt("DoctorID"),
							rs.getString("Name"),
							rs.getString("Identifier"),
							rs.getString("Status"),
							rs.getString("Location"),
							rs.getString("Contact"),
							rs.getTimestamp("AssignedSince"),
					});
				}
			}

			else if (e.getSource() == selectBtn) {
				model.setRowCount(0);
				sql = "SELECT * FROM Doctor WHERE DoctorID=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setInt(1, Integer.parseInt(idTxt.getText())); // fix placeholder
				ResultSet rs = ps.executeQuery();
				while (rs.next()) {
					model.addRow(new Object[]{
							rs.getInt("DoctorID"),
							rs.getString("Name"),
							rs.getString("Identifier"),
							rs.getString("Status"),
							rs.getString("Location"),
							rs.getString("Contact"),
							rs.getTimestamp("AssignedSince"),
					});
				}
			}

		}catch(Exception ex){ex.printStackTrace();}

	}
}
