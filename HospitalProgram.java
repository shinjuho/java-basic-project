package HospitalProject;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;
class Patient{
    String name;
    int age;
    String PH;

    Patient(String name, int age, String ph) {
        this.name = name;
        this.age = age;
        this.PH = ph;
    }

    void setName(String name) {
        this.name = name;
    }

    void setAge(int age) {
        this.age = age;
    }

    void setPh(String ph) {
        this.PH = ph;
    }

    String getName() {
        return this.name;
    }

    int getAge() {
        return this.age;
    }

    String getPh() {
        return this.PH;
    }

    public String toString() {
        return "| 환자 정보 | 이름 : "+this.getName()+" | 나이 : "+this.getAge()+" | 전화번호 : "+this.getPh()+" |";
    }

}

class Doctor{
    String name;
    String major;

    Doctor(String name, String major){
        this.name = name;
        this.major = major;
    }

    void setName(String name) {
        this.name = name;
    }

    void setMajor(String major) {
        this.major = major;
    }

    String getName() {
        return this.name;
    }

    String getMajor() {
        return this.major;
    }

    public String toString() {
        return "| 의사 정보 |  이름 : " + this.getName()+" | 전공 : " + this.getMajor()+" |";
    }
}

class ProgramManager{
    public ArrayList<Patient> patients = new ArrayList<>();
    public ArrayList<Doctor> doctors = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    void addPatient(Patient patient) {
        if(!(patient.PH.charAt(3) == '-') || !(patient.PH.charAt(8) == '-') || patient.PH.length() != 13){
            System.out.println("전화번호를 올바른 양식으로 입력하세요.");
            return;
        }
        if(!patients.contains(patient)) {
            patients.add(patient);
            System.out.println("환자 등록 완료!");
        }
        else {
            System.out.println("이미 등록된 환자입니다.");
        }
    }

    void showPatient(String name) {
        if(!patients.isEmpty()) {
            boolean result = false;
            for(Patient p : patients) {
                if(p.name.equals(name)) {
                    System.out.println(p);
                    result = true;
                }
            }
            if(result == false) {
                System.out.println("등록되어 있지 않은 환자입니다.");
            }
        }
        else {
            System.out.println("현재 등록되어 있는 환자가 없습니다.");
        }
    }

    void showAllPatients() {
        if(!patients.isEmpty()) {
            for(Patient p : patients) {
                System.out.println(p);
            }
        }
        else {
            System.out.println("현재 등록되어 있는 환자가 없습니다.");
        }
    }

    void updatePatient(String name) {
        if(!patients.isEmpty()) {
            boolean result = false;
            for(Patient p : patients) {
                if(p.name.equals(name)) {
                    int select = 0;
                    System.out.println("1. 이름");
                    System.out.println("2. 나이");
                    System.out.println("3. 전화번호");
                    System.out.print("선택 : ");
                    select = sc.nextInt();
                    sc.nextLine();
                    if(select == 1) {
                        System.out.print("변경할 이름 입력 : ");
                        String updatename = sc.nextLine();
                        p.setName(updatename);
                        this.showPatient(updatename);
                    }
                    else if(select == 2) {
                        System.out.print("변경할 나이 입력 : ");
                        int updateage = sc.nextInt();
                        sc.nextLine();
                        p.setAge(updateage);
                        this.showPatient(name);
                    }
                    else if(select == 3) {
                        System.out.print("변경할 전화번호 입력 : ");
                        String updateph = sc.nextLine();
                        p.setPh(updateph);
                        this.showPatient(name);
                    }
                    else {
                        System.out.println("올바른 번호를 입력하세요.");
                    }
                    result = true;
                }
            }
            if(result == false) {
                System.out.println("등록되어 있지 않은 환자입니다.");
            }
        }
        else {
            System.out.println("현재 등록되어 있는 환자가 없습니다.");
        }
    }

    void removePatient(String name) {
        Iterator<Patient> it = patients.iterator();
        if(!patients.isEmpty()) {
            boolean result = false;
            while(it.hasNext()) {
                Patient p = it.next();
                if(p.getName().equals(name)) {
                    it.remove();          // 삭제
                    System.out.println("삭제 완료!");
                    result = true;
                    break;                // 반복문 종료
                }
            }
            if(result == false) {
                System.out.println("등록되어 있지 않은 환자입니다.");
            }
        }
        else {
            System.out.println("현재 등록되어 있는 환자가 없습니다.");
        }
    }

