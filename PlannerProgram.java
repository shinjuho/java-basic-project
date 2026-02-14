package plannerprogram;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Schedule{
    int hour;
    String task;

    Schedule(int hour,String task){
        this.hour= hour;
        this.task = task;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }
    public void setTask(String task) {
        this.task = task;
    }

    public int getHour() {
        return this.hour;
    }
    public String getTask() {
        return this.task;
    }

    public String toString() {
        return this.hour+"시  | "+this.task;
    }
}

class ScheduleManager{
    public boolean  hasSchedule = true;
    HashMap<LocalDate,ArrayList<Schedule>> schedules = new HashMap<>();

    public void addSchedule(LocalDate date,int hour, String task ) {

//		if(!schedules.containsKey(date)) {
//			schedules.put(date, new ArrayList<Schedule>()); // 해당 날짜의 일정이 등록되어 있지 않으니 map에 새로운 날짜와 그 날짜의 새로운 일정 리스트를 추가
//			schedules.get(date).add(new Schedule(hour,task)); // 해당 날짜의 스케쥴 리스트에 해당 일정 저장
//		}
//		else {
//			schedules.get(date).add(new Schedule(hour,task));
//		}
//		System.out.println("====================");
//		System.out.println(date+" 일정 등록을 완료했습니다!");
//		System.out.println("====================");
        schedules.putIfAbsent(date, new ArrayList<Schedule>()); // 날짜 없으면 추가
        ArrayList<Schedule> list = schedules.get(date);

        Schedule newSchedule = new Schedule(hour, task);

        int idx = 0;
        while (idx < list.size() && list.get(idx).getHour() < hour) {
            idx++;
        }
        list.add(idx, newSchedule); // 순서 유지한 채 삽입

        System.out.println("====================");
        System.out.println(date + " 일정 등록을 완료했습니다!");
        System.out.println("====================");
    }



    public void showTodaySchedule(LocalDate today) {
        System.out.println("====================");
        if(schedules.containsKey(today)) {
            for(Schedule s : schedules.get(today)) {
                System.out.println(s);
            }
        }
        else {
            System.out.println("오늘 등록된 일정이 없습니다.");
        }
        System.out.println("====================");
    }

    public void showSchedule(LocalDate date) {
        System.out.println("====================");
        if(schedules.containsKey(date)) {
            for(Schedule s : schedules.get(date)) {
                System.out.println(s);
            }
        }
        else {
            System.out.println("해당 날짜에 등록된 일정이 없습니다.");
            this.hasSchedule = false;
        }
        System.out.println("====================");
    }

    public void removeAllSchedule(LocalDate date) {
        System.out.println("====================");
        if(schedules.containsKey(date)) {
            schedules.remove(date);
            System.out.println("일정을 삭제했습니다!");
        }
        else {
            System.out.println("해당 날짜에 등록된 일정이 없습니다.");
        }
        System.out.println("====================");
    }

    public void removePartiallySchedule(LocalDate date,int hour) {
        boolean found = false;
        System.out.println("====================");
        if(!schedules.containsKey(date)) {
            System.out.println("해당 날짜에 등록된 일정이 없습니다.");
            return;
        }
        for(Schedule s  : schedules.get(date)) {
            if(s.hour == hour) {
                schedules.get(date).remove(s);
                System.out.println("일정을 삭제했습니다!");
                found = true;
                this.showSchedule(date);
                break;
            }
        }
        if(!found) {
            System.out.println("해당 시간에 등록된 일정이 없습니다.");
        }
        System.out.println("====================");
    }

    public boolean hasSchedule(LocalDate date) {
        return schedules.containsKey(date)	;
    }

    public void saveSchedule() throws FileNotFoundException {
        PrintWriter pw = new PrintWriter("C:/JavaStudy/JavaProject(Intellij)/PlannerProgram/Schedule.txt");
        try {
            for(LocalDate date : schedules.keySet()) {
                pw.println(date);
                for(Schedule s : schedules.get(date)) {
                    pw.println(s.getHour()+"|"+s.getTask());
                }
            }
            System.out.println("파일에 일정 저장하기를 완료했습니다.");
        }
        catch(Exception e) {
            e.printStackTrace();
        }
        pw.close();
    }

