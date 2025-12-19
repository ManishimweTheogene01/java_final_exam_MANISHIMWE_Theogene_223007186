package com.form;

import java.awt.BorderLayout;

import javax.swing.*;

public class Healthcare extends JFrame{

	JTabbedPane tabs=new JTabbedPane();

	public Healthcare(String role, int userid){
		setTitle("HealthCare Portal Managemenet System 82");
		setSize(90,60);
		setLayout(new BorderLayout());
		if(role.equalsIgnoreCase("admin")){
			tabs.add("Users",new UserPanel());
			tabs.add("Patient",new PatientPanel());
			tabs.add("Doctor",new DoctorPanel());
			tabs.add("Appointment",new AppointmentPanel());
			tabs.add("MedicalRecord",new MedicalRecordPanel());
			tabs.add("Prescription",new PrescriptionPanel());
			tabs.add("Billing",new BillingPanel());
		}
		else if(role.equalsIgnoreCase("doctor")){
			tabs.add("Patient",new PatientPanel());
			tabs.add("Doctor",new DoctorPanel());
			tabs.add("Appointment",new AppointmentPanel());
			tabs.add("MedicalRecord",new MedicalRecordPanel());
			tabs.add("Prescription",new PrescriptionPanel());
			tabs.add("Billing",new BillingPanel());
		}
		else if(role.equalsIgnoreCase("patient")){
			tabs.add("Patient",new PatientPanel());
			tabs.add("Appointment",new AppointmentPanel());
			tabs.add("MedicalRecord",new MedicalRecordPanel());
			tabs.add("Prescription",new PrescriptionPanel());
			tabs.add("Billing",new BillingPanel());
		}
		add(tabs,BorderLayout.CENTER);
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
	}
}