    void addDoctor(Doctor doctor) {
        if(!doctors.contains(doctor)) {
            doctors.add(doctor);
            System.out.println("의사등록 완료!");
        }
        else {
            System.out.println("이미 등록된 의사입니다.");
        }
    }

    void showDoctor(String name) {
        if(!doctors.isEmpty()) {
            boolean result = false;
            for(Doctor d: doctors) {
                if(d.name.equals(name)) {
                    System.out.println(d);
                    result = true;
                }
            }
            if(result == false) {
                System.out.println("등록되어 있지 않은 의사입니다.");
            }
        }
        else {
            System.out.println("현재 등록되어 있는 의사가 없습니다.");
        }
    }

    void showAllDoctors() {
        if(!doctors.isEmpty()) {
            for(Doctor d : doctors) {
                System.out.println(d);
            }
        }
        else {
            System.out.println("현재 등록되어 있는 의사가 없습니다.");
        }
    }

    void updateDoctor(String name) {
        if(!doctors.isEmpty()) {
            boolean result = false;
            for(Doctor d : doctors) {
                if(d.name.equals(name)) {
                    int select = 0;
                    System.out.println("1. 이름");
                    System.out.println("2. 전공");
                    System.out.println("선택 : ");
                    select = sc.nextInt();
                    sc.nextLine();
                    if(select == 1) {
                        System.out.println("변경할 이름 입력 : ");
                        String updatename = sc.nextLine();
                        d.setName(updatename);
                        this.showDoctor(updatename);
                    }
                    else if(select == 2) {
                        System.out.println("변경할 전공 입력 : ");
                        String updatemajor = sc.nextLine();
                        d.setMajor(updatemajor);
                        this.showDoctor(name);
                    }
                    else {
                        System.out.println("올바른 번호를 입력하세요.");
                    }
                    result = true;
                }
            }
            if(result == false) {
                System.out.println("등록되어 있지 않은 의사입니다.");
            }
        }
        else {
            System.out.println("현재 등록되어 있는 의사가 없습니다.");
        }
    }

    void removeDoctor(String name) {
        Iterator<Doctor> it = doctors.iterator();
        if(!doctors.isEmpty()) {
            boolean result = false;
            while(it.hasNext()) {
                Doctor d = it.next();
                if(d.getName().equals(name)) {
                    it.remove();          // 삭제
                    System.out.println("삭제 완료!");
                    result = true;
                    break;                // 반복문 종료
                }
            }
            if(result == false) {
                System.out.println("등록되어 있지 않은 의사입니다.");
            }
        }
        else {
            System.out.println("현재 등록되어 있는 의사가 없습니다.");
        }
    }

}

class Reservation{
    Doctor doctor;
    LocalDateTime datetime;
    Reservation( Doctor doctor, LocalDateTime datetime){
        this.doctor = doctor;
        this.datetime = datetime;
    }

    public String toString() {
        return " | 예약시간 : " + this.datetime + " | 의사 : " + this.doctor.name + " |";
    }
}

class ReservationManager extends ProgramManager{

    HashMap<Patient, ArrayList<Reservation>> reservations = new HashMap<>();

    void addReservation(String patientName, String doctorName , LocalDateTime datetime) {
        LocalDateTime nowTime = LocalDateTime.now();
        boolean result1 = false;
        boolean result2 = false;
        Patient reservationPatient = null;
        Doctor reservationDoctor = null;
        for(Patient p : patients) {
            if(p.name.equals(patientName)) {
                result1 = true;
                reservationPatient = p;
            }
        }
        if(result1==false) {
            System.out.println("해당 환자 등록 후 예약을 진행하세요.");
            return;
        }
        for(Doctor d : doctors) {
            if(d.name.equals(doctorName)) {
                result2 = true;
                reservationDoctor = d;
            }
        }
        if(result2==false) {
            System.out.println("해당 의사 등록 후 예약을 진행하세요.");
            return;
        }
        if(datetime.isBefore(nowTime)) {
            System.out.println("예약 시간 입력 오류 발생, 예약 시간을 다시 입력하세요.");
            return;
        }
        reservations.putIfAbsent(reservationPatient, new ArrayList<Reservation>());
        Reservation r = new Reservation(reservationDoctor, datetime);
        reservations.get(reservationPatient).add(r);
        System.out.println("예약을 완료했습니다!");
        System.out.print("| 예약정보 | 환자 : " + reservationPatient.name + " |");
        System.out.println(r);
    }