    public void loadSchedule() throws FileNotFoundException {
        BufferedReader br = new BufferedReader(new FileReader("C:/JavaStudy/JavaProject(Intellij)/PlannerProgram/Schedule.txt"));
        try {
            String line;
            LocalDate currentDate = null;

            while((line = br.readLine())!=null) {
                if (line.matches("\\d{4}-\\d{2}-\\d{2}")) {
                    currentDate = LocalDate.parse(line);
                    schedules.putIfAbsent(currentDate, new ArrayList<Schedule>());
                }
                else if(currentDate != null) {
                    String[] parts = line.split("\\|");
                    if(parts.length==2) {
                        int hour = Integer.parseInt(parts[0]);
                        String task = parts[1];
                        schedules.get(currentDate).add(new Schedule(hour,task));
                    }
                }
            }

            System.out.println("파일에서 일정 불러오기를 완료했습니다.");
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }


}


public class PlannerProgram {

    public static void main(String[] args) throws FileNotFoundException {
        // TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
        ScheduleManager sm = new ScheduleManager();
        sm.loadSchedule();

        LocalDate today = LocalDate.now();
        System.out.println("======= PlannerProgram Start! ========");
        System.out.println(today);
        sm.showTodaySchedule(today);
        while(true) {
            System.out.println("1.Schedule 등록");
            System.out.println("2.Schedule 조회");
            System.out.println("3.Schedule 삭제");
            System.out.println("4.Exit Program");
            System.out.print("선택: ");
            int num = sc.nextInt();
            sc.nextLine();
            if(num == 1) {
                System.out.println("====================");
                System.out.println("Schedule 등록을 시작합니다.");
                System.out.print("년도: ");
                int year = sc.nextInt();
                sc.nextLine();
                System.out.print("월: ");
                int month = sc.nextInt();
                sc.nextLine();
                System.out.print("일: ");
                int day = sc.nextInt();
                sc.nextLine();
                LocalDate addDate = LocalDate.of(year, month,day);
                System.out.print("일정 시간: ");
                int hour = sc.nextInt();
                sc.nextLine();
                System.out.print("일정 내용: ");
                String task = sc.nextLine();

                sm.addSchedule(addDate, hour, task);
            }
            else if(num == 2) {
                System.out.println("조회하실 날짜를 입력하세요.");
                System.out.print("년도: ");
                int year = sc.nextInt();
                sc.nextLine();
                System.out.print("월: ");
                int month = sc.nextInt();
                sc.nextLine();
                System.out.print("일: ");
                int day = sc.nextInt();
                sc.nextLine();
                LocalDate searchDate = LocalDate.of(year, month, day);

                sm.showSchedule(searchDate);
            }

            else if(num == 3) {
                System.out.println("====================");
                System.out.println("1. 일정 전체 삭제");
                System.out.println("2. 일정 부분 삭제");
                System.out.print("선택 : ");
                int select = sc.nextInt();
                sc.nextLine();
                if(select == 1) {
                    System.out.println("====================");
                    System.out.println("일정을 삭제하시고 싶은 날짜를 입력하세요.");
                    System.out.print("년도: ");
                    int year = sc.nextInt();
                    sc.nextLine();
                    System.out.print("월: ");
                    int month = sc.nextInt();
                    sc.nextLine();
                    System.out.print("일: ");
                    int day = sc.nextInt();
                    sc.nextLine();
                    LocalDate deleteDate = LocalDate.of(year, month, day);
                    sm.removeAllSchedule(deleteDate);
                }
                if(select == 2) {
                    System.out.println("====================");
                    System.out.println("일정을 삭제하시고 싶은 날짜를 입력하세요.");
                    System.out.print("년도: ");
                    int year = sc.nextInt();
                    sc.nextLine();
                    System.out.print("월: ");
                    int month = sc.nextInt();
                    sc.nextLine();
                    System.out.print("일: ");
                    int day = sc.nextInt();
                    sc.nextLine();
                    LocalDate deleteDate = LocalDate.of(year, month, day);
                    if(sm.hasSchedule(deleteDate)) {
                        sm.showSchedule(deleteDate);
                        System.out.println("삭제하고 싶은 일정의 시간 입력 : ");
                        int hour = sc.nextInt();
                        sm.removePartiallySchedule(deleteDate, hour);
                    }
                    else {
                        System.out.println("====================");
                        System.out.println("해당 날짜에 해당하는 일정이 없습니다.");
                        System.out.println("====================");
                    }

                }
            }
            else if(num == 4) {
                break;
            }
            else {
                System.out.println("올바른 번호를 선택해주세요(1~6)");
            }
        }
        System.out.println("프로그램을 종료합니다.");
        sm.saveSchedule();
        System.exit(0);

        sc.close();
    }
}
