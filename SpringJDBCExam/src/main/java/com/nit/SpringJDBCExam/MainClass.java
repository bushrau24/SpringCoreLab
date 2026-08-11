package com.nit.SpringJDBCExam;

import java.util.List;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainClass {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

		PatientDAO dao = context.getBean(PatientDAO.class);
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("----- HOSPITAL PATIENT DETAILS -----");
			System.out.println("1] Add Patient");
			System.out.println("2] View Patients");
			System.out.println("3] View Patient");
			System.out.println("4] Update Patient");
			System.out.println("5] Delete Patient");
			System.out.println("6] Exit..");

			System.out.println("Enter ur Choice: ");
			int choice = sc.nextInt();

			switch (choice) {
			case 1: {

				System.out.println("\n Add Patient");
				System.out.println("Enter Patient ID :");
				int id = sc.nextInt();
				sc.nextLine();

				System.out.println("Enter Patient Name :");
				String name = sc.nextLine();

				System.out.println("Enter Patient Age : ");
				int age = sc.nextInt();
				sc.nextLine();

				System.out.println("Enter Patient Gender:");
				String gender = sc.nextLine();

				System.out.println("Enter Disease : ");
				String disease = sc.nextLine();

				System.out.println("Enter Doctor Name :");
				String doctor = sc.nextLine();

				System.out.println("Enter Contact Number : ");
				long number = sc.nextLong();

				Patient patient = new Patient(id, name, age, gender, disease, doctor, number);
				int result = dao.addPatient(patient);

				if (result > 0) {
					System.out.println("Patient Added Successfully..!");
				} else {
					System.out.println("Patient is Not Added.");
				}
				System.out.println(patient);
				break;
			}
			case 2: {
				System.out.println("\n All Patients");
				List<Patient> patients = dao.getAllPatients();
				for (Patient p : patients) {
					System.out.println(p);
				}

				break;
			}

			case 3: {
				System.out.println("\n--- View Patient ---");

				System.out.println("Enter Patient ID: ");
				int searchId = sc.nextInt();

				Patient patient = dao.getPatientById(searchId);
				System.out.println(patient);

				break;
			}
			case 4: {
				System.out.println("\n--- Update Patient ---");

				System.out.println("Enter Patient ID: ");
				int updateId = sc.nextInt();
				sc.nextLine();

				System.out.println("Enter Patient Name: ");
				String updateName = sc.nextLine();

				System.out.println("Enter Age: ");
				int updateAge = sc.nextInt();
				sc.nextLine();

				System.out.println("Enter Gender: ");
				String updateGender = sc.nextLine();

				System.out.println("Enter Disease: ");
				String updateDisease = sc.nextLine();

				System.out.println("Enter Doctor Name: ");
				String updateDoctor = sc.nextLine();

				System.out.println("Enter Contact Number: ");
				long updateContact = sc.nextLong();

				Patient patient = new Patient(updateId, updateName, updateAge, updateGender, updateDisease,
						updateDoctor, updateContact);

				int result = dao.updatePatient(patient);

				if (result > 0) {
					System.out.println("Patient Updated Successfully..!");
				} else {
					System.out.println("Patient Not Found.");
				}

				break;
			}
			case 5: {
				System.out.println("\n--- Delete Patient ---");

				System.out.println("Enter Patient ID: ");
				int deleteId = sc.nextInt();

				int result = dao.deletePatient(deleteId);

				if (result > 0) {
					System.out.println("Patient Deleted Successfully..!");
				} else {
					System.out.println("Patient Not Found.");
				}

				break;
			}
			case 6:

			{
				System.out.println("Thank You.!");
				System.exit(0);
			}
			default: {
				System.out.println("Invalid choice.");

			}
			}

		}
	}

}