    void showReservation(String name) {
        boolean result = false;
        if(reservations.isEmpty()) {
            System.out.println("현재 등록된 예약이 없습니다.");
            return;
        }
        for(Patient p : reservations.keySet()) {
            if(p.name.equals(name)) {
                result = true;
                for(Reservation r : reservations.get(p)) {
                    System.out.print("| 예약정보 | 환자 : " + p.name + " |");
                    System.out.println(r);
                }
            }
        }
        if(result == false) {
            System.out.println("해당 환자에 대한 예약이 없습니다.");
        }
    }

    void showAllReservation() {
        if(reservations.isEmpty()) {
            System.out.println("현재 등록된 예약이 없습니다.");
            return;
        }
        for(Patient p : reservations.keySet()) {
            for(Reservation r : reservations.get(p)) {
                System.out.print("| 예약정보 | 환자 : " + p.name);
                System.out.println(r);
            }
        }
    }

    void updateReservation(String patientName, String doctorName) {
        LocalDateTime nowTime = LocalDateTime.now();
        boolean result1 = false;
        boolean result2 = false;
        Reservation updateReservation = null;
        if(reservations.isEmpty()) {
            System.out.println("현재 등록된 예약이 없습니다.");
            return;
        }
        for(Patient p : reservations.keySet()) {
            if(p.name.equals(patientName)) {
                result1= true;
                for(Reservation r : reservations.get(p)) {
                    if(r.doctor.name.equals(doctorName)) {
                        result2 = true;
                        updateReservation = r;
                    }
                }
            }
        }
        if(result1 == true && result2 == true) {
            boolean result = false;
            System.out.println("1. 시간 변경");
            System.out.println("2. 의사 변경");
            System.out.print("선택 : ");
            int select = sc.nextInt();
            sc.nextLine();
            if(select == 1) {
                System.out.println("======================= 시간 변경 ======================");
                System.out.print("년 : ");
                int year = sc.nextInt();
                sc.nextLine();
                System.out.print("월 : ");
                int month = sc.nextInt();
                sc.nextLine();
                System.out.print("일 : ");
                int day = sc.nextInt();
                sc.nextLine();
                System.out.print("시 : ");
                int hour = sc.nextInt();
                sc.nextLine();
                LocalDateTime updateDateTime = LocalDateTime.of(year, month, day, hour, 0);
                if(updateDateTime.isBefore(nowTime)) {
                    System.out.println("해당 시간으로 예약을 변경할 수 없습니다.");
                }
                else {
                    updateReservation.datetime = updateDateTime;
                    System.out.println("======================== 예약 수정 완료 ========================");
                    System.out.print("| 예약정보 | 환자 : " + patientName);
                    System.out.println(updateReservation);
                }
            }
            else if(select == 2) {
                System.out.println("========================== 의사 변경 =========================");
                this.showAllDoctors();
                System.out.print("변경할 의사 입력 : ");
                String name = sc.nextLine();
                for(Doctor d : doctors) {
                    if(d.name.equals(name)) {
                        result = true;
                        updateReservation.doctor = d;
                        System.out.println("======================== 예약 수정 완료 ========================");
                        System.out.print("| 예약정보 | 환자 : " + patientName);
                        System.out.println(updateReservation);
                    }
                }
                if(result == false) {
                    System.out.println("해당 의사는 예약이 불가합니다.");
                }
            }
            else {
                System.out.println("올바른 번호를 입력하세요.");
            }
        }
        else if(result1 == false) {
            System.out.println("해당 환자로 등록된 예약이 존재하지 않습니다.");
        }
        else if(result2 == false) {
            System.out.println("해당 의사로 등록된 예약이 존재하지 않습니다.");
        }
    }

