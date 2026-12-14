package com.airtribe.meditrack;
import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.service.*;
import com.airtribe.meditrack.util.*;
import java.time.LocalDateTime;
import java.util.*;
public class Main {
    private static final Scanner SCANNER=new Scanner(System.in);
    static {
        System.out.println("MediTrack configuration.");
    }

    public static void main(String[] args) {
        PatientService patients=new PatientService(); DoctorService doctors=new DoctorService();
        AppointmentService appointments=new AppointmentService(patients,doctors);
        if(args.length>0 && "--loadData".equals(args[0]))
            try {
                PersistenceService.load(patients,doctors,appointments);
                System.out.println("Saved data loaded.");
            } catch(Exception e){
                System.out.println("Could not load data: "+e.getMessage());
            }

        boolean running=true;

        while(running) {
            System.out.println("\n===== MEDITRACK CLINIC =====");
            System.out.println("1. Add patient  2. List patients  3. Search patient");
            System.out.println("4. Add doctor   5. List doctors   6. Search doctor");
            System.out.println("7. Book appointment  8. List appointments  9. Cancel appointment");
            System.out.println("10. Generate bill  11. Doctor recommendation  12. Save data  0. Exit");
            System.out.print("Choose: ");
            try {
                int choice=Integer.parseInt(SCANNER.nextLine());
                switch(choice) {
                    case 1: addPatient(patients); break;
                    case 2: patients.getAll().forEach(System.out::println); break;
                    case 3: searchPatient(patients); break;
                    case 4: addDoctor(doctors); break;
                    case 5: doctors.getAll().forEach(System.out::println); break;
                    case 6: System.out.print("Name/specialization: "); doctors.search(SCANNER.nextLine()).forEach(System.out::println); break;
                    case 7: book(appointments); break;
                    case 8: appointments.getAll().forEach(System.out::println); break;
                    case 9: System.out.print("Appointment ID: "); appointments.cancel(SCANNER.nextLine()); System.out.println("Appointment cancelled."); break;
                    case 10: bill(patients,doctors); break;
                    case 11: System.out.print("Describe symptom: "); AIHelper.recommend(SCANNER.nextLine(),doctors.getAll()).forEach(System.out::println); break;
                    case 12: PersistenceService.save(patients,doctors,appointments); System.out.println("Data saved."); break;
                    case 0: running=false; break;
                    default: System.out.println("Invalid choice.");
                }
            } catch(Exception e) { System.out.println("Operation failed: "+e.getMessage()); }
        }
        try { PersistenceService.save(patients,doctors,appointments); } catch(Exception e) { System.out.println("Save failed: "+e.getMessage()); }
        System.out.println("Thank you for using MediTrack.");
    }

    private static void addPatient(PatientService s) {
        System.out.print("Name: "); String n=SCANNER.nextLine();
        System.out.print("Age: "); int a=Integer.parseInt(SCANNER.nextLine());
        System.out.print("Phone: "); String p=SCANNER.nextLine();
        System.out.print("Address: "); String ad=SCANNER.nextLine();
        System.out.println("Created: "+s.add(n,a,p,ad));
    }

    private static void addDoctor(DoctorService s) {
        System.out.print("Name: "); String n=SCANNER.nextLine();
        System.out.print("Age: "); int a=Integer.parseInt(SCANNER.nextLine());
        System.out.print("Phone: "); String p=SCANNER.nextLine();
        System.out.println("Specializations: "+Arrays.toString(Specialization.values()));
        System.out.print("Specialization: "); Specialization sp=Specialization.valueOf(SCANNER.nextLine().trim().toUpperCase(Locale.ROOT));
        System.out.print("Consultation fee: "); double fee=Double.parseDouble(SCANNER.nextLine());
        System.out.println("Created: "+s.add(n,a,p,sp,fee));
    }

    private static void searchPatient(PatientService s) {
        System.out.println("Search by: 1-ID 2-Name 3-Age"); int type=Integer.parseInt(SCANNER.nextLine());
        if(type==1){System.out.print("ID: ");s.searchPatient(SCANNER.nextLine()).forEach(System.out::println);}
        else if(type==2){System.out.print("Name: ");s.searchPatientByName(SCANNER.nextLine()).forEach(System.out::println);}
        else if(type==3){System.out.print("Age: ");s.searchPatientByAge(Integer.parseInt(SCANNER.nextLine())).forEach(System.out::println);}
    }

    private static void book(AppointmentService s) {
        System.out.print("Patient ID: "); String p=SCANNER.nextLine();
        System.out.print("Doctor ID: "); String d=SCANNER.nextLine();
        System.out.print("Date/time (yyyy-MM-ddTHH:mm): "); LocalDateTime dt=LocalDateTime.parse(SCANNER.nextLine());
        System.out.println("Booked: "+s.book(p,d,dt));
    }

    private static void bill(PatientService ps, DoctorService ds) {
        System.out.print("Patient ID: "); Patient p=ps.get(SCANNER.nextLine());
        System.out.print("Doctor ID: "); Doctor d=ds.get(SCANNER.nextLine());
        if(p==null || d==null) throw new IllegalArgumentException("Patient or doctor not found");
        Bill bill=new Bill(IdGenerator.getInstance().next("B"),p,d,d.generateBill());
        System.out.println(bill.summary());
    }
}
