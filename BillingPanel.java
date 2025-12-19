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

public class BillingPanel<JDateField> extends JPanel implements ActionListener{

	//Components
	JTextField idTxt=new JTextField();
	JTextField stTxt=new JTextField();
	JTextField amTxt=new JTextField();
	JTextField psTxt=new JTextField();
	JTextField caTxt=new JTextField();
	JTextField medidTxt=new JTextField();

	//Button
	JButton addBtn=new JButton("Add");
	JButton updateBtn=new JButton("Update");
	JButton deleteBtn=new JButton("Delete");
	JButton loadBtn=new JButton("Load Billing");
	JButton selectBtn=new JButton("SELECT BILLING ID BEFORE UPDATE OR DELETE");

	//Table
	JTable table;
	DefaultTableModel model;

	//Constructor
	public BillingPanel(){
		setLayout(null);
		String[] labels={"BillingID","ServiceType","Amount","PaymentStatus","CreatedAt","MedicalRecordID"};
		String [] cols={"BillingID","ServiceType","Amount","PaymentStatus","CreatedAt","MedicalRecordID"};
		model=new DefaultTableModel(labels,0);
		table=new JTable(model);
		JScrollPane sp=new JScrollPane(table);
		sp.setBounds(20,250,800,300);
		int y=2;
		y+=30;
		addField("Pres.ID",idTxt,y);
		y+=30;
		addField("ServiceType",stTxt,y);
		y+=30;
		addField("Amount",amTxt,y);
		y+=30;
		addField("Pay.Status",psTxt,y);
		y+=30;
		addField("M.RecordID",medidTxt,y);
		addButtosn();
		add(sp);

	}



	private void addButtosn() {
		addBtn.setBounds(300,20,150,30);
		updateBtn.setBounds(300,60,150,30);
		deleteBtn.setBounds(300,100,150,30);
		loadBtn.setBounds(300,150,150,30);
		selectBtn.setBounds(20,200,430,30);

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
				sql = "INSERT INTO Billing(ServiceType,Amount,PaymentStatus,MedicalRecordID) VALUES(?,?,?,?)";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setString(1, stTxt.getText());
				ps.setString(2, amTxt.getText());
				ps.setString(3, psTxt.getText());
				ps.setInt(4, Integer.parseInt(medidTxt.getText()));
				
				ps.executeUpdate();
				System.out.println("Inserted successfully!");
			}

			else if (e.getSource() == updateBtn) {
				sql = "UPDATE Billing SET ServiceType=?,Amount=?,PaymentStatus=?,MedicalRecordID=? WHERE BillingID=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setString(1, stTxt.getText());
				ps.setString(2, amTxt.getText());
				ps.setString(3, psTxt.getText());
				ps.setString(4, medidTxt.getText());
				ps.setInt(5, Integer.parseInt(medidTxt.getText()));
				ps.setInt(6, Integer.parseInt(idTxt.getText())); // use ID field
				
				ps.executeUpdate();
				System.out.println("Updated successfully!");
			}

			else if (e.getSource() == deleteBtn) {
				sql = "DELETE FROM Billing WHERE BillingID=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setInt(1, Integer.parseInt(idTxt.getText())); // only ID needed
				ps.executeUpdate();
				System.out.println("Deleted successfully!");
			}

			else if (e.getSource() == loadBtn) {
				model.setRowCount(0);
				sql = "SELECT * FROM Billing";
				ResultSet rs = con.createStatement().executeQuery(sql);
				while (rs.next()) {
					model.addRow(new Object[]{
							rs.getInt("BillingID"),
							rs.getString("ServiceType"),
							rs.getString("Amount"),
							rs.getString("PaymentStatus"),
							rs.getTimestamp("CreatedAt"),
							rs.getInt("MedicalRecordID"),
	
					});
				}
			}

			else if (e.getSource() == selectBtn) {
				model.setRowCount(0);
				sql = "SELECT * FROM Billing WHERE BillingID=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setInt(1, Integer.parseInt(idTxt.getText())); // fix placeholder
				ResultSet rs = ps.executeQuery();
				while (rs.next()) {
					model.addRow(new Object[]{
							rs.getInt("BillingID"),
							rs.getString("ServiceType"),
							rs.getString("Amount"),
							rs.getString("PaymentStatus"),
							rs.getTimestamp("CreatedAt"),
							rs.getInt("MedicalRecordID"),
	
	
					});
				}
			}

		}catch(Exception ex){ex.printStackTrace();}

	}
}