    void removeReservation(String patientName, String doctorName) {
        Patient removePatient = null;
        Reservation removeReservation = null;
        boolean result = false;
        if(reservations.isEmpty()) {
            System.out.println("현재 등록된 예약이 없습니다.");
            return;
        }
        for(Patient p : reservations.keySet()) {
            if(p.name.equals(patientName)) {
                for(Reservation r : reservations.get(p)) {
                    if(r.doctor.name.equals(doctorName)) {
                        removePatient = p;
                        removeReservation = r;
                        result = true;
                    }
                }
            }
        }
        if(result) {
            if(reservations.get(removePatient).size() >1) {
                reservations.get(removePatient).remove(removeReservation);
                System.out.println("=======================================================");
                System.out.println("해당 환자 예약 삭제 완료!");
                this.showAllReservation();
            }
            else {
                reservations.remove(removePatient);
                System.out.println("=======================================================");
                System.out.println("해당 환자 예약 삭제 완료!");
                System.out.println("=======================================================");
                this.showAllReservation();
            }
        }
        else if(!result) {
            System.out.println("해당 의사로 등록된 예약이 존재하지 않습니다.");
        }
    }

    boolean hasPatient(String name) {
        boolean result = false;
        for(Patient p : reservations.keySet()) {
            if(p.name.equals(name)) {
                result = true;
            }
        }
        return result;
    }

    void saveInfo() throws FileNotFoundException {
        PrintWriter pw1 = new PrintWriter("C:/JavaStudy/JavaProject(Intellij)/HospitalProject/Patient Info.txt");
        PrintWriter pw2 = new PrintWriter("C:/JavaStudy/JavaProject(Intellij)/HospitalProject/Doctor Info.txt");
        PrintWriter pw3 = new PrintWriter("C:/JavaStudy/JavaProject(Intellij)/HospitalProject/Reservation Info.txt");
        try {
            for(Patient p : patients) {
                pw1.println(p.name + "|" + p.age + "|" + p.PH);
            }
            for(Doctor d : doctors) {
                pw2.println(d.name + "|" + d.major);
            }
            for(Patient p : reservations.keySet()) {
                for(Reservation r : reservations.get(p)) {
                    pw3.print(p.name);
                    pw3.println("|" + r.datetime+ "|" + r.doctor.name);
                }
            }
            System.out.println("데이터 저장을 안전하게 완료했습니다.");
        }
        catch(Exception e) {
            e.printStackTrace();
        }
        pw1.close();
        pw2.close();
        pw3.close();
    }

    void loadInfo() throws IOException {
        BufferedReader br1 = new BufferedReader(new FileReader("C:/JavaStudy/JavaProject(Intellij)/HospitalProject/Patient Info.txt"));
        BufferedReader br2 = new BufferedReader(new FileReader("C:/JavaStudy/JavaProject(Intellij)/HospitalProject/Doctor Info.txt"));
        BufferedReader br3 = new BufferedReader(new FileReader("C:/JavaStudy/JavaProject(Intellij)/HospitalProject/Reservation Info.txt"));
        Patient patient = null;
        Doctor doctor = null;
        LocalDateTime datetime;

        try {
            String line1;
            String line2;
            String line3;

            while((line1= br1.readLine()) != null) {
                String parts1[] = line1.split("\\|");
                patients.add(new Patient(parts1[0],Integer.parseInt(parts1[1]),parts1[2]));
            }
            while((line2= br2.readLine()) != null) {
                String parts2[] = line2.split("\\|");
                doctors.add(new Doctor(parts2[0],parts2[1]));
            }
            while((line3= br3.readLine()) != null) {
                String parts3[] = line3.split("\\|");
                for(Patient p : patients) {
                    if(p.name.equals(parts3[0])) {
                        patient = p;
                    }
                }
                datetime = LocalDateTime.parse(parts3[1]);
                for(Doctor d : doctors) {
                    if(d.name.equals(parts3[2])) {
                        doctor = d;
                    }
                }
                reservations.putIfAbsent(patient, new ArrayList<Reservation>());
                reservations.get(patient).add(new Reservation(doctor, datetime));
            }
            System.out.println("데이터를 불러왔습니다!");
        }
        catch(Exception e){
            e.printStackTrace();
        }
        br1.close();
        br2.close();
        br3.close();
    }

}

