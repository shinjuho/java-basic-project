import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class User{
    String name;
    String id;
    String pw;
    ArrayList<Account> accounts = new ArrayList<>();

    User(String name,String id,String pw){
        this.setName(name);
        this.setId(id);
        this.setPw(pw);
    }

    public void setName(String name){
        this.name=name;
    }
    public void setId(String id){
        this.id=id;
    }
    public void setPw(String pw) {this.pw = pw;}

    public String getName(){
        return this.name;
    }
    public String getId(){
        return this.id;
    }
    public String getPw(){
        return this.pw;
    }
}
class ProgramSystem{
    HashMap<String,User> users = new HashMap<>();
    public boolean Login(String id,String pw) {
        if(users.isEmpty()){
            System.out.println("==============================================================================");
            System.out.println("프로그램에 등록된 사용자가 없습니다.");
            return false;
        }
        for(User u : users.values()) {
            if (u.id.equals(id) && u.pw.equals(pw)) {
                System.out.println("==============================================================================");
                System.out.println(u.getName()+"님 반갑습니다!");
                return true;
            }
        }
        System.out.println("==============================================================================");
        System.out.println("등록된 정보가 없습니다.");
        return false;
    }

    public void join(String name,String id,String pw){
        if(users.containsKey(id)){
            System.out.println("이미 등록된 회원입니다.");
        }
        else{
            users.put(id,new User(name,id,pw));
            System.out.println("환영합니다! 회원가입을 성공적으로 마쳤습니다.");
        }
    }

    public User getUser(String id){
        return users.get(id);
    }

}
class Account{
    String accountNum;
    //String accountId;
    int balance;

    Account(String accountNum){
        this.setAccountNum(accountNum);
        this.setBalance(0);
    }

    public void setAccountNum(String accountNum){
        this.accountNum=accountNum;
    }
    public void setBalance(int money){
        this.balance=money;
    }

    String getAccountNum(){
        return this.accountNum;
    }
    int getBalance(){
        return this.balance;
    }

    public void deposit(int money){
        this.balance+=money;
        System.out.println("===============================================================");
        System.out.println(this.accountNum+"에 "+money+"원 입금을 완료했습니다.");
        System.out.println(this);
    }

    public void withdraw(int money){
        if(this.balance<money){
            System.out.println("===============================================================");
            System.out.println("계좌 잔액 부족");
            System.out.println(this);
        }
        else{
            this.balance-=money;
            System.out.println("===============================================================");
            System.out.println(this.accountNum+"에서 "+money+"원 출금을 완료했습니다.");
            System.out.println(this);
        }
    }

    public String toString(){
        return "| 계좌 번호: "+this.getAccountNum()+"| 계좌 잔액: "+this.getBalance()+" |";
    }
}

class BankProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("==================== Bank Program 실행 ====================");
        ProgramSystem ps = new ProgramSystem();
        String myId;
        String myPw;
        while(true){
            System.out.println("==================== Login System ====================");
            System.out.println("[1] 로그인(로그인 후 프로그램 기능 활성화)");
            System.out.println("[2] 회원가입");
            System.out.println("[3] 프로그램 종료");
            System.out.println("선택:");
            int num = sc.nextInt();
            sc.nextLine();
            if(num==1){
                System.out.println("아이디를 입력하세요:");
                String id = sc.nextLine();
                System.out.println("비밀번호를 입력하세요");
                String pw = sc.nextLine();
                if(ps.Login(id,pw)){
                    myId=id;
                    //myPw=pw;
                    break;
                }
            }
            else if(num==2){
                System.out.println("============================== 회원가입 ==============================");
                System.out.println("이름:");
                String name = sc.nextLine();
                System.out.println("아이디:");
                String id = sc.nextLine();
                System.out.println("비밀번호:");
                String pw = sc.nextLine();
                ps.join(name,id,pw);
            }
            else if(num==3){
                System.out.println("==============================================================================");
                System.out.println("프로그램을 종료합니다.");
                System.out.println("==============================================================================");
                System.exit(0);
            }
            else{
                System.out.println("==============================================================================");
                System.out.println("유효하지 않은 번호 입력");
            }
        }
        User currentUser =ps.getUser(myId);
        System.out.println("==============================================================================");
        System.out.println("로그인을 완료했습니다.");
        while(true){
            System.out.println("==================== 메뉴 ====================");
            System.out.println("[1] 계좌 조회");
            System.out.println("[2] 계좌 등록");
            System.out.println("[3] 입금");
            System.out.println("[4] 출금");
            System.out.println("[5] 프로그램 종료");
            System.out.println("선택:");
            int num = sc.nextInt();
            sc.nextLine();
            if(num==1){
                System.out.println("비밀번호 입력:");
                String pw = sc.nextLine();
                boolean result = false;
                if(pw.equals(currentUser.getPw())){
                    System.out.println("==================== "+currentUser.getName()+"님의 계좌조회 결과 ====================");
                    if(!currentUser.accounts.isEmpty()){
                        result = true;
                    }
                    if(result){
                        for(Account a : currentUser.accounts){
                            System.out.println(a);
                        }
                    }
                    else{
                        System.out.println("등록된 계좌가 없습니다.");
                    }
                }
                else{
                    System.out.println("=================================================================");
                    System.out.println("비밀번호 오류!");
                }
            }
            else if(num==2){
                System.out.println("=====================================================================");
                System.out.println("등록하실 계좌번호 입력:");
                String account = sc.nextLine();
                boolean result = true;
                for(Account a : currentUser.accounts){
                    if(a.getAccountNum().equals(account)){
                        result = false;
                    }
                }
                if(result){
                    currentUser.accounts.add(new Account(account));
                    System.out.println("=================================================================");
                    System.out.println("계좌 등록을 완료했습니다!");
                }
                else{
                    System.out.println("=================================================================");
                    System.out.println("이미 존재하는 계좌입니다.");
                }
            }
            else if(num==3){
                System.out.println("================================================================");
                System.out.println("비밀번호 입력:");
                String pw = sc.nextLine();
                if(pw.equals(currentUser.getPw())){
                    System.out.println("============================================================");
                    System.out.println("입금할 계좌번호 입력:");
                    String account = sc.nextLine();
                    System.out.println("입금할 금액 입력:");
                    int money = sc.nextInt();
                    boolean result = false;
                    for(Account a : currentUser.accounts) {
                        if (a.getAccountNum().equals(account)) {
                            a.deposit(money);
                            result = true;
                        }
                    }
                    if(!result){
                        System.out.println("=============================================================");
                        System.out.println("등록된 계좌가 없습니다.");
                    }
                }
                else{
                    System.out.println("==============================================================");
                    System.out.println("비밀번호가 틀렸습니다.");
                }
            }
            else if(num==4){
                System.out.println("==============================================================");
                System.out.println("비밀번호 입력:");
                String pw = sc.nextLine();
                if(pw.equals(currentUser.getPw())){
                    System.out.println("============================================================");
                    System.out.println("출금할 계좌번호 입력:");
                    String account = sc.nextLine();
                    System.out.println("출금할 금액 입력:");
                    int money = sc.nextInt();
                    boolean result = false;
                    for(Account a : currentUser.accounts) {
                        if (a.getAccountNum().equals(account)) {
                            a.withdraw(money);
                            result = true;
                        }
                    }
                    if(!result){
                        System.out.println("=============================================================");
                        System.out.println("등록된 계좌가 없습니다.");
                    }
                }
                else{
                    System.out.println("==================================================================");
                    System.out.println("비밀번호가 틀렸습니다.");
                }
            }
            else if(num==5){
                break;
            }
            else{
                System.out.println("==============================================================================");
                System.out.println("유효하지 않은 번호 입력");
            }

        }
        System.out.println("==============================================================================");
        System.out.println("프로그램을 종료합니다.");
        System.out.println("==============================================================================");
    }
}
