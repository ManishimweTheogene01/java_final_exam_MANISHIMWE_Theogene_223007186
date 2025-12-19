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

public class AppointmentPanel<JDateField> extends JPanel implements ActionListener{

	//Components
	JTextField idTxt=new JTextField();
	JTextField orderNumberTxt=new JTextField();
	JTextField dtTxt=new JTextField();
	JTextField statusTxt=new JTextField();
	JTextField taTxt=new JTextField();
	JTextField pmTxt=new JTextField();
	JTextField ntTxt=new JTextField();
	JTextField id1Txt=new JTextField();
	JTextField id2Txt=new JTextField();
	

	//Button
	JButton addBtn=new JButton("Add");
	JButton updateBtn=new JButton("Update");
	JButton deleteBtn=new JButton("Delete");
	JButton loadBtn=new JButton("Load Appointment");
	JButton selectBtn=new JButton("SELECT APPOINTMENT ID BEFORE UPDATE OR DELETE APPOINTMENT");

	//Table
	JTable table;
	DefaultTableModel model;

	//Constructor
	public AppointmentPanel(){
		setLayout(null);
		String[] labels={"AppointmentID","OrderNumber","Date","Status","TotalAmount","PaymentMethod"," Notes","PatientID","DoctorID"};
		String [] cols={"AppointmentID","OrderNumber","Date","Status","TotalAmount","PaymentMethod"," Notes","PatientID","DoctorID"};
		model=new DefaultTableModel(labels,0);
		table=new JTable(model);
		JScrollPane sp=new JScrollPane(table);
		sp.setBounds(20,335,800,300);
		int y=-10;
		y+=30;
		addField("App.ID",idTxt,y);
		y+=30;
		addField("OrderNumber",orderNumberTxt,y);
		y+=30;
		addField("Date",dtTxt,y);
		y+=30;
		addField("Status",statusTxt,y);
		y+=30;
		addField("TotalAmount",taTxt,y);
		y+=30;
		addField("PaymentMethod",pmTxt,y);
		y+=30;
		addField("Notes",ntTxt,y);
		y+=30;
		addField("PatientID",id1Txt,y);
		y+=30;
		addField("DoctorID",id2Txt,y);
		
		

		addButtosn();
		add(sp);

	}



	private void addButtosn() {
		addBtn.setBounds(300,40,150,30);
		updateBtn.setBounds(300,80,150,30);
		deleteBtn.setBounds(300,120,150,30);
		loadBtn.setBounds(300,170,150,30);
		selectBtn.setBounds(20,295,430,30);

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
				sql = "INSERT INTO Appointment(OrderNumber ,Date,Status,TotalAmount,PaymentMethod,Notes,PatientID,DoctorID) VALUES(?,?,?,?,?,?,?,?)";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setString(1, orderNumberTxt.getText());
				ps.setString(2, dtTxt.getText());
				ps.setString(3, statusTxt.getText());
				ps.setString(4, taTxt.getText());
				ps.setString(5, pmTxt.getText());
				ps.setString(6, ntTxt.getText());
				ps.setInt(7, Integer.parseInt(id1Txt.getText()));
				ps.setInt(8, Integer.parseInt(id2Txt.getText()));
				ps.setInt(9, Integer.parseInt(idTxt.getText())); // use ID field
				
				ps.executeUpdate();
				System.out.println("Inserted successfully!");
			}

			else if (e.getSource() == updateBtn) {
				sql = "UPDATE Appointment SET OrderNumber=?,Date=?,Status=?,TotalAmount=?,PaymentMethod=?,Notes=?,PatientID=?,DoctorID=? WHERE AppointmentID=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setString(1, orderNumberTxt.getText());
				ps.setString(2, dtTxt.getText());
				ps.setString(3, statusTxt.getText());
				ps.setString(4, taTxt.getText());
				ps.setString(5, pmTxt.getText());
				ps.setString(6, ntTxt.getText());
				ps.setInt(7, Integer.parseInt(id1Txt.getText()));
				ps.setInt(8, Integer.parseInt(id2Txt.getText()));
				ps.setInt(9, Integer.parseInt(idTxt.getText())); // use ID field
				ps.executeUpdate();
				System.out.println("Updated successfully!");
			}

			else if (e.getSource() == deleteBtn) {
				sql = "DELETE FROM Appointment WHERE AppointmentID=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setInt(1, Integer.parseInt(idTxt.getText())); // only ID needed
				ps.executeUpdate();
				System.out.println("Deleted successfully!");
			}

			else if (e.getSource() == loadBtn) {
				model.setRowCount(0);
				sql = "SELECT * FROM Appointment";
				ResultSet rs = con.createStatement().executeQuery(sql);
				while (rs.next()) {
					model.addRow(new Object[]{
							rs.getInt("DoctorID"),
							rs.getString("OrderNumber"),
							rs.getString("Date"),
							rs.getString("Status"),
							rs.getString("TotalAmount"),
							rs.getString("PaymentMethod"),
							rs.getString("Notes"),
							rs.getInt("PatientID"),
							rs.getInt("DoctorID"),
					});
				}
			}

			else if (e.getSource() == selectBtn) {
				model.setRowCount(0);
				sql = "SELECT * FROM Appointment WHERE AppointmentID=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setInt(1, Integer.parseInt(idTxt.getText())); // fix placeholder
				ResultSet rs = ps.executeQuery();
				while (rs.next()) {
					model.addRow(new Object[]{
							rs.getInt("DoctorID"),
							rs.getString("OrderNumber"),
							rs.getString("Date"),
							rs.getString("Status"),
							rs.getString("TotalAmount"),
							rs.getString("PaymentMethod"),
							rs.getString("Notes"),
							rs.getInt("PatientID"),
							rs.getInt("DoctorID"),
					});
				}
			}

		}catch(Exception ex){ex.printStackTrace();}

	}
}