public class HospitalProgram {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        System.out.println("=================== HospitalPrgram Start!! ======================");
        ProgramManager pm = new ProgramManager();
        ReservationManager rm = new ReservationManager();
        rm.patients = pm.patients;
        rm.doctors = pm.doctors;
        try {
            rm.loadInfo();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        while(true) {
            System.out.println("========================== Program Menu =========================");
            System.out.println("1. 환자 관리");
            System.out.println("2. 의사 관리");
            System.out.println("3. 예약 관리");
            System.out.println("4.  프로그램 종료");
            System.out.print("선택 : ");
            int answer1 = sc.nextInt();
            sc.nextLine();

            if(answer1== 1) {
                while(true) {
                    System.out.println("===================== 환자 관리 =======================");
                    System.out.println("1. 환자 등록");
                    System.out.println("2. 환자 조회");
                    System.out.println("3. 모든 환자 조회");
                    System.out.println("4. 환자 정보 수정");
                    System.out.println("5. 환자 삭제");
                    System.out.println("6. 뒤로 가기");
                    System.out.print("선택 : ");
                    int select = sc.nextInt();
                    sc.nextLine();

                    if(select == 1) {
                        System.out.println("===================== 환자 등록 =======================");
                        System.out.print("환자 이름 : ");
                        String name = sc.nextLine();
                        System.out.print("환자 나이 : ");
                        int age = sc.nextInt();
                        sc.nextLine();
                        System.out.print("환자 전화번호(-로 구분) : ");
                        String ph = sc.nextLine();
                        Patient newPatient = new Patient(name,age,ph);
                        pm.addPatient(newPatient);
                    }

                    else if(select == 2) {
                        System.out.println("========================== 환자 조회 ==========================");
                        System.out.print("조회할 환자의 이름 입력 : ");
                        String name = sc.nextLine();
                        pm.showPatient(name);
                    }

                    else if(select == 3) {
                        System.out.println("========================= 모든 환자 조회 ==========================");
                        pm.showAllPatients();
                    }

                    else if(select == 4) {
                        System.out.println("======================== 환자 정보 수정 ============================");
                        System.out.print("정보를 수정할 환자의 이름 입력 : ");
                        String name = sc.nextLine();
                        pm.updatePatient(name);
                    }

                    else if(select == 5) {
                        System.out.println("========================= 환자 삭제 ==========================");
                        System.out.print("삭제할 환자의 이름 입력 : ");
                        String name = sc.nextLine();
                        pm.removePatient(name);
                    }
                    else if(select == 6) {
                        break;
                    }
                    else {
                        System.out.println("올바른 번호(1~6)를 입력하세요.");
                    }
                }
            }
            else if(answer1== 2) {
                while(true) {
                    System.out.println("=========================== 의료진 관리 ============================");
                    System.out.println("1. 의사 등록");
                    System.out.println("2. 의사 조회");
                    System.out.println("3. 모든 의사 조회");
                    System.out.println("4. 의사정보 수정");
                    System.out.println("5. 의사 삭제");
                    System.out.println("6. 뒤로가기");
                    System.out.print("선택 : ");
                    int select = sc.nextInt();
                    sc.nextLine();

                    if(select == 1) {
                        System.out.println("===================== 의사 등록 =======================");
                        System.out.print("의사 이름 : ");
                        String name = sc.nextLine();
                        System.out.print("의사 전공 : ");
                        String major = sc.nextLine();
                        Doctor newDoctor = new Doctor(name,major);
                        pm.addDoctor(newDoctor);
                    }

                    else if(select == 2) {
                        System.out.println("========================== 의사 조회 ==========================");
                        System.out.print("조회할 의사의 이름 입력 : ");
                        String name = sc.nextLine();
                        pm.showDoctor(name);
                    }

                    else if(select == 3) {
                        System.out.println("========================= 모든 의사 조회 ==========================");
                        pm.showAllDoctors();
                    }

                    else if(select == 4) {
                        System.out.println("======================== 의사 정보 수정 ============================");
                        System.out.print("정보를 수정할 의사의 이름 입력 : ");
                        String name = sc.nextLine();
                        pm.updateDoctor(name);
                    }

                    else if(select == 5) {
                        System.out.println("========================= 의사 삭제 ==========================");
                        System.out.print("삭제할 의사의 이름 입력 : ");
                        String name = sc.nextLine();
                        pm.removeDoctor(name);
                    }
                    else if(select == 6) {
                        break;
                    }
                    else {
                        System.out.println("올바른 번호(1~6)를 입력하세요.");
                    }
                }
            }

            else if(answer1 == 3) {
                while(true) {
                    System.out.println("============================= 예약 관리 =============================");
                    System.out.println("1. 예약 등록");
                    System.out.println("2. 예약 조회");
                    System.out.println("3. 모든 예약 조회");
                    System.out.println("4. 예약 수정");
                    System.out.println("5. 예약 삭제");
                    System.out.println("6. 뒤로 가기");
                    System.out.print("선택 : ");
                    int select = sc.nextInt();
                    sc.nextLine();
                    if(select == 1) {
                        System.out.println("============================ 예약 등록 ==========================");
                        System.out.print("예약을 등록할 환자 이름 입력 : ");
                        String patientName = sc.nextLine();
                        rm.showAllDoctors();
                        System.out.print("의사 입력 : ");
                        String doctorName = sc.nextLine();
                        System.out.print("년 : ");
                        int year = sc.nextInt();
                        sc.nextLine();
                        System.out.print("월 : ");
                        int month = sc.nextInt();
                        sc.nextLine();
                        System.out.print("일 : ");
                        int day = sc.nextInt();
                        sc.nextLine();
                        System.out.print("시 : ");
                        int hour = sc.nextInt();
                        sc.nextLine();
                        LocalDateTime datetime = LocalDateTime.of(year, month, day, hour, 0 );
                        rm.addReservation(patientName, doctorName, datetime);
                    }
                    else if(select == 2) {
                        System.out.println("======================== 예약 조회 ============================");
                        System.out.print("조회할 환자 이름 입력 : ");
                        String name = sc.nextLine();
                        rm.showReservation(name);
                    }
                    else if(select == 3) {
                        System.out.println("========================= 모든 예약 조회 =========================");
                        rm.showAllReservation();
                    }
                    else if(select == 4) {
                        System.out.println("=============================== 예약 수정 ============================");
                        System.out.print("예약한 환자의 이름 입력 : ");
                        String patientName = sc.nextLine();
                        if(rm.hasPatient(patientName)) {
                            rm.showReservation(patientName);
                            System.out.print("환자의 예약된 의사 입력 : ");
                            String doctorName = sc.nextLine();
                            rm.updateReservation(patientName, doctorName);
                        }
                        else {
                            System.out.println("해당 환자로 등록된 예약이 없습니다.");
                        }
                    }
                    else if(select == 5) {
                        System.out.println("============================ 예약 삭제 ============================");
                        rm.showAllReservation();
                        System.out.println("=======================================================");
                        System.out.print("삭제할 예약의 환자 이름 입력 : ");
                        String patientName = sc.nextLine();
                        if(rm.hasPatient(patientName)) {
                            rm.showReservation(patientName);
                            System.out.println("=======================================================");
                            System.out.print("삭제할 예약의 의사 입력 : ");
                            String doctorName = sc.nextLine();
                            rm.removeReservation(patientName,doctorName);
                        }
                        else {
                            System.out.println("해당 환자로 등록된 예약이 존재하지 않습니다.");
                        }
                    }
                    else if(select == 6) {
                        break;
                    }
                    else {
                        System.out.println("올바른 번호(1~6)를 입력하세요.");
                    }
                }
            }

            else if(answer1 == 4) {
                break;
            }

            else {
                System.out.println("올바른 번호(1~4)를 입력하세요.");
            }
        }
        rm.saveInfo();
        System.out.println("프로그램을 종료합니다!");
        System.exit(0);

        sc.close();

    }
}